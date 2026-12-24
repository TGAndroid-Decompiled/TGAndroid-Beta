package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class a2 implements aw4 {
    public final byte a;
    public final Object b;

    public a2(rm5 rm5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        emc emcVar = emc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((z2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                g43 g43Var = (g43) obj2;
                l33 l33Var = (l33) obj;
                l33Var.getClass();
                Executor executor = g43Var.g;
                if (executor != null) {
                    executor.execute(new c43(g43Var, l33Var, (byte) 0));
                    return emcVar;
                }
                ry5.e("executor");
                throw null;
            case 2:
                e53 e53Var = (e53) obj2;
                vz4 vz4Var = (vz4) obj;
                vz4Var.getClass();
                e53Var.f().execute(new d53(e53Var, vz4Var, (byte) 2));
                return emcVar;
            case 3:
                l53 l53Var = (l53) obj2;
                l33 l33Var2 = (l33) obj;
                l33Var2.getClass();
                Executor executor2 = l53Var.g;
                if (executor2 != null) {
                    executor2.execute(new k53(l53Var, l33Var2, (byte) 2));
                    return emcVar;
                }
                ry5.e("executor");
                throw null;
            case 4:
                n03 n03Var = (n03) obj;
                n03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", n03Var);
                return new ska(((tka) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                ir7 ir7Var = (ir7) obj;
                ir7Var.c(rm5.d, str);
                rm5.f(ir7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((or7) obj2).f(null);
                return emcVar;
            default:
                hr8 hr8Var = (hr8) obj2;
                int intValue = ((Integer) obj).intValue();
                return hr8Var.e[intValue] + ": " + hr8Var.i(intValue).a();
        }
    }

    public a2(or7 or7Var, nr7 nr7Var) {
        this.a = (byte) 6;
        this.b = or7Var;
    }

    public a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
