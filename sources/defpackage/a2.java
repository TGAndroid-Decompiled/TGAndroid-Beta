package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class a2 implements vu4 {
    public final byte a;
    public final Object b;

    public a2(xj5 xj5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((z2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                o33 o33Var = (o33) obj2;
                s23 s23Var = (s23) obj;
                s23Var.getClass();
                Executor executor = o33Var.g;
                if (executor != null) {
                    executor.execute(new k33(o33Var, s23Var, (byte) 0));
                    return vgcVar;
                }
                yv5.e("executor");
                throw null;
            case 2:
                n43 n43Var = (n43) obj2;
                qy4 qy4Var = (qy4) obj;
                qy4Var.getClass();
                n43Var.f().execute(new m43(n43Var, qy4Var, (byte) 2));
                return vgcVar;
            case 3:
                u43 u43Var = (u43) obj2;
                s23 s23Var2 = (s23) obj;
                s23Var2.getClass();
                Executor executor2 = u43Var.g;
                if (executor2 != null) {
                    executor2.execute(new t43(u43Var, s23Var2, (byte) 2));
                    return vgcVar;
                }
                yv5.e("executor");
                throw null;
            case 4:
                wz2 wz2Var = (wz2) obj;
                wz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", wz2Var);
                return new iga(((jga) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                eo7 eo7Var = (eo7) obj;
                eo7Var.c(xj5.d, str);
                xj5.f(eo7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((ko7) obj2).f(null);
                return vgcVar;
            default:
                hn8 hn8Var = (hn8) obj2;
                int intValue = ((Integer) obj).intValue();
                return hn8Var.e[intValue] + ": " + hn8Var.i(intValue).a();
        }
    }

    public a2(ko7 ko7Var, jo7 jo7Var) {
        this.a = (byte) 6;
        this.b = ko7Var;
    }

    public a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
