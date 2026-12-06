package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class ied extends ted {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public ied(jed jedVar, sed sedVar, wu2 wu2Var) {
        super(sedVar);
        this.c = wu2Var;
        this.d = jedVar;
    }

    @Override
    public final void a() {
        fn5 hcdVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((jed) obj).c.g((wu2) obj2);
                return;
            default:
                med medVar = (med) obj2;
                fgd fgdVar = (fgd) obj;
                if (medVar.j(0)) {
                    wu2 wu2Var = fgdVar.b;
                    if (wu2Var.c()) {
                        ogd ogdVar = fgdVar.c;
                        r4f.h(ogdVar);
                        wu2 wu2Var2 = ogdVar.c;
                        if (!wu2Var2.c()) {
                            String valueOf = String.valueOf(wu2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            medVar.g(wu2Var2);
                            return;
                        }
                        medVar.E = true;
                        IBinder iBinder = ogdVar.b;
                        if (iBinder == null) {
                            hcdVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof fn5) {
                                hcdVar = (fn5) queryLocalInterface;
                            } else {
                                hcdVar = new hcd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        r4f.h(hcdVar);
                        medVar.F = hcdVar;
                        medVar.G = ogdVar.d;
                        medVar.H = ogdVar.e;
                        medVar.b();
                        return;
                    } else if (medVar.x && !wu2Var.b()) {
                        medVar.f();
                        medVar.b();
                        return;
                    } else {
                        medVar.g(wu2Var);
                        return;
                    }
                }
                return;
        }
    }

    public ied(ked kedVar, med medVar, med medVar2, fgd fgdVar) {
        super(medVar);
        this.c = medVar2;
        this.d = fgdVar;
    }
}
