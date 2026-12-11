package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class ued extends ffd {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public ued(ved vedVar, efd efdVar, av2 av2Var) {
        super(efdVar);
        this.c = av2Var;
        this.d = vedVar;
    }

    @Override
    public final void a() {
        io5 tcdVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ved) obj).c.g((av2) obj2);
                return;
            default:
                yed yedVar = (yed) obj2;
                rgd rgdVar = (rgd) obj;
                if (yedVar.i(0)) {
                    av2 av2Var = rgdVar.b;
                    if (av2Var.c()) {
                        ahd ahdVar = rgdVar.c;
                        f5f.h(ahdVar);
                        av2 av2Var2 = ahdVar.c;
                        if (!av2Var2.c()) {
                            String valueOf = String.valueOf(av2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            yedVar.g(av2Var2);
                            return;
                        }
                        yedVar.E = true;
                        IBinder iBinder = ahdVar.b;
                        if (iBinder == null) {
                            tcdVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof io5) {
                                tcdVar = (io5) queryLocalInterface;
                            } else {
                                tcdVar = new tcd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        f5f.h(tcdVar);
                        yedVar.F = tcdVar;
                        yedVar.G = ahdVar.d;
                        yedVar.H = ahdVar.e;
                        yedVar.b();
                        return;
                    } else if (yedVar.x && !av2Var.b()) {
                        yedVar.f();
                        yedVar.b();
                        return;
                    } else {
                        yedVar.g(av2Var);
                        return;
                    }
                }
                return;
        }
    }

    public ued(wed wedVar, yed yedVar, yed yedVar2, rgd rgdVar) {
        super(yedVar);
        this.c = yedVar2;
        this.d = rgdVar;
    }
}
