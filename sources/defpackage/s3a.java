package defpackage;

import android.view.View;
public final class s3a implements lw7, nd {
    public final byte a;
    public final v3a b;

    public s3a(v3a v3aVar, byte b) {
        this.a = b;
        this.b = v3aVar;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        v3a v3aVar = this.b;
        switch (b) {
            case 1:
                qd qdVar2 = v3aVar.d0;
                if (qdVar2 != null) {
                    qdVar2.dismiss();
                    return;
                }
                return;
            default:
                qd qdVar3 = v3aVar.d0;
                if (qdVar3 != null) {
                    qdVar3.dismiss();
                    v3aVar.d0 = null;
                }
                v3aVar.dismiss();
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        gu5 I0 = pl.I0(d9dVar, false);
        v3a v3aVar = this.b;
        v3aVar.e = I0;
        v3aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        v3aVar.b.requestLayout();
        return d9d.b;
    }
}
