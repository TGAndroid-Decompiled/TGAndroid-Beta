package defpackage;

import android.view.View;
public final class j6a implements c08, re {
    public final byte a;
    public final n6a b;

    public j6a(n6a n6aVar, byte b) {
        this.a = b;
        this.b = n6aVar;
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        dx5 J0 = nm.J0(g0gVar, false);
        n6a n6aVar = this.b;
        n6aVar.e = J0;
        n6aVar.c.setPadding(J0.a, J0.b, J0.c, J0.d);
        n6aVar.b.requestLayout();
        return g0g.b;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        n6a n6aVar = this.b;
        switch (b) {
            case 1:
                ze zeVar2 = n6aVar.h0;
                if (zeVar2 != null) {
                    zeVar2.dismiss();
                    return;
                }
                return;
            default:
                ze zeVar3 = n6aVar.h0;
                if (zeVar3 != null) {
                    zeVar3.dismiss();
                    n6aVar.h0 = null;
                }
                n6aVar.dismiss();
                return;
        }
    }
}
