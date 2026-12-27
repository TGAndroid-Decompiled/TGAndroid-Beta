package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class d22 implements wn0 {
    public final wn0 a;
    public final boolean b;

    public d22(wn0 wn0Var, boolean z) {
        this.a = wn0Var;
        this.b = z;
    }

    @Override
    public final int E1() {
        return this.a.E1();
    }

    @Override
    public final int G0() {
        return this.a.G0();
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final float K0() {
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
        return gr2.f(Math.min(1.0f, f), l, i);
    }

    @Override
    public final int m0() {
        return this.a.m0();
    }

    @Override
    public final float o1() {
        return this.a.o1();
    }

    @Override
    public final int p1() {
        return this.a.p1();
    }

    @Override
    public final int z0() {
        return this.a.z0();
    }
}
