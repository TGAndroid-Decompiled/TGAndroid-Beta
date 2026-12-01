package defpackage;

import android.view.View;
public final class c3a implements vv7, ed {
    public final byte a;
    public final f3a b;

    public c3a(f3a f3aVar, byte b) {
        this.a = b;
        this.b = f3aVar;
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        kt5 I0 = gl.I0(f8dVar, false);
        f3a f3aVar = this.b;
        f3aVar.e = I0;
        f3aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        f3aVar.b.requestLayout();
        return f8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        f3a f3aVar = this.b;
        switch (b) {
            case 1:
                hd hdVar2 = f3aVar.d0;
                if (hdVar2 != null) {
                    hdVar2.dismiss();
                    return;
                }
                return;
            default:
                hd hdVar3 = f3aVar.d0;
                if (hdVar3 != null) {
                    hdVar3.dismiss();
                    f3aVar.d0 = null;
                }
                f3aVar.dismiss();
                return;
        }
    }
}
