package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class a2 implements nu4 {
    public final byte a;
    public final Object b;

    public a2(pj5 pj5Var, String str) {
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
                p33 p33Var = (p33) obj2;
                t23 t23Var = (t23) obj;
                t23Var.getClass();
                Executor executor = p33Var.g;
                if (executor != null) {
                    executor.execute(new l33(p33Var, t23Var, (byte) 0));
                    return gfcVar;
                }
                qv5.e("executor");
                throw null;
            case 2:
                n43 n43Var = (n43) obj2;
                iy4 iy4Var = (iy4) obj;
                iy4Var.getClass();
                n43Var.f().execute(new m43(n43Var, iy4Var, (byte) 2));
                return gfcVar;
            case 3:
                u43 u43Var = (u43) obj2;
                t23 t23Var2 = (t23) obj;
                t23Var2.getClass();
                Executor executor2 = u43Var.g;
                if (executor2 != null) {
                    executor2.execute(new t43(u43Var, t23Var2, (byte) 2));
                    return gfcVar;
                }
                qv5.e("executor");
                throw null;
            case 4:
                xz2 xz2Var = (xz2) obj;
                xz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", xz2Var);
                return new bfa(((cfa) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                tn7 tn7Var = (tn7) obj;
                tn7Var.c(pj5.d, str);
                pj5.f(tn7Var, str);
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
