package defpackage;

import android.view.View;
public final class r3a implements kw7, md {
    public final byte a;
    public final u3a b;

    public r3a(u3a u3aVar, byte b) {
        this.a = b;
        this.b = u3aVar;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        u3a u3aVar = this.b;
        switch (b) {
            case 1:
                pd pdVar2 = u3aVar.d0;
                if (pdVar2 != null) {
                    pdVar2.dismiss();
                    return;
                }
                return;
            default:
                pd pdVar3 = u3aVar.d0;
                if (pdVar3 != null) {
                    pdVar3.dismiss();
                    u3aVar.d0 = null;
                }
                u3aVar.dismiss();
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        eu5 I0 = ol.I0(d9dVar, false);
        u3a u3aVar = this.b;
        u3aVar.e = I0;
        u3aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        u3aVar.b.requestLayout();
        return d9d.b;
    }
}
