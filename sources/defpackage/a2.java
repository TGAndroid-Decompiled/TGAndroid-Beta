package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class a2 implements rs4 {
    public final byte a;
    public final Object b;

    public a2(sg5 sg5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((z2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                a23 a23Var = (a23) obj2;
                f13 f13Var = (f13) obj;
                f13Var.getClass();
                Executor executor = a23Var.g;
                if (executor != null) {
                    executor.execute(new w13(a23Var, f13Var, (byte) 0));
                    return xbcVar;
                }
                us5.e("executor");
                throw null;
            case 2:
                x23 x23Var = (x23) obj2;
                vv4 vv4Var = (vv4) obj;
                vv4Var.getClass();
                x23Var.f().execute(new w23(x23Var, vv4Var, (byte) 2));
                return xbcVar;
            case 3:
                e33 e33Var = (e33) obj2;
                f13 f13Var2 = (f13) obj;
                f13Var2.getClass();
                Executor executor2 = e33Var.g;
                if (executor2 != null) {
                    executor2.execute(new d33(e33Var, f13Var2, (byte) 2));
                    return xbcVar;
                }
                us5.e("executor");
                throw null;
            case 4:
                iy2 iy2Var = (iy2) obj;
                iy2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", iy2Var);
                return new bca(((cca) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                bl7 bl7Var = (bl7) obj;
                bl7Var.c(sg5.d, str);
                sg5.f(bl7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((hl7) obj2).f(null);
                return xbcVar;
            default:
                wi8 wi8Var = (wi8) obj2;
                int intValue = ((Integer) obj).intValue();
                return wi8Var.e[intValue] + ": " + wi8Var.i(intValue).a();
        }
    }

    public a2(hl7 hl7Var, gl7 gl7Var) {
        this.a = (byte) 6;
        this.b = hl7Var;
    }

    public a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
