package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class k22 implements ao0 {
    public final ao0 a;
    public final boolean b;

    public k22(ao0 ao0Var, boolean z) {
        this.a = ao0Var;
        this.b = z;
    }

    @Override
    public final int B1() {
        return this.a.B1();
    }

    @Override
    public final int F0() {
        return this.a.F0();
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
    public final int i() {
        int i;
        int i2 = this.a.i();
        float f = ChatActivityEnterView.s9;
        if (f <= 0.0f) {
            return i2;
        }
        if (this.b) {
            i = -394624370;
        } else {
            i = -253104912;
        }
        return or2.f(Math.min(1.0f, f), i2, i);
    }

    @Override
    public final int k0() {
        return this.a.k0();
    }

    @Override
    public final float l1() {
        return this.a.l1();
    }

    @Override
    public final int m1() {
        return this.a.m1();
    }

    @Override
    public final int y0() {
        return this.a.y0();
    }
}
