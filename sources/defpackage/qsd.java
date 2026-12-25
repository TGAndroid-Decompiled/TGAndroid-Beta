package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class qsd extends btd {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public qsd(rsd rsdVar, atd atdVar, tx2 tx2Var) {
        super(atdVar);
        this.c = tx2Var;
        this.d = rsdVar;
    }

    @Override
    public final void a() {
        dv5 pqdVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((rsd) obj).c.h((tx2) obj2);
                return;
            default:
                usd usdVar = (usd) obj2;
                nud nudVar = (nud) obj;
                if (usdVar.j(0)) {
                    tx2 tx2Var = nudVar.b;
                    if (tx2Var.d()) {
                        yud yudVar = nudVar.c;
                        rjf.h(yudVar);
                        tx2 tx2Var2 = yudVar.c;
                        if (!tx2Var2.d()) {
                            String valueOf = String.valueOf(tx2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            usdVar.h(tx2Var2);
                            return;
                        }
                        usdVar.H = true;
                        IBinder iBinder = yudVar.b;
                        if (iBinder == null) {
                            pqdVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof dv5) {
                                pqdVar = (dv5) queryLocalInterface;
                            } else {
                                pqdVar = new pqd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        rjf.h(pqdVar);
                        usdVar.I = pqdVar;
                        usdVar.J = yudVar.d;
                        usdVar.K = yudVar.e;
                        usdVar.a();
                        return;
                    } else if (usdVar.x && !tx2Var.b()) {
                        usdVar.g();
                        usdVar.a();
                        return;
                    } else {
                        usdVar.h(tx2Var);
                        return;
                    }
                }
                return;
        }
    }

    public qsd(ssd ssdVar, usd usdVar, usd usdVar2, nud nudVar) {
        super(usdVar);
        this.c = usdVar2;
        this.d = nudVar;
    }
}
