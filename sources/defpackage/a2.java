package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class a2 implements sv4 {
    public final byte a;
    public final Object b;

    public a2(dm5 dm5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((z2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                k43 k43Var = (k43) obj2;
                o33 o33Var = (o33) obj;
                o33Var.getClass();
                Executor executor = k43Var.g;
                if (executor != null) {
                    executor.execute(new g43(k43Var, o33Var, (byte) 0));
                    return mjcVar;
                }
                dy5.e("executor");
                throw null;
            case 2:
                i53 i53Var = (i53) obj2;
                oz4 oz4Var = (oz4) obj;
                oz4Var.getClass();
                i53Var.f().execute(new h53(i53Var, oz4Var, (byte) 2));
                return mjcVar;
            case 3:
                p53 p53Var = (p53) obj2;
                o33 o33Var2 = (o33) obj;
                o33Var2.getClass();
                Executor executor2 = p53Var.g;
                if (executor2 != null) {
                    executor2.execute(new o53(p53Var, o33Var2, (byte) 2));
                    return mjcVar;
                }
                dy5.e("executor");
                throw null;
            case 4:
                q03 q03Var = (q03) obj;
                q03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", q03Var);
                return new tia(((uia) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                dq7 dq7Var = (dq7) obj;
                dq7Var.c(dm5.d, str);
                dm5.f(dq7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((jq7) obj2).f(null);
                return mjcVar;
            default:
                op8 op8Var = (op8) obj2;
                int intValue = ((Integer) obj).intValue();
                return op8Var.e[intValue] + ": " + op8Var.i(intValue).a();
        }
    }

    public a2(jq7 jq7Var, iq7 iq7Var) {
        this.a = (byte) 6;
        this.b = jq7Var;
    }

    public a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
