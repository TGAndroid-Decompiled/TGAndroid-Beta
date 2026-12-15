package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class vgd extends ghd {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public vgd(wgd wgdVar, fhd fhdVar, mv2 mv2Var) {
        super(fhdVar);
        this.c = mv2Var;
        this.d = wgdVar;
    }

    @Override
    public final void a() {
        fp5 uedVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((wgd) obj).c.f((mv2) obj2);
                return;
            default:
                zgd zgdVar = (zgd) obj2;
                sid sidVar = (sid) obj;
                if (zgdVar.i(0)) {
                    mv2 mv2Var = sidVar.b;
                    if (mv2Var.c()) {
                        djd djdVar = sidVar.c;
                        j7f.h(djdVar);
                        mv2 mv2Var2 = djdVar.c;
                        if (!mv2Var2.c()) {
                            String valueOf = String.valueOf(mv2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            zgdVar.f(mv2Var2);
                            return;
                        }
                        zgdVar.E = true;
                        IBinder iBinder = djdVar.b;
                        if (iBinder == null) {
                            uedVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof fp5) {
                                uedVar = (fp5) queryLocalInterface;
                            } else {
                                uedVar = new ued(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        j7f.h(uedVar);
                        zgdVar.F = uedVar;
                        zgdVar.G = djdVar.d;
                        zgdVar.H = djdVar.e;
                        zgdVar.b();
                        return;
                    } else if (zgdVar.x && !mv2Var.b()) {
                        zgdVar.e();
                        zgdVar.b();
                        return;
                    } else {
                        zgdVar.f(mv2Var);
                        return;
                    }
                }
                return;
        }
    }

    public vgd(xgd xgdVar, zgd zgdVar, zgd zgdVar2, sid sidVar) {
        super(zgdVar);
        this.c = zgdVar2;
        this.d = sidVar;
    }
}
