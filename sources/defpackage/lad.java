package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class lad extends wad {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public lad(mad madVar, vad vadVar, gt2 gt2Var) {
        super(vadVar);
        this.c = gt2Var;
        this.d = madVar;
    }

    @Override
    public final void a() {
        zk5 k8dVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((mad) obj).c.g((gt2) obj2);
                return;
            default:
                pad padVar = (pad) obj2;
                icd icdVar = (icd) obj;
                if (padVar.i(0)) {
                    gt2 gt2Var = icdVar.b;
                    if (gt2Var.c()) {
                        rcd rcdVar = icdVar.c;
                        r0f.h(rcdVar);
                        gt2 gt2Var2 = rcdVar.c;
                        if (!gt2Var2.c()) {
                            String valueOf = String.valueOf(gt2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            padVar.g(gt2Var2);
                            return;
                        }
                        padVar.E = true;
                        IBinder iBinder = rcdVar.b;
                        if (iBinder == null) {
                            k8dVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof zk5) {
                                k8dVar = (zk5) queryLocalInterface;
                            } else {
                                k8dVar = new k8d(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        r0f.h(k8dVar);
                        padVar.F = k8dVar;
                        padVar.G = rcdVar.d;
                        padVar.H = rcdVar.e;
                        padVar.b();
                        return;
                    } else if (padVar.x && !gt2Var.b()) {
                        padVar.f();
                        padVar.b();
                        return;
                    } else {
                        padVar.g(gt2Var);
                        return;
                    }
                }
                return;
        }
    }

    public lad(nad nadVar, pad padVar, pad padVar2, icd icdVar) {
        super(padVar);
        this.c = padVar2;
        this.d = icdVar;
    }
}
