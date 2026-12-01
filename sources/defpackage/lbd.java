package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class lbd extends wbd {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public lbd(mbd mbdVar, vbd vbdVar, zt2 zt2Var) {
        super(vbdVar);
        this.c = zt2Var;
        this.d = mbdVar;
    }

    @Override
    public final void a() {
        wl5 k9dVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((mbd) obj).c.g((zt2) obj2);
                return;
            default:
                pbd pbdVar = (pbd) obj2;
                idd iddVar = (idd) obj;
                if (pbdVar.i(0)) {
                    zt2 zt2Var = iddVar.b;
                    if (zt2Var.c()) {
                        rdd rddVar = iddVar.c;
                        t1f.h(rddVar);
                        zt2 zt2Var2 = rddVar.c;
                        if (!zt2Var2.c()) {
                            String valueOf = String.valueOf(zt2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            pbdVar.g(zt2Var2);
                            return;
                        }
                        pbdVar.E = true;
                        IBinder iBinder = rddVar.b;
                        if (iBinder == null) {
                            k9dVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof wl5) {
                                k9dVar = (wl5) queryLocalInterface;
                            } else {
                                k9dVar = new k9d(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        t1f.h(k9dVar);
                        pbdVar.F = k9dVar;
                        pbdVar.G = rddVar.d;
                        pbdVar.H = rddVar.e;
                        pbdVar.b();
                        return;
                    } else if (pbdVar.x && !zt2Var.b()) {
                        pbdVar.f();
                        pbdVar.b();
                        return;
                    } else {
                        pbdVar.g(zt2Var);
                        return;
                    }
                }
                return;
        }
    }

    public lbd(nbd nbdVar, pbd pbdVar, pbd pbdVar2, idd iddVar) {
        super(pbdVar);
        this.c = pbdVar2;
        this.d = iddVar;
    }
}
