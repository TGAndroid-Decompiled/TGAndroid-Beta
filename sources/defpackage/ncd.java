package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class ncd extends ycd {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public ncd(ocd ocdVar, xcd xcdVar, ru2 ru2Var) {
        super(xcdVar);
        this.c = ru2Var;
        this.d = ocdVar;
    }

    @Override
    public final void a() {
        qm5 madVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ocd) obj).c.g((ru2) obj2);
                return;
            default:
                rcd rcdVar = (rcd) obj2;
                ked kedVar = (ked) obj;
                if (rcdVar.i(0)) {
                    ru2 ru2Var = kedVar.b;
                    if (ru2Var.c()) {
                        ted tedVar = kedVar.c;
                        u2f.h(tedVar);
                        ru2 ru2Var2 = tedVar.c;
                        if (!ru2Var2.c()) {
                            String valueOf = String.valueOf(ru2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            rcdVar.g(ru2Var2);
                            return;
                        }
                        rcdVar.E = true;
                        IBinder iBinder = tedVar.b;
                        if (iBinder == null) {
                            madVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof qm5) {
                                madVar = (qm5) queryLocalInterface;
                            } else {
                                madVar = new mad(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        u2f.h(madVar);
                        rcdVar.F = madVar;
                        rcdVar.G = tedVar.d;
                        rcdVar.H = tedVar.e;
                        rcdVar.b();
                        return;
                    } else if (rcdVar.x && !ru2Var.b()) {
                        rcdVar.f();
                        rcdVar.b();
                        return;
                    } else {
                        rcdVar.g(ru2Var);
                        return;
                    }
                }
                return;
        }
    }

    public ncd(pcd pcdVar, rcd rcdVar, rcd rcdVar2, ked kedVar) {
        super(rcdVar);
        this.c = rcdVar2;
        this.d = kedVar;
    }
}
