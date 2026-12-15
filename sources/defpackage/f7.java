package defpackage;

import android.widget.FrameLayout;
public final class f7 extends cm2 {
    public final byte h;
    public final Object i;

    public f7(d54 d54Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = d54Var;
        this.f = bm.M(7.0f);
    }

    @Override
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((t7) obj).c.b.s0;
            case 1:
                return eyb.u0(eyb.vf, (ayb) obj);
            case 2:
                return eyb.u0(eyb.vf, ((d54) obj).H.a2);
            case 3:
                return ((j15) obj).q;
            case 4:
                return eyb.u0(eyb.K5, ((a5a) obj).e);
            default:
                return eyb.u0(eyb.vf, ((d9a) obj).G.a1);
        }
    }

    public f7(j15 j15Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = j15Var;
    }

    public f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    public f7(ayb aybVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = aybVar;
        this.f = bm.M(7.0f);
    }

    public f7(d9a d9aVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = d9aVar;
        this.f = bm.M(7.0f);
    }
}
