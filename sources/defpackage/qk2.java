package defpackage;

import android.view.View;
import java.io.Serializable;
public final class qk2 implements ve, ohe {
    public final byte a;
    public final uk2 b;

    public qk2(uk2 uk2Var, byte b) {
        this.a = b;
        this.b = uk2Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.b.m0((lce) obj, (View) obj2);
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        uk2 uk2Var = this.b;
        switch (b) {
            case 0:
                uk2Var.n0();
                return;
            case 1:
                uk2Var.finishFragment();
                return;
            default:
                uk2Var.n0();
                return;
        }
    }
}
