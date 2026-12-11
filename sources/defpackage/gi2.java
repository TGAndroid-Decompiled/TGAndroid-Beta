package defpackage;

import android.view.View;
import java.io.Serializable;
public final class gi2 implements ud, vkc {
    public final byte a;
    public final ki2 b;

    public gi2(ki2 ki2Var, byte b) {
        this.a = b;
        this.b = ki2Var;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.b.f0((ggc) obj, (View) obj2);
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        ki2 ki2Var = this.b;
        switch (b) {
            case 0:
                ki2Var.g0();
                return;
            case 1:
                ki2Var.finishFragment();
                return;
            default:
                ki2Var.g0();
                return;
        }
    }
}
