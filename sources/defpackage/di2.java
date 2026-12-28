package defpackage;

import android.view.View;
import java.io.Serializable;
public final class di2 implements re, b8f {
    public final byte a;
    public final hi2 b;

    public di2(hi2 hi2Var, byte b) {
        this.a = b;
        this.b = hi2Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.b.m0((d3f) obj, (View) obj2);
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        hi2 hi2Var = this.b;
        switch (b) {
            case 0:
                hi2Var.n0();
                return;
            case 1:
                hi2Var.finishFragment();
                return;
            default:
                hi2Var.n0();
                return;
        }
    }
}
