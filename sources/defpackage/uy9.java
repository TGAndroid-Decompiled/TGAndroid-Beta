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
public final class uy9 implements Closeable {
    public static final r54 f = new r54("proto");
    public final y0a a;
    public final el2 b;
    public final el2 c;
    public final qa0 d;
    public final l39 e;

    public uy9(el2 el2Var, el2 el2Var2, qa0 qa0Var, y0a y0aVar, l39 l39Var) {
        this.a = y0aVar;
        this.b = el2Var;
        this.c = el2Var2;
        this.d = qa0Var;
        this.e = l39Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, rb0 rb0Var) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(rb0Var.a, String.valueOf(ht8.a(rb0Var.c))));
        byte[] bArr = rb0Var.b;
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

    public static String g(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((eb0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object h(Cursor cursor, sy9 sy9Var) {
        try {
            return sy9Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        y0a y0aVar = this.a;
        Objects.requireNonNull(y0aVar);
        el2 el2Var = this.c;
        long e = el2Var.e();
        while (true) {
            try {
                return y0aVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e2) {
                if (el2Var.e() < this.d.c + e) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to open db.", e2);
                }
            }
        }
    }

    public final Object c(sy9 sy9Var) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = sy9Var.apply(a);
            a.setTransactionSuccessful();
            return apply;
        } finally {
            a.endTransaction();
        }
    }

    @Override
    public final void close() {
        this.a.close();
    }

    public final ArrayList d(SQLiteDatabase sQLiteDatabase, rb0 rb0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, rb0Var);
        if (b == null) {
            return arrayList;
        }
        h(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new wa8(this, arrayList, rb0Var, (byte) 9));
        return arrayList;
    }

    public final void e(long j, oi6 oi6Var, String str) {
        c(new ot0(str, oi6Var, j, (byte) 8));
    }

    public final Object f(bob bobVar) {
        SQLiteDatabase a = a();
        el2 el2Var = this.c;
        long e = el2Var.e();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object i = bobVar.i();
                    a.setTransactionSuccessful();
                    return i;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e2) {
                if (el2Var.e() < this.d.c + e) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e2);
                }
            }
        }
    }
}
