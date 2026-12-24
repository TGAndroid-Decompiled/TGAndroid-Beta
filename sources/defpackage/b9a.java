package defpackage;

import android.view.View;
public final class b9a implements l18, vd {
    public final byte a;
    public final e9a b;

    public b9a(e9a e9aVar, byte b) {
        this.a = b;
        this.b = e9aVar;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        hx5 J0 = bm.J0(bhdVar, false);
        e9a e9aVar = this.b;
        e9aVar.e = J0;
        e9aVar.c.setPadding(J0.a, J0.b, J0.c, J0.d);
        e9aVar.b.requestLayout();
        return bhd.b;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        e9a e9aVar = this.b;
        switch (b) {
            case 1:
                de deVar2 = e9aVar.d0;
                if (deVar2 != null) {
                    deVar2.dismiss();
                    return;
                }
                return;
            default:
                de deVar3 = e9aVar.d0;
                if (deVar3 != null) {
                    deVar3.dismiss();
                    e9aVar.d0 = null;
                }
                e9aVar.dismiss();
                return;
        }
    }
}
