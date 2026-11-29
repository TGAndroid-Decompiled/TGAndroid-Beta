package defpackage;

import android.view.View;
import java.io.Serializable;
public final class sl8 implements fe, pfc {
    public final byte a;
    public final ul8 b;

    public sl8(ul8 ul8Var, byte b) {
        this.a = b;
        this.b = ul8Var;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((ebc) obj).d == 1) {
            xnb xnbVar = (xnb) view;
            boolean z = !xnbVar.e.h;
            ul8 ul8Var = this.b;
            ul8Var.n = z;
            xnbVar.setChecked(z);
            ul8Var.d.g3.O(true);
            ul8Var.Z(true);
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        ul8 ul8Var = this.b;
        switch (b) {
            case 0:
                ul8Var.d0();
                return;
            default:
                ul8Var.finishFragment();
                return;
        }
    }
}
