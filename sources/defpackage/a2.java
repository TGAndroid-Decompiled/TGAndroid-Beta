package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class a2 implements dv4 {
    public final byte a;
    public final Object b;

    public a2(gl5 gl5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((z2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                x33 x33Var = (x33) obj2;
                b33 b33Var = (b33) obj;
                b33Var.getClass();
                Executor executor = x33Var.g;
                if (executor != null) {
                    executor.execute(new t33(x33Var, b33Var, (byte) 0));
                    return mhcVar;
                }
                fx5.e("executor");
                throw null;
            case 2:
                u43 u43Var = (u43) obj2;
                yy4 yy4Var = (yy4) obj;
                yy4Var.getClass();
                u43Var.f().execute(new t43(u43Var, yy4Var, (byte) 2));
                return mhcVar;
            case 3:
                b53 b53Var = (b53) obj2;
                b33 b33Var2 = (b33) obj;
                b33Var2.getClass();
                Executor executor2 = b53Var.g;
                if (executor2 != null) {
                    executor2.execute(new a53(b53Var, b33Var2, (byte) 2));
                    return mhcVar;
                }
                fx5.e("executor");
                throw null;
            case 4:
                d03 d03Var = (d03) obj;
                d03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", d03Var);
                return new gha(((hha) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                ep7 ep7Var = (ep7) obj;
                ep7Var.c(gl5.d, str);
                gl5.f(ep7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((kp7) obj2).f(null);
                return mhcVar;
            default:
                lo8 lo8Var = (lo8) obj2;
                int intValue = ((Integer) obj).intValue();
                return lo8Var.e[intValue] + ": " + lo8Var.i(intValue).a();
        }
    }

    public a2(kp7 kp7Var, jp7 jp7Var) {
        this.a = (byte) 6;
        this.b = kp7Var;
    }

    public a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
