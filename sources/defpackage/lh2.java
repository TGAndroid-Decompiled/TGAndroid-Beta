package defpackage;

import android.view.View;
import java.io.Serializable;
public final class lh2 implements ed, nhc {
    public final byte a;
    public final oh2 b;

    public lh2(oh2 oh2Var, byte b) {
        this.a = b;
        this.b = oh2Var;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.b.d0((cdc) obj, (View) obj2);
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        oh2 oh2Var = this.b;
        switch (b) {
            case 0:
                oh2Var.e0();
                return;
            case 1:
                oh2Var.finishFragment();
                return;
            default:
                oh2Var.e0();
                return;
        }
    }
}
