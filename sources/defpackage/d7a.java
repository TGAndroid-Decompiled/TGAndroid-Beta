package defpackage;

import android.view.View;
public final class d7a implements vz7, vd {
    public final byte a;
    public final g7a b;

    public d7a(g7a g7aVar, byte b) {
        this.a = b;
        this.b = g7aVar;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        g7a g7aVar = this.b;
        switch (b) {
            case 1:
                de deVar2 = g7aVar.d0;
                if (deVar2 != null) {
                    deVar2.dismiss();
                    return;
                }
                return;
            default:
                de deVar3 = g7aVar.d0;
                if (deVar3 != null) {
                    deVar3.dismiss();
                    g7aVar.d0 = null;
                }
                g7aVar.dismiss();
                return;
        }
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        uw5 I0 = bm.I0(nddVar, false);
        g7a g7aVar = this.b;
        g7aVar.e = I0;
        g7aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        g7aVar.b.requestLayout();
        return ndd.b;
    }
}
