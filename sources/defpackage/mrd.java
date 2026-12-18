package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class mrd extends xrd {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public mrd(nrd nrdVar, wrd wrdVar, sw2 sw2Var) {
        super(wrdVar);
        this.c = sw2Var;
        this.d = nrdVar;
    }

    @Override
    public final void a() {
        au5 kpdVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((nrd) obj).c.h((sw2) obj2);
                return;
            default:
                qrd qrdVar = (qrd) obj2;
                jtd jtdVar = (jtd) obj;
                if (qrdVar.j(0)) {
                    sw2 sw2Var = jtdVar.b;
                    if (sw2Var.c()) {
                        utd utdVar = jtdVar.c;
                        mif.h(utdVar);
                        sw2 sw2Var2 = utdVar.c;
                        if (!sw2Var2.c()) {
                            String valueOf = String.valueOf(sw2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            qrdVar.h(sw2Var2);
                            return;
                        }
                        qrdVar.H = true;
                        IBinder iBinder = utdVar.b;
                        if (iBinder == null) {
                            kpdVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof au5) {
                                kpdVar = (au5) queryLocalInterface;
                            } else {
                                kpdVar = new kpd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        mif.h(kpdVar);
                        qrdVar.I = kpdVar;
                        qrdVar.J = utdVar.d;
                        qrdVar.K = utdVar.e;
                        qrdVar.c();
                        return;
                    } else if (qrdVar.x && !sw2Var.b()) {
                        qrdVar.g();
                        qrdVar.c();
                        return;
                    } else {
                        qrdVar.h(sw2Var);
                        return;
                    }
                }
                return;
        }
    }

    public mrd(ord ordVar, qrd qrdVar, qrd qrdVar2, jtd jtdVar) {
        super(qrdVar);
        this.c = qrdVar2;
        this.d = jtdVar;
    }
}
