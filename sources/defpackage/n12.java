package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
public final class n12 implements zm0 {
    public final zm0 a;
    public final boolean b;

    public n12(zm0 zm0Var, boolean z) {
        this.a = zm0Var;
        this.b = z;
    }

    @Override
    public final int C1() {
        return this.a.C1();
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
    public final int O() {
        return this.a.O();
    }

    @Override
    public final int j() {
        int i;
        int j = this.a.j();
        float f = ChatActivityEnterView.j9;
        if (f <= 0.0f) {
            return j;
        }
        if (this.b) {
            i = -394624370;
        } else {
            i = -253104912;
        }
        return lq2.f(Math.min(1.0f, f), j, i);
    }

    @Override
    public final float n1() {
        return this.a.n1();
    }

    @Override
    public final int o1() {
        return this.a.o1();
    }

    @Override
    public final int z0() {
        return this.a.z0();
    }
}
