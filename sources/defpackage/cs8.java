package defpackage;

import android.view.View;
import java.io.Serializable;
public final class cs8 implements vd, xmc {
    public final byte a;
    public final ds8 b;

    public cs8(ds8 ds8Var, byte b) {
        this.a = b;
        this.b = ds8Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((iic) obj).d == 1) {
            cvb cvbVar = (cvb) view;
            boolean z = !cvbVar.e.h;
            ds8 ds8Var = this.b;
            ds8Var.n = z;
            cvbVar.setChecked(z);
            ds8Var.d.h3.O(true);
            ds8Var.a0(true);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        ds8 ds8Var = this.b;
        switch (b) {
            case 0:
                ds8Var.e0();
                return;
            default:
                ds8Var.finishFragment();
                return;
        }
    }
}
