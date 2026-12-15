package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
public final class mgd extends xgd {
    public final byte b = 0;
    public final Object c;
    public final Object d;

    public mgd(ngd ngdVar, wgd wgdVar, mv2 mv2Var) {
        super(wgdVar);
        this.c = mv2Var;
        this.d = ngdVar;
    }

    @Override
    public final void a() {
        dp5 ledVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ngd) obj).c.f((mv2) obj2);
                return;
            default:
                qgd qgdVar = (qgd) obj2;
                jid jidVar = (jid) obj;
                if (qgdVar.i(0)) {
                    mv2 mv2Var = jidVar.b;
                    if (mv2Var.c()) {
                        uid uidVar = jidVar.c;
                        z6f.h(uidVar);
                        mv2 mv2Var2 = uidVar.c;
                        if (!mv2Var2.c()) {
                            String valueOf = String.valueOf(mv2Var2);
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                            qgdVar.f(mv2Var2);
                            return;
                        }
                        qgdVar.E = true;
                        IBinder iBinder = uidVar.b;
                        if (iBinder == null) {
                            ledVar = 0;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof dp5) {
                                ledVar = (dp5) queryLocalInterface;
                            } else {
                                ledVar = new led(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        z6f.h(ledVar);
                        qgdVar.F = ledVar;
                        qgdVar.G = uidVar.d;
                        qgdVar.H = uidVar.e;
                        qgdVar.b();
                        return;
                    } else if (qgdVar.x && !mv2Var.b()) {
                        qgdVar.e();
                        qgdVar.b();
                        return;
                    } else {
                        qgdVar.f(mv2Var);
                        return;
                    }
                }
                return;
        }
    }

    public mgd(ogd ogdVar, qgd qgdVar, qgd qgdVar2, jid jidVar) {
        super(qgdVar);
        this.c = qgdVar2;
        this.d = jidVar;
    }
}
