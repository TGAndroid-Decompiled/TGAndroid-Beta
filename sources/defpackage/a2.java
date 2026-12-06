package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class a2 implements av4 {
    public final byte a;
    public final Object b;

    public a2(dk5 dk5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        chc chcVar = chc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((z2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                t33 t33Var = (t33) obj2;
                x23 x23Var = (x23) obj;
                x23Var.getClass();
                Executor executor = t33Var.g;
                if (executor != null) {
                    executor.execute(new p33(t33Var, x23Var, (byte) 0));
                    return chcVar;
                }
                dw5.e("executor");
                throw null;
            case 2:
                q43 q43Var = (q43) obj2;
                wy4 wy4Var = (wy4) obj;
                wy4Var.getClass();
                q43Var.f().execute(new p43(q43Var, wy4Var, (byte) 2));
                return chcVar;
            case 3:
                x43 x43Var = (x43) obj2;
                x23 x23Var2 = (x23) obj;
                x23Var2.getClass();
                Executor executor2 = x43Var.g;
                if (executor2 != null) {
                    executor2.execute(new w43(x43Var, x23Var2, (byte) 2));
                    return chcVar;
                }
                dw5.e("executor");
                throw null;
            case 4:
                b03 b03Var = (b03) obj;
                b03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", b03Var);
                return new tga(((uga) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                ko7 ko7Var = (ko7) obj;
                ko7Var.c(dk5.d, str);
                dk5.f(ko7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((qo7) obj2).f(null);
                return chcVar;
            default:
                on8 on8Var = (on8) obj2;
                int intValue = ((Integer) obj).intValue();
                return on8Var.e[intValue] + ": " + on8Var.i(intValue).a();
        }
    }

    public a2(qo7 qo7Var, po7 po7Var) {
        this.a = (byte) 6;
        this.b = qo7Var;
    }

    public a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
