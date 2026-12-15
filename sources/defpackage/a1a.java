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
public final class a1a implements Closeable {
    public static final n64 f = new n64("proto");
    public final e3a a;
    public final zl2 b;
    public final zl2 c;
    public final bb0 d;
    public final z59 e;

    public a1a(zl2 zl2Var, zl2 zl2Var2, bb0 bb0Var, e3a e3aVar, z59 z59Var) {
        this.a = e3aVar;
        this.b = zl2Var;
        this.c = zl2Var2;
        this.d = bb0Var;
        this.e = z59Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, cc0 cc0Var) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(cc0Var.a, String.valueOf(nv8.a(cc0Var.c))));
        byte[] bArr = cc0Var.b;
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
            sb.append(((pb0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object h(Cursor cursor, y0a y0aVar) {
        try {
            return y0aVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        e3a e3aVar = this.a;
        Objects.requireNonNull(e3aVar);
        zl2 zl2Var = this.c;
        long c = zl2Var.c();
        while (true) {
            try {
                return e3aVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (zl2Var.c() < this.d.c + c) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to open db.", e);
                }
            }
        }
    }

    public final Object c(y0a y0aVar) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = y0aVar.apply(a);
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

    public final ArrayList d(SQLiteDatabase sQLiteDatabase, cc0 cc0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, cc0Var);
        if (b == null) {
            return arrayList;
        }
        h(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new ed8(this, arrayList, cc0Var, (byte) 9));
        return arrayList;
    }

    public final void e(long j, vk6 vk6Var, String str) {
        c(new yt0(str, vk6Var, j, (byte) 8));
    }

    public final Object f(tqb tqbVar) {
        SQLiteDatabase a = a();
        zl2 zl2Var = this.c;
        long c = zl2Var.c();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object m = tqbVar.m();
                    a.setTransactionSuccessful();
                    return m;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (zl2Var.c() < this.d.c + c) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e);
                }
            }
        }
    }
}
