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
public final class p8a implements Closeable {
    public static final k94 f = new k94("proto");
    public final xaa a;
    public final cn2 b;
    public final cn2 c;
    public final mb0 d;
    public final uc9 e;

    public p8a(cn2 cn2Var, cn2 cn2Var2, mb0 mb0Var, xaa xaaVar, uc9 uc9Var) {
        this.a = xaaVar;
        this.b = cn2Var;
        this.c = cn2Var2;
        this.d = mb0Var;
        this.e = uc9Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, nc0 nc0Var) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(nc0Var.a, String.valueOf(j29.a(nc0Var.c))));
        byte[] bArr = nc0Var.b;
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

    public static String i(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((ac0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object k(Cursor cursor, n8a n8aVar) {
        try {
            return n8aVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        xaa xaaVar = this.a;
        Objects.requireNonNull(xaaVar);
        cn2 cn2Var = this.c;
        long u = cn2Var.u();
        while (true) {
            try {
                return xaaVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (cn2Var.u() < this.d.c + u) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to open db.", e);
                }
            }
        }
    }

    public final Object c(n8a n8aVar) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = n8aVar.apply(a);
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

    public final ArrayList d(SQLiteDatabase sQLiteDatabase, nc0 nc0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, nc0Var);
        if (b == null) {
            return arrayList;
        }
        k(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new xj8(this, arrayList, nc0Var, (byte) 9));
        return arrayList;
    }

    public final void e(long j, dq6 dq6Var, String str) {
        c(new mu0(str, dq6Var, j, (byte) 8));
    }

    public final Object h(azb azbVar) {
        SQLiteDatabase a = a();
        cn2 cn2Var = this.c;
        long u = cn2Var.u();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object i = azbVar.i();
                    a.setTransactionSuccessful();
                    return i;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (cn2Var.u() < this.d.c + u) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e);
                }
            }
        }
    }
}
