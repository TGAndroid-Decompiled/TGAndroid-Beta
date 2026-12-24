package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ut8 implements vd, aqc {
    public final byte a;
    public final vt8 b;

    public ut8(vt8 vt8Var, byte b) {
        this.a = b;
        this.b = vt8Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((ykc) obj).d == 1) {
            kxb kxbVar = (kxb) view;
            boolean z = !kxbVar.e.h;
            vt8 vt8Var = this.b;
            vt8Var.n = z;
            kxbVar.setChecked(z);
            vt8Var.d.g3.O(true);
            vt8Var.Z(true);
        }
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        vt8 vt8Var = this.b;
        switch (b) {
            case 0:
                vt8Var.d0();
                return;
            default:
                vt8Var.finishFragment();
                return;
        }
    }
}
