package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class a2 implements lu4 {
    public final byte a;
    public final Object b;

    public a2(nj5 nj5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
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
                    return ffcVar;
                }
                ov5.e("executor");
                throw null;
            case 2:
                m43 m43Var = (m43) obj2;
                gy4 gy4Var = (gy4) obj;
                gy4Var.getClass();
                m43Var.f().execute(new l43(m43Var, gy4Var, (byte) 2));
                return ffcVar;
            case 3:
                t43 t43Var = (t43) obj2;
                s23 s23Var2 = (s23) obj;
                s23Var2.getClass();
                Executor executor2 = t43Var.g;
                if (executor2 != null) {
                    executor2.execute(new s43(t43Var, s23Var2, (byte) 2));
                    return ffcVar;
                }
                ov5.e("executor");
                throw null;
            case 4:
                wz2 wz2Var = (wz2) obj;
                wz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", wz2Var);
                return new afa(((bfa) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                sn7 sn7Var = (sn7) obj;
                sn7Var.c(nj5.d, str);
                nj5.f(sn7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((yn7) obj2).f(null);
                return ffcVar;
            default:
                zl8 zl8Var = (zl8) obj2;
                int intValue = ((Integer) obj).intValue();
                return zl8Var.e[intValue] + ": " + zl8Var.i(intValue).a();
        }
    }

    public a2(yn7 yn7Var, xn7 xn7Var) {
        this.a = (byte) 6;
        this.b = yn7Var;
    }

    public a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
