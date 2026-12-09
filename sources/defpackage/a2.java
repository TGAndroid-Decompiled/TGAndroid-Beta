package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class a2 implements fv4 {
    public final byte a;
    public final Object b;

    public a2(hl5 hl5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        whc whcVar = whc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((z2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                z33 z33Var = (z33) obj2;
                d33 d33Var = (d33) obj;
                d33Var.getClass();
                Executor executor = z33Var.g;
                if (executor != null) {
                    executor.execute(new v33(z33Var, d33Var, (byte) 0));
                    return whcVar;
                }
                hx5.e("executor");
                throw null;
            case 2:
                w43 w43Var = (w43) obj2;
                az4 az4Var = (az4) obj;
                az4Var.getClass();
                w43Var.f().execute(new v43(w43Var, az4Var, (byte) 2));
                return whcVar;
            case 3:
                d53 d53Var = (d53) obj2;
                d33 d33Var2 = (d33) obj;
                d33Var2.getClass();
                Executor executor2 = d53Var.g;
                if (executor2 != null) {
                    executor2.execute(new c53(d53Var, d33Var2, (byte) 2));
                    return whcVar;
                }
                hx5.e("executor");
                throw null;
            case 4:
                g03 g03Var = (g03) obj;
                g03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", g03Var);
                return new oha(((pha) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                rp7 rp7Var = (rp7) obj;
                rp7Var.c(hl5.d, str);
                hl5.f(rp7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((xp7) obj2).f(null);
                return whcVar;
            default:
                vo8 vo8Var = (vo8) obj2;
                int intValue = ((Integer) obj).intValue();
                return vo8Var.e[intValue] + ": " + vo8Var.i(intValue).a();
        }
    }

    public a2(xp7 xp7Var, wp7 wp7Var) {
        this.a = (byte) 6;
        this.b = xp7Var;
    }

    public a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
