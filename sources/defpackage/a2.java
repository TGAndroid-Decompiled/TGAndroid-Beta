package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class a2 implements mu4 {
    public final byte a;
    public final Object b;

    public a2(oj5 oj5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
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
                    return gfcVar;
                }
                pv5.e("executor");
                throw null;
            case 2:
                m43 m43Var = (m43) obj2;
                hy4 hy4Var = (hy4) obj;
                hy4Var.getClass();
                m43Var.f().execute(new l43(m43Var, hy4Var, (byte) 2));
                return gfcVar;
            case 3:
                t43 t43Var = (t43) obj2;
                s23 s23Var2 = (s23) obj;
                s23Var2.getClass();
                Executor executor2 = t43Var.g;
                if (executor2 != null) {
                    executor2.execute(new s43(t43Var, s23Var2, (byte) 2));
                    return gfcVar;
                }
                pv5.e("executor");
                throw null;
            case 4:
                wz2 wz2Var = (wz2) obj;
                wz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", wz2Var);
                return new bfa(((cfa) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                tn7 tn7Var = (tn7) obj;
                tn7Var.c(oj5.d, str);
                oj5.f(tn7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((zn7) obj2).f(null);
                return gfcVar;
            default:
                am8 am8Var = (am8) obj2;
                int intValue = ((Integer) obj).intValue();
                return am8Var.e[intValue] + ": " + am8Var.i(intValue).a();
        }
    }

    public a2(zn7 zn7Var, yn7 yn7Var) {
        this.a = (byte) 6;
        this.b = zn7Var;
    }

    public a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
