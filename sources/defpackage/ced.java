package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class ced extends ned {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public ced(ded dedVar, med medVar, su2 su2Var) {
        super(medVar);
        this.c = su2Var;
        this.d = dedVar;
    }

    @Override
    public final void a() {
        zm5 bcdVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ded) obj).c.g((su2) obj2);
                return;
            default:
                ged gedVar = (ged) obj2;
                zfd zfdVar = (zfd) obj;
                if (gedVar.i(0)) {
                    su2 su2Var = zfdVar.b;
                    if (su2Var.c()) {
                        jgd jgdVar = zfdVar.c;
                        n4f.h(jgdVar);
                        su2 su2Var2 = jgdVar.c;
                        if (!su2Var2.c()) {
                            String valueOf = String.valueOf(su2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            gedVar.g(su2Var2);
                            return;
                        }
                        gedVar.E = true;
                        IBinder iBinder = jgdVar.b;
                        if (iBinder == null) {
                            bcdVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof zm5) {
                                bcdVar = (zm5) queryLocalInterface;
                            } else {
                                bcdVar = new bcd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        n4f.h(bcdVar);
                        gedVar.F = bcdVar;
                        gedVar.G = jgdVar.d;
                        gedVar.H = jgdVar.e;
                        gedVar.b();
                        return;
                    } else if (gedVar.x && !su2Var.b()) {
                        gedVar.f();
                        gedVar.b();
                        return;
                    } else {
                        gedVar.g(su2Var);
                        return;
                    }
                }
                return;
        }
    }

    public ced(eed eedVar, ged gedVar, ged gedVar2, zfd zfdVar) {
        super(gedVar);
        this.c = gedVar2;
        this.d = zfdVar;
    }
}
