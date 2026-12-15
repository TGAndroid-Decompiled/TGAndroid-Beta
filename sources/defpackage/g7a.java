package defpackage;

import android.view.View;
public final class g7a implements yz7, vd {
    public final byte a;
    public final j7a b;

    public g7a(j7a j7aVar, byte b) {
        this.a = b;
        this.b = j7aVar;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        j7a j7aVar = this.b;
        switch (b) {
            case 1:
                de deVar2 = j7aVar.d0;
                if (deVar2 != null) {
                    deVar2.dismiss();
                    return;
                }
                return;
            default:
                de deVar3 = j7aVar.d0;
                if (deVar3 != null) {
                    deVar3.dismiss();
                    j7aVar.d0 = null;
                }
                j7aVar.dismiss();
                return;
        }
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        xw5 I0 = bm.I0(rddVar, false);
        j7a j7aVar = this.b;
        j7aVar.e = I0;
        j7aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        j7aVar.b.requestLayout();
        return rdd.b;
    }
}
