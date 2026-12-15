package defpackage;

import android.view.View;
import java.io.Serializable;
public final class bs8 implements vd, vmc {
    public final byte a;
    public final cs8 b;

    public bs8(cs8 cs8Var, byte b) {
        this.a = b;
        this.b = cs8Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((gic) obj).d == 1) {
            avb avbVar = (avb) view;
            boolean z = !avbVar.e.h;
            cs8 cs8Var = this.b;
            cs8Var.n = z;
            avbVar.setChecked(z);
            cs8Var.d.h3.O(true);
            cs8Var.a0(true);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        cs8 cs8Var = this.b;
        switch (b) {
            case 0:
                cs8Var.e0();
                return;
            default:
                cs8Var.finishFragment();
                return;
        }
    }
}
