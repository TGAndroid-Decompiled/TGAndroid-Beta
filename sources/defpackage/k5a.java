package defpackage;

import android.view.View;
public final class k5a implements by7, td {
    public final byte a;
    public final n5a b;

    public k5a(n5a n5aVar, byte b) {
        this.a = b;
        this.b = n5aVar;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        n5a n5aVar = this.b;
        switch (b) {
            case 1:
                wd wdVar2 = n5aVar.d0;
                if (wdVar2 != null) {
                    wdVar2.dismiss();
                    return;
                }
                return;
            default:
                wd wdVar3 = n5aVar.d0;
                if (wdVar3 != null) {
                    wdVar3.dismiss();
                    n5aVar.d0 = null;
                }
                n5aVar.dismiss();
                return;
        }
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        uu5 I0 = ul.I0(zadVar, false);
        n5a n5aVar = this.b;
        n5aVar.e = I0;
        n5aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        n5aVar.b.requestLayout();
        return zad.b;
    }
}
