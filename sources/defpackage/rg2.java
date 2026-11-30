package defpackage;

import android.view.View;
import java.io.Serializable;
public final class rg2 implements ed, efc {
    public final byte a;
    public final vg2 b;

    public rg2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.b.c0((tac) obj, (View) obj2);
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                vg2Var.d0();
                return;
            case 1:
                vg2Var.finishFragment();
                return;
            default:
                vg2Var.d0();
                return;
        }
    }
}
