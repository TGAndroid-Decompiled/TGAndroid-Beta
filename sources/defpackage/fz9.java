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
public final class fz9 implements Closeable {
    public static final v54 f = new v54("proto");
    public final j1a a;
    public final jl2 b;
    public final jl2 c;
    public final va0 d;
    public final u39 e;

    public fz9(jl2 jl2Var, jl2 jl2Var2, va0 va0Var, j1a j1aVar, u39 u39Var) {
        this.a = j1aVar;
        this.b = jl2Var;
        this.c = jl2Var2;
        this.d = va0Var;
        this.e = u39Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, wb0 wb0Var) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(wb0Var.a, String.valueOf(nt8.a(wb0Var.c))));
        byte[] bArr = wb0Var.b;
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
            sb.append(((jb0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object h(Cursor cursor, dz9 dz9Var) {
        try {
            return dz9Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        j1a j1aVar = this.a;
        Objects.requireNonNull(j1aVar);
        jl2 jl2Var = this.c;
        long d = jl2Var.d();
        while (true) {
            try {
                return j1aVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (jl2Var.d() < this.d.c + d) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to open db.", e);
                }
            }
        }
    }

    public final Object c(dz9 dz9Var) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = dz9Var.apply(a);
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

    public final ArrayList d(SQLiteDatabase sQLiteDatabase, wb0 wb0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, wb0Var);
        if (b == null) {
            return arrayList;
        }
        h(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new db8(this, arrayList, wb0Var, (byte) 9));
        return arrayList;
    }

    public final void e(long j, ti6 ti6Var, String str) {
        c(new tt0(str, ti6Var, j, (byte) 8));
    }

    public final Object f(job jobVar) {
        SQLiteDatabase a = a();
        jl2 jl2Var = this.c;
        long d = jl2Var.d();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object f2 = jobVar.f();
                    a.setTransactionSuccessful();
                    return f2;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (jl2Var.d() < this.d.c + d) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e);
                }
            }
        }
    }
}
