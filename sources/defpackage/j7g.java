package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class j7g extends u7g {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public j7g(k7g k7gVar, t7g t7gVar, wu2 wu2Var) {
        super(t7gVar);
        this.c = wu2Var;
        this.d = k7gVar;
    }

    @Override
    public final void a() {
        lp5 i5gVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((k7g) obj).c.g((wu2) obj2);
                return;
            default:
                n7g n7gVar = (n7g) obj2;
                g9g g9gVar = (g9g) obj;
                if (n7gVar.j(0)) {
                    wu2 wu2Var = g9gVar.b;
                    if (wu2Var.d()) {
                        r9g r9gVar = g9gVar.c;
                        ryh.h(r9gVar);
                        wu2 wu2Var2 = r9gVar.c;
                        if (!wu2Var2.d()) {
                            String valueOf = String.valueOf(wu2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            n7gVar.g(wu2Var2);
                            return;
                        }
                        n7gVar.H = true;
                        IBinder iBinder = r9gVar.b;
                        if (iBinder == null) {
                            i5gVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof lp5) {
                                i5gVar = (lp5) queryLocalInterface;
                            } else {
                                i5gVar = new i5g(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        ryh.h(i5gVar);
                        n7gVar.I = i5gVar;
                        n7gVar.J = r9gVar.d;
                        n7gVar.K = r9gVar.e;
                        n7gVar.a();
                        return;
                    } else if (n7gVar.x && !wu2Var.b()) {
                        n7gVar.f();
                        n7gVar.a();
                        return;
                    } else {
                        n7gVar.g(wu2Var);
                        return;
                    }
                }
                return;
        }
    }

    public j7g(l7g l7gVar, n7g n7gVar, n7g n7gVar2, g9g g9gVar) {
        super(n7gVar);
        this.c = n7gVar2;
        this.d = g9gVar;
    }
}
