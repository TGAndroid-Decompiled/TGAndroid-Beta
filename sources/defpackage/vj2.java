package defpackage;

import android.view.View;
import java.io.Serializable;
public final class vj2 implements wd, wvc {
    public final byte a;
    public final zj2 b;

    public vj2(zj2 zj2Var, byte b) {
        this.a = b;
        this.b = zj2Var;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.b.l0((zqc) obj, (View) obj2);
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        zj2 zj2Var = this.b;
        switch (b) {
            case 0:
                zj2Var.m0();
                return;
            case 1:
                zj2Var.finishFragment();
                return;
            default:
                zj2Var.m0();
                return;
        }
    }
}
