package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class a2 implements ws4 {
    public final byte a;
    public final Object b;

    public a2(nh5 nh5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        icc iccVar = icc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((z2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                x23 x23Var = (x23) obj2;
                b23 b23Var = (b23) obj;
                b23Var.getClass();
                Executor executor = x23Var.g;
                if (executor != null) {
                    executor.execute(new t23(x23Var, b23Var, (byte) 0));
                    return iccVar;
                }
                pt5.e("executor");
                throw null;
            case 2:
                v33 v33Var = (v33) obj2;
                qw4 qw4Var = (qw4) obj;
                qw4Var.getClass();
                v33Var.f().execute(new u33(v33Var, qw4Var, (byte) 2));
                return iccVar;
            case 3:
                c43 c43Var = (c43) obj2;
                b23 b23Var2 = (b23) obj;
                b23Var2.getClass();
                Executor executor2 = c43Var.g;
                if (executor2 != null) {
                    executor2.execute(new b43(c43Var, b23Var2, (byte) 2));
                    return iccVar;
                }
                pt5.e("executor");
                throw null;
            case 4:
                fz2 fz2Var = (fz2) obj;
                fz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", fz2Var);
                return new hca(((ica) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                wl7 wl7Var = (wl7) obj;
                wl7Var.c(nh5.d, str);
                nh5.f(wl7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((cm7) obj2).f(null);
                return iccVar;
            default:
                gj8 gj8Var = (gj8) obj2;
                int intValue = ((Integer) obj).intValue();
                return gj8Var.e[intValue] + ": " + gj8Var.i(intValue).a();
        }
    }

    public a2(cm7 cm7Var, bm7 bm7Var) {
        this.a = (byte) 6;
        this.b = cm7Var;
    }

    public a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
