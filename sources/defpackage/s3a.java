package defpackage;

import android.view.View;
public final class s3a implements lw7, md {
    public final byte a;
    public final v3a b;

    public s3a(v3a v3aVar, byte b) {
        this.a = b;
        this.b = v3aVar;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        v3a v3aVar = this.b;
        switch (b) {
            case 1:
                pd pdVar2 = v3aVar.d0;
                if (pdVar2 != null) {
                    pdVar2.dismiss();
                    return;
                }
                return;
            default:
                pd pdVar3 = v3aVar.d0;
                if (pdVar3 != null) {
                    pdVar3.dismiss();
                    v3aVar.d0 = null;
                }
                v3aVar.dismiss();
                return;
        }
    }

    @Override
    public final e9d p0(View view, e9d e9dVar) {
        fu5 I0 = ol.I0(e9dVar, false);
        v3a v3aVar = this.b;
        v3aVar.e = I0;
        v3aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        v3aVar.b.requestLayout();
        return e9d.b;
    }
}
