package defpackage;

import android.view.View;
import java.io.Serializable;
public final class di2 implements td, kkc {
    public final byte a;
    public final gi2 b;

    public di2(gi2 gi2Var, byte b) {
        this.a = b;
        this.b = gi2Var;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.b.e0((yfc) obj, (View) obj2);
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        gi2 gi2Var = this.b;
        switch (b) {
            case 0:
                gi2Var.f0();
                return;
            case 1:
                gi2Var.finishFragment();
                return;
            default:
                gi2Var.f0();
                return;
        }
    }
}
