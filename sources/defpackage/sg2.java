package defpackage;

import android.view.View;
import java.io.Serializable;
public final class sg2 implements fd, lgc {
    public final byte a;
    public final wg2 b;

    public sg2(wg2 wg2Var, byte b) {
        this.a = b;
        this.b = wg2Var;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.b.d0((acc) obj, (View) obj2);
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        wg2 wg2Var = this.b;
        switch (b) {
            case 0:
                wg2Var.e0();
                return;
            case 1:
                wg2Var.finishFragment();
                return;
            default:
                wg2Var.e0();
                return;
        }
    }
}
