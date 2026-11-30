package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class a2 implements ws4 {
    public final byte a;
    public final Object b;

    public a2(wh5 wh5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        edc edcVar = edc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((z2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                b23 b23Var = (b23) obj2;
                g13 g13Var = (g13) obj;
                g13Var.getClass();
                Executor executor = b23Var.g;
                if (executor != null) {
                    executor.execute(new x13(b23Var, g13Var, (byte) 0));
                    return edcVar;
                }
                xt5.e("executor");
                throw null;
            case 2:
                z23 z23Var = (z23) obj2;
                qw4 qw4Var = (qw4) obj;
                qw4Var.getClass();
                z23Var.f().execute(new y23(z23Var, qw4Var, (byte) 2));
                return edcVar;
            case 3:
                g33 g33Var = (g33) obj2;
                g13 g13Var2 = (g13) obj;
                g13Var2.getClass();
                Executor executor2 = g33Var.g;
                if (executor2 != null) {
                    executor2.execute(new f33(g33Var, g13Var2, (byte) 2));
                    return edcVar;
                }
                xt5.e("executor");
                throw null;
            case 4:
                ky2 ky2Var = (ky2) obj;
                ky2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", ky2Var);
                return new hda(((ida) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                dm7 dm7Var = (dm7) obj;
                dm7Var.c(wh5.d, str);
                wh5.f(dm7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((jm7) obj2).f(null);
                return edcVar;
            default:
                ek8 ek8Var = (ek8) obj2;
                int intValue = ((Integer) obj).intValue();
                return ek8Var.e[intValue] + ": " + ek8Var.i(intValue).a();
        }
    }

    public a2(jm7 jm7Var, im7 im7Var) {
        this.a = (byte) 6;
        this.b = jm7Var;
    }

    public a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
