package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class a2 implements tt4 {
    public final byte a;
    public final Object b;

    public a2(ui5 ui5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        jec jecVar = jec.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((z2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                v23 v23Var = (v23) obj2;
                z13 z13Var = (z13) obj;
                z13Var.getClass();
                Executor executor = v23Var.g;
                if (executor != null) {
                    executor.execute(new r23(v23Var, z13Var, (byte) 0));
                    return jecVar;
                }
                vu5.e("executor");
                throw null;
            case 2:
                t33 t33Var = (t33) obj2;
                nx4 nx4Var = (nx4) obj;
                nx4Var.getClass();
                t33Var.f().execute(new s33(t33Var, nx4Var, (byte) 2));
                return jecVar;
            case 3:
                a43 a43Var = (a43) obj2;
                z13 z13Var2 = (z13) obj;
                z13Var2.getClass();
                Executor executor2 = a43Var.g;
                if (executor2 != null) {
                    executor2.execute(new z33(a43Var, z13Var2, (byte) 2));
                    return jecVar;
                }
                vu5.e("executor");
                throw null;
            case 4:
                dz2 dz2Var = (dz2) obj;
                dz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", dz2Var);
                return new lea(((mea) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                dn7 dn7Var = (dn7) obj;
                dn7Var.c(ui5.d, str);
                ui5.f(dn7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((jn7) obj2).f(null);
                return jecVar;
            default:
                jl8 jl8Var = (jl8) obj2;
                int intValue = ((Integer) obj).intValue();
                return jl8Var.e[intValue] + ": " + jl8Var.i(intValue).a();
        }
    }

    public a2(jn7 jn7Var, in7 in7Var) {
        this.a = (byte) 6;
        this.b = jn7Var;
    }

    public a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
