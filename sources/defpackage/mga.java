package defpackage;

import android.view.View;
public final class mga implements x78, we {
    public final byte a;
    public final pga b;

    public mga(pga pgaVar, byte b) {
        this.a = b;
        this.b = pgaVar;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        b36 J0 = cn.J0(rqdVar, false);
        pga pgaVar = this.b;
        pgaVar.e = J0;
        pgaVar.c.setPadding(J0.a, J0.b, J0.c, J0.d);
        pgaVar.b.requestLayout();
        return rqd.b;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        pga pgaVar = this.b;
        switch (b) {
            case 1:
                ef efVar2 = pgaVar.h0;
                if (efVar2 != null) {
                    efVar2.dismiss();
                    return;
                }
                return;
            default:
                ef efVar3 = pgaVar.h0;
                if (efVar3 != null) {
                    efVar3.dismiss();
                    pgaVar.h0 = null;
                }
                pgaVar.dismiss();
                return;
        }
    }
}
