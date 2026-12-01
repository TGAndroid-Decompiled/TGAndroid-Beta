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
public final class tw9 implements Closeable {
    public static final v44 f = new v44("proto");
    public final xy9 a;
    public final rk2 b;
    public final rk2 c;
    public final ca0 d;
    public final j19 e;

    public tw9(rk2 rk2Var, rk2 rk2Var2, ca0 ca0Var, xy9 xy9Var, j19 j19Var) {
        this.a = xy9Var;
        this.b = rk2Var;
        this.c = rk2Var2;
        this.d = ca0Var;
        this.e = j19Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, db0 db0Var) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(db0Var.a, String.valueOf(er8.a(db0Var.c))));
        byte[] bArr = db0Var.b;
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
            sb.append(((qa0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object h(Cursor cursor, rw9 rw9Var) {
        try {
            return rw9Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        xy9 xy9Var = this.a;
        Objects.requireNonNull(xy9Var);
        rk2 rk2Var = this.c;
        long e = rk2Var.e();
        while (true) {
            try {
                return xy9Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e2) {
                if (rk2Var.e() < this.d.c + e) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to open db.", e2);
                }
            }
        }
    }

    public final Object c(rw9 rw9Var) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = rw9Var.apply(a);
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

    public final ArrayList d(SQLiteDatabase sQLiteDatabase, db0 db0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, db0Var);
        if (b == null) {
            return arrayList;
        }
        h(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new u88(this, arrayList, db0Var, (byte) 9));
        return arrayList;
    }

    public final void e(long j, ih6 ih6Var, String str) {
        c(new bt0(str, ih6Var, j, (byte) 8));
    }

    public final Object f(rlb rlbVar) {
        SQLiteDatabase a = a();
        rk2 rk2Var = this.c;
        long e = rk2Var.e();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object n = rlbVar.n();
                    a.setTransactionSuccessful();
                    return n;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e2) {
                if (rk2Var.e() < this.d.c + e) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e2);
                }
            }
        }
    }
}
