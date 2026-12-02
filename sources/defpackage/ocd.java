package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class ocd extends zcd {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public ocd(pcd pcdVar, ycd ycdVar, ru2 ru2Var) {
        super(ycdVar);
        this.c = ru2Var;
        this.d = pcdVar;
    }

    @Override
    public final void a() {
        rm5 nadVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((pcd) obj).c.g((ru2) obj2);
                return;
            default:
                scd scdVar = (scd) obj2;
                led ledVar = (led) obj;
                if (scdVar.i(0)) {
                    ru2 ru2Var = ledVar.b;
                    if (ru2Var.c()) {
                        ued uedVar = ledVar.c;
                        v2f.h(uedVar);
                        ru2 ru2Var2 = uedVar.c;
                        if (!ru2Var2.c()) {
                            String valueOf = String.valueOf(ru2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            scdVar.g(ru2Var2);
                            return;
                        }
                        scdVar.E = true;
                        IBinder iBinder = uedVar.b;
                        if (iBinder == null) {
                            nadVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof rm5) {
                                nadVar = (rm5) queryLocalInterface;
                            } else {
                                nadVar = new nad(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        v2f.h(nadVar);
                        scdVar.F = nadVar;
                        scdVar.G = uedVar.d;
                        scdVar.H = uedVar.e;
                        scdVar.b();
                        return;
                    } else if (scdVar.x && !ru2Var.b()) {
                        scdVar.f();
                        scdVar.b();
                        return;
                    } else {
                        scdVar.g(ru2Var);
                        return;
                    }
                }
                return;
        }
    }

    public ocd(qcd qcdVar, scd scdVar, scd scdVar2, led ledVar) {
        super(scdVar);
        this.c = scdVar2;
        this.d = ledVar;
    }
}
