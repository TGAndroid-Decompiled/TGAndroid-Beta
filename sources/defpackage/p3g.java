package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class p3g extends a4g {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public p3g(q3g q3gVar, z3g z3gVar, vu2 vu2Var) {
        super(z3gVar);
        this.c = vu2Var;
        this.d = q3gVar;
    }

    @Override
    public final void a() {
        jp5 o1gVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((q3g) obj).c.g((vu2) obj2);
                return;
            default:
                t3g t3gVar = (t3g) obj2;
                m5g m5gVar = (m5g) obj;
                if (t3gVar.j(0)) {
                    vu2 vu2Var = m5gVar.b;
                    if (vu2Var.d()) {
                        x5g x5gVar = m5gVar.c;
                        dvh.h(x5gVar);
                        vu2 vu2Var2 = x5gVar.c;
                        if (!vu2Var2.d()) {
                            String valueOf = String.valueOf(vu2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            t3gVar.g(vu2Var2);
                            return;
                        }
                        t3gVar.H = true;
                        IBinder iBinder = x5gVar.b;
                        if (iBinder == null) {
                            o1gVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof jp5) {
                                o1gVar = (jp5) queryLocalInterface;
                            } else {
                                o1gVar = new o1g(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        dvh.h(o1gVar);
                        t3gVar.I = o1gVar;
                        t3gVar.J = x5gVar.d;
                        t3gVar.K = x5gVar.e;
                        t3gVar.a();
                        return;
                    } else if (t3gVar.x && !vu2Var.b()) {
                        t3gVar.f();
                        t3gVar.a();
                        return;
                    } else {
                        t3gVar.g(vu2Var);
                        return;
                    }
                }
                return;
        }
    }

    public p3g(r3g r3gVar, t3g t3gVar, t3g t3gVar2, m5g m5gVar) {
        super(t3gVar);
        this.c = t3gVar2;
        this.d = m5gVar;
    }
}
