package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class i02 implements an0 {
    public final an0 a;
    public final boolean b;

    public i02(an0 an0Var, boolean z) {
        this.a = an0Var;
        this.b = z;
    }

    @Override
    public final int D0() {
        return this.a.D0();
    }

    @Override
    public final int M1() {
        return this.a.M1();
    }

    @Override
    public final int O0() {
        return this.a.O0();
    }

    @Override
    public final float Q0() {
        return -1.0f;
    }

    @Override
    public final float R0() {
        return -1.0f;
    }

    @Override
    public final int l() {
        int i;
        int l = this.a.l();
        float f = ChatActivityEnterView.s9;
        if (f <= 0.0f) {
            return l;
        }
        if (this.b) {
            i = -394624370;
        } else {
            i = -253104912;
        }
        return ro2.f(Math.min(1.0f, f), l, i);
    }

    @Override
    public final int l0() {
        return this.a.l0();
    }

    @Override
    public final float u1() {
        return this.a.u1();
    }

    @Override
    public final int v1() {
        return this.a.v1();
    }
}
