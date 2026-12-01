package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class pbd extends acd {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public pbd(qbd qbdVar, zbd zbdVar, zt2 zt2Var) {
        super(zbdVar);
        this.c = zt2Var;
        this.d = qbdVar;
    }

    @Override
    public final void a() {
        wl5 o9dVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((qbd) obj).c.g((zt2) obj2);
                return;
            default:
                tbd tbdVar = (tbd) obj2;
                mdd mddVar = (mdd) obj;
                if (tbdVar.i(0)) {
                    zt2 zt2Var = mddVar.b;
                    if (zt2Var.c()) {
                        vdd vddVar = mddVar.c;
                        x1f.h(vddVar);
                        zt2 zt2Var2 = vddVar.c;
                        if (!zt2Var2.c()) {
                            String valueOf = String.valueOf(zt2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            tbdVar.g(zt2Var2);
                            return;
                        }
                        tbdVar.E = true;
                        IBinder iBinder = vddVar.b;
                        if (iBinder == null) {
                            o9dVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof wl5) {
                                o9dVar = (wl5) queryLocalInterface;
                            } else {
                                o9dVar = new o9d(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        x1f.h(o9dVar);
                        tbdVar.F = o9dVar;
                        tbdVar.G = vddVar.d;
                        tbdVar.H = vddVar.e;
                        tbdVar.b();
                        return;
                    } else if (tbdVar.x && !zt2Var.b()) {
                        tbdVar.f();
                        tbdVar.b();
                        return;
                    } else {
                        tbdVar.g(zt2Var);
                        return;
                    }
                }
                return;
        }
    }

    public pbd(rbd rbdVar, tbd tbdVar, tbd tbdVar2, mdd mddVar) {
        super(tbdVar);
        this.c = tbdVar2;
        this.d = mddVar;
    }
}
