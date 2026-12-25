package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class i22 implements zn0 {
    public final zn0 a;
    public final boolean b;

    public i22(zn0 zn0Var, boolean z) {
        this.a = zn0Var;
        this.b = z;
    }

    @Override
    public final int A1() {
        return this.a.A1();
    }

    @Override
    public final int E0() {
        return this.a.E0();
    }

    @Override
    public final float I0() {
        return -1.0f;
    }

    @Override
    public final float J0() {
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
        return mr2.f(Math.min(1.0f, f), i2, i);
    }

    @Override
    public final int j0() {
        return this.a.j0();
    }

    @Override
    public final float k1() {
        return this.a.k1();
    }

    @Override
    public final int l1() {
        return this.a.l1();
    }

    @Override
    public final int x0() {
        return this.a.x0();
    }
}
