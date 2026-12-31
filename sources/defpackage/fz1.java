package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class fz1 implements um0 {
    public final um0 a;
    public final boolean b;

    public fz1(um0 um0Var, boolean z) {
        this.a = um0Var;
        this.b = z;
    }

    @Override
    public final int C0() {
        return this.a.C0();
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    @Override
    public final float H0() {
        return -1.0f;
    }

    @Override
    public final int a0() {
        return this.a.a0();
    }

    @Override
    public final float c1() {
        return this.a.c1();
    }

    @Override
    public final int f1() {
        return this.a.f1();
    }

    @Override
    public final int j() {
        int i;
        int j = this.a.j();
        float f = ChatActivityEnterView.s9;
        if (f <= 0.0f) {
            return j;
        }
        if (this.b) {
            i = -394624370;
        } else {
            i = -253104912;
        }
        return en2.f(Math.min(1.0f, f), j, i);
    }

    @Override
    public final int o1() {
        return this.a.o1();
    }

    @Override
    public final int y0() {
        return this.a.y0();
    }
}
