package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import j$.util.Objects;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class h0a implements Closeable {
    public static final v64 f = new v64("proto");
    public final l2a a;
    public final il2 b;
    public final il2 c;
    public final ub0 d;
    public final m59 e;

    public h0a(il2 il2Var, il2 il2Var2, ub0 ub0Var, l2a l2aVar, m59 m59Var) {
        this.a = l2aVar;
        this.b = il2Var;
        this.c = il2Var2;
        this.d = ub0Var;
        this.e = m59Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, vc0 vc0Var) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(vc0Var.a, String.valueOf(ev8.a(vc0Var.c))));
        byte[] bArr = vc0Var.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            if (!query.moveToNext()) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(query.getLong(0));
            }
            return valueOf;
        } finally {
            query.close();
        }
    }

    public static String j(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((ic0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object l(Cursor cursor, f0a f0aVar) {
        try {
            return f0aVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        l2a l2aVar = this.a;
        Objects.requireNonNull(l2aVar);
        il2 il2Var = this.c;
        long f2 = il2Var.f();
        while (true) {
            try {
                return l2aVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (il2Var.f() < this.d.c + f2) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to open db.", e);
                }
            }
        }
    }

    @Override
    public final void close() {
        this.a.close();
    }

    public final Object d(f0a f0aVar) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = f0aVar.apply(a);
            a.setTransactionSuccessful();
            return apply;
        } finally {
            a.endTransaction();
        }
    }

    public final ArrayList e(SQLiteDatabase sQLiteDatabase, vc0 vc0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, vc0Var);
        if (b == null) {
            return arrayList;
        }
        l(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new bd8(this, arrayList, vc0Var, (byte) 9));
        return arrayList;
    }

    public final void f(long j, yk6 yk6Var, String str) {
        d(new hu0(str, yk6Var, j, (byte) 8));
    }

    public final Object i(xob xobVar) {
        SQLiteDatabase a = a();
        il2 il2Var = this.c;
        long f2 = il2Var.f();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object h = xobVar.h();
                    a.setTransactionSuccessful();
                    return h;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (il2Var.f() < this.d.c + f2) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e);
                }
            }
        }
    }
}
