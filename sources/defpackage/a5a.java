package defpackage;

import android.view.View;
public final class a5a implements ux7, nd {
    public final byte a;
    public final d5a b;

    public a5a(d5a d5aVar, byte b) {
        this.a = b;
        this.b = d5aVar;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        nu5 I0 = pl.I0(tadVar, false);
        d5a d5aVar = this.b;
        d5aVar.e = I0;
        d5aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        d5aVar.b.requestLayout();
        return tad.b;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        d5a d5aVar = this.b;
        switch (b) {
            case 1:
                qd qdVar2 = d5aVar.d0;
                if (qdVar2 != null) {
                    qdVar2.dismiss();
                    return;
                }
                return;
            default:
                qd qdVar3 = d5aVar.d0;
                if (qdVar3 != null) {
                    qdVar3.dismiss();
                    d5aVar.d0 = null;
                }
                d5aVar.dismiss();
                return;
        }
    }
}
