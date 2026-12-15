package defpackage;

import android.view.View;
public final class a7a implements sz7, vd {
    public final byte a;
    public final d7a b;

    public a7a(d7a d7aVar, byte b) {
        this.a = b;
        this.b = d7aVar;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        d7a d7aVar = this.b;
        switch (b) {
            case 1:
                de deVar2 = d7aVar.d0;
                if (deVar2 != null) {
                    deVar2.dismiss();
                    return;
                }
                return;
            default:
                de deVar3 = d7aVar.d0;
                if (deVar3 != null) {
                    deVar3.dismiss();
                    d7aVar.d0 = null;
                }
                d7aVar.dismiss();
                return;
        }
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        sw5 I0 = bm.I0(eddVar, false);
        d7a d7aVar = this.b;
        d7aVar.e = I0;
        d7aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        d7aVar.b.requestLayout();
        return edd.b;
    }
}
