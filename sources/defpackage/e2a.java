package defpackage;

import android.view.View;
public final class e2a implements lx7, te {
    public final byte a;
    public final i2a b;

    public e2a(i2a i2aVar, byte b) {
        this.a = b;
        this.b = i2aVar;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        ut5 J0 = pm.J0(qbgVar, false);
        i2a i2aVar = this.b;
        i2aVar.e = J0;
        i2aVar.c.setPadding(J0.a, J0.b, J0.c, J0.d);
        i2aVar.b.requestLayout();
        return qbg.b;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        i2a i2aVar = this.b;
        switch (b) {
            case 1:
                bf bfVar2 = i2aVar.h0;
                if (bfVar2 != null) {
                    bfVar2.dismiss();
                    return;
                }
                return;
            default:
                bf bfVar3 = i2aVar.h0;
                if (bfVar3 != null) {
                    bfVar3.dismiss();
                    i2aVar.h0 = null;
                }
                i2aVar.dismiss();
                return;
        }
    }
}
