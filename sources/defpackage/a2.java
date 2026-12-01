package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class a2 implements st4 {
    public final byte a;
    public final Object b;

    public a2(ti5 ti5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        gec gecVar = gec.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((z2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                v23 v23Var = (v23) obj2;
                z13 z13Var = (z13) obj;
                z13Var.getClass();
                Executor executor = v23Var.g;
                if (executor != null) {
                    executor.execute(new r23(v23Var, z13Var, (byte) 0));
                    return gecVar;
                }
                uu5.e("executor");
                throw null;
            case 2:
                t33 t33Var = (t33) obj2;
                mx4 mx4Var = (mx4) obj;
                mx4Var.getClass();
                t33Var.f().execute(new s33(t33Var, mx4Var, (byte) 2));
                return gecVar;
            case 3:
                a43 a43Var = (a43) obj2;
                z13 z13Var2 = (z13) obj;
                z13Var2.getClass();
                Executor executor2 = a43Var.g;
                if (executor2 != null) {
                    executor2.execute(new z33(a43Var, z13Var2, (byte) 2));
                    return gecVar;
                }
                uu5.e("executor");
                throw null;
            case 4:
                dz2 dz2Var = (dz2) obj;
                dz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", dz2Var);
                return new iea(((jea) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                cn7 cn7Var = (cn7) obj;
                cn7Var.c(ti5.d, str);
                ti5.f(cn7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((in7) obj2).f(null);
                return gecVar;
            default:
                gl8 gl8Var = (gl8) obj2;
                int intValue = ((Integer) obj).intValue();
                return gl8Var.e[intValue] + ": " + gl8Var.i(intValue).a();
        }
    }

    public a2(in7 in7Var, hn7 hn7Var) {
        this.a = (byte) 6;
        this.b = in7Var;
    }

    public a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
