package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class obd extends zbd {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public obd(pbd pbdVar, ybd ybdVar, zt2 zt2Var) {
        super(ybdVar);
        this.c = zt2Var;
        this.d = pbdVar;
    }

    @Override
    public final void a() {
        xl5 n9dVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((pbd) obj).c.g((zt2) obj2);
                return;
            default:
                sbd sbdVar = (sbd) obj2;
                ldd lddVar = (ldd) obj;
                if (sbdVar.i(0)) {
                    zt2 zt2Var = lddVar.b;
                    if (zt2Var.c()) {
                        udd uddVar = lddVar.c;
                        w1f.h(uddVar);
                        zt2 zt2Var2 = uddVar.c;
                        if (!zt2Var2.c()) {
                            String valueOf = String.valueOf(zt2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            sbdVar.g(zt2Var2);
                            return;
                        }
                        sbdVar.E = true;
                        IBinder iBinder = uddVar.b;
                        if (iBinder == null) {
                            n9dVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof xl5) {
                                n9dVar = (xl5) queryLocalInterface;
                            } else {
                                n9dVar = new n9d(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        w1f.h(n9dVar);
                        sbdVar.F = n9dVar;
                        sbdVar.G = uddVar.d;
                        sbdVar.H = uddVar.e;
                        sbdVar.b();
                        return;
                    } else if (sbdVar.x && !zt2Var.b()) {
                        sbdVar.f();
                        sbdVar.b();
                        return;
                    } else {
                        sbdVar.g(zt2Var);
                        return;
                    }
                }
                return;
        }
    }

    public obd(qbd qbdVar, sbd sbdVar, sbd sbdVar2, ldd lddVar) {
        super(sbdVar);
        this.c = sbdVar2;
        this.d = lddVar;
    }
}
