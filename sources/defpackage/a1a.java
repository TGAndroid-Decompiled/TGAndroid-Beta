package defpackage;

import android.view.View;
public final class a1a implements st7, fe {
    public final byte a;
    public final d1a b;

    public a1a(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        gs5 H0 = hm.H0(t5dVar, false);
        d1a d1aVar = this.b;
        d1aVar.e = H0;
        d1aVar.c.setPadding(H0.a, H0.b, H0.c, H0.d);
        d1aVar.b.requestLayout();
        return t5d.b;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 1:
                ie ieVar2 = d1aVar.d0;
                if (ieVar2 != null) {
                    ieVar2.dismiss();
                    return;
                }
                return;
            default:
                ie ieVar3 = d1aVar.d0;
                if (ieVar3 != null) {
                    ieVar3.dismiss();
                    d1aVar.d0 = null;
                }
                d1aVar.dismiss();
                return;
        }
    }
}
