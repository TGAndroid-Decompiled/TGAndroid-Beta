package defpackage;

import android.view.View;
import java.io.Serializable;
public final class un8 implements ed, nhc {
    public final byte a;
    public final vn8 b;

    public un8(vn8 vn8Var, byte b) {
        this.a = b;
        this.b = vn8Var;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((cdc) obj).d == 1) {
            wpb wpbVar = (wpb) view;
            boolean z = !wpbVar.e.h;
            vn8 vn8Var = this.b;
            vn8Var.n = z;
            wpbVar.setChecked(z);
            vn8Var.d.g3.O(true);
            vn8Var.Y(true);
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        vn8 vn8Var = this.b;
        switch (b) {
            case 0:
                vn8Var.c0();
                return;
            default:
                vn8Var.finishFragment();
                return;
        }
    }
}
