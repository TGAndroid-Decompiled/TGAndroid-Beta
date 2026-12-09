package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class bfd extends mfd {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public bfd(cfd cfdVar, lfd lfdVar, bv2 bv2Var) {
        super(lfdVar);
        this.c = bv2Var;
        this.d = cfdVar;
    }

    @Override
    public final void a() {
        jo5 addVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((cfd) obj).c.g((bv2) obj2);
                return;
            default:
                ffd ffdVar = (ffd) obj2;
                ygd ygdVar = (ygd) obj;
                if (ffdVar.i(0)) {
                    bv2 bv2Var = ygdVar.b;
                    if (bv2Var.c()) {
                        ihd ihdVar = ygdVar.c;
                        o5f.h(ihdVar);
                        bv2 bv2Var2 = ihdVar.c;
                        if (!bv2Var2.c()) {
                            String valueOf = String.valueOf(bv2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            ffdVar.g(bv2Var2);
                            return;
                        }
                        ffdVar.E = true;
                        IBinder iBinder = ihdVar.b;
                        if (iBinder == null) {
                            addVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof jo5) {
                                addVar = (jo5) queryLocalInterface;
                            } else {
                                addVar = new add(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        o5f.h(addVar);
                        ffdVar.F = addVar;
                        ffdVar.G = ihdVar.d;
                        ffdVar.H = ihdVar.e;
                        ffdVar.b();
                        return;
                    } else if (ffdVar.x && !bv2Var.b()) {
                        ffdVar.f();
                        ffdVar.b();
                        return;
                    } else {
                        ffdVar.g(bv2Var);
                        return;
                    }
                }
                return;
        }
    }

    public bfd(dfd dfdVar, ffd ffdVar, ffd ffdVar2, ygd ygdVar) {
        super(ffdVar);
        this.c = ffdVar2;
        this.d = ygdVar;
    }
}
