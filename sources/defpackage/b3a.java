package defpackage;

import android.view.View;
public final class b3a implements uv7, ed {
    public final byte a;
    public final e3a b;

    public b3a(e3a e3aVar, byte b) {
        this.a = b;
        this.b = e3aVar;
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        lt5 I0 = gl.I0(e8dVar, false);
        e3a e3aVar = this.b;
        e3aVar.e = I0;
        e3aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        e3aVar.b.requestLayout();
        return e8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        e3a e3aVar = this.b;
        switch (b) {
            case 1:
                hd hdVar2 = e3aVar.d0;
                if (hdVar2 != null) {
                    hdVar2.dismiss();
                    return;
                }
                return;
            default:
                hd hdVar3 = e3aVar.d0;
                if (hdVar3 != null) {
                    hdVar3.dismiss();
                    e3aVar.d0 = null;
                }
                e3aVar.dismiss();
                return;
        }
    }
}
