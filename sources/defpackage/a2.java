package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class a2 implements vv4 {
    public final byte a;
    public final Object b;

    public a2(gm5 gm5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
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
                    return qjcVar;
                }
                gy5.e("executor");
                throw null;
            case 2:
                i53 i53Var = (i53) obj2;
                rz4 rz4Var = (rz4) obj;
                rz4Var.getClass();
                i53Var.f().execute(new h53(i53Var, rz4Var, (byte) 2));
                return qjcVar;
            case 3:
                p53 p53Var = (p53) obj2;
                o33 o33Var2 = (o33) obj;
                o33Var2.getClass();
                Executor executor2 = p53Var.g;
                if (executor2 != null) {
                    executor2.execute(new o53(p53Var, o33Var2, (byte) 2));
                    return qjcVar;
                }
                gy5.e("executor");
                throw null;
            case 4:
                q03 q03Var = (q03) obj;
                q03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", q03Var);
                return new wia(((xia) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                gq7 gq7Var = (gq7) obj;
                gq7Var.c(gm5.d, str);
                gm5.f(gq7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((mq7) obj2).f(null);
                return qjcVar;
            default:
                rp8 rp8Var = (rp8) obj2;
                int intValue = ((Integer) obj).intValue();
                return rp8Var.e[intValue] + ": " + rp8Var.i(intValue).a();
        }
    }

    public a2(mq7 mq7Var, lq7 lq7Var) {
        this.a = (byte) 6;
        this.b = mq7Var;
    }

    public a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
