package defpackage;

import android.view.View;
public final class e6a implements gz7, vd {
    public final byte a;
    public final h6a b;

    public e6a(h6a h6aVar, byte b) {
        this.a = b;
        this.b = h6aVar;
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        yv5 I0 = bm.I0(sbdVar, false);
        h6a h6aVar = this.b;
        h6aVar.e = I0;
        h6aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        h6aVar.b.requestLayout();
        return sbd.b;
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        h6a h6aVar = this.b;
        switch (b) {
            case 1:
                de deVar2 = h6aVar.d0;
                if (deVar2 != null) {
                    deVar2.dismiss();
                    return;
                }
                return;
            default:
                de deVar3 = h6aVar.d0;
                if (deVar3 != null) {
                    deVar3.dismiss();
                    h6aVar.d0 = null;
                }
                h6aVar.dismiss();
                return;
        }
    }
}
