package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ei2 implements re, sbf {
    public final byte a;
    public final ii2 b;

    public ei2(ii2 ii2Var, byte b) {
        this.a = b;
        this.b = ii2Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.b.m0((v6f) obj, (View) obj2);
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        ii2 ii2Var = this.b;
        switch (b) {
            case 0:
                ii2Var.n0();
                return;
            case 1:
                ii2Var.finishFragment();
                return;
            default:
                ii2Var.n0();
                return;
        }
    }
}
