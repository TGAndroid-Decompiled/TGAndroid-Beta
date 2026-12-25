package defpackage;

import android.view.View;
public final class mfa implements a78, we {
    public final byte a;
    public final qfa b;

    public mfa(qfa qfaVar, byte b) {
        this.a = b;
        this.b = qfaVar;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        qfa qfaVar = this.b;
        switch (b) {
            case 1:
                ef efVar2 = qfaVar.h0;
                if (efVar2 != null) {
                    efVar2.dismiss();
                    return;
                }
                return;
            default:
                ef efVar3 = qfaVar.h0;
                if (efVar3 != null) {
                    efVar3.dismiss();
                    qfaVar.h0 = null;
                }
                qfaVar.dismiss();
                return;
        }
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        x26 J0 = cn.J0(ipdVar, false);
        qfa qfaVar = this.b;
        qfaVar.e = J0;
        qfaVar.c.setPadding(J0.a, J0.b, J0.c, J0.d);
        qfaVar.b.requestLayout();
        return ipd.b;
    }
}
