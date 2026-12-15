package defpackage;

import android.view.View;
public final class e7a implements wz7, vd {
    public final byte a;
    public final h7a b;

    public e7a(h7a h7aVar, byte b) {
        this.a = b;
        this.b = h7aVar;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        h7a h7aVar = this.b;
        switch (b) {
            case 1:
                de deVar2 = h7aVar.d0;
                if (deVar2 != null) {
                    deVar2.dismiss();
                    return;
                }
                return;
            default:
                de deVar3 = h7aVar.d0;
                if (deVar3 != null) {
                    deVar3.dismiss();
                    h7aVar.d0 = null;
                }
                h7aVar.dismiss();
                return;
        }
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        vw5 I0 = bm.I0(pddVar, false);
        h7a h7aVar = this.b;
        h7aVar.e = I0;
        h7aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        h7aVar.b.requestLayout();
        return pdd.b;
    }
}
