package defpackage;

import android.widget.FrameLayout;
public final class f7 extends cm2 {
    public final byte h;
    public final Object i;

    public f7(a54 a54Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = a54Var;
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
                return vxb.u0(vxb.vf, (rxb) obj);
            case 2:
                return vxb.u0(vxb.vf, ((a54) obj).H.a2);
            case 3:
                return ((g15) obj).q;
            case 4:
                return vxb.u0(vxb.K5, ((w4a) obj).e);
            default:
                return vxb.u0(vxb.vf, ((z8a) obj).G.a1);
        }
    }

    public f7(g15 g15Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = g15Var;
    }

    public f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    public f7(rxb rxbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = rxbVar;
        this.f = bm.M(7.0f);
    }

    public f7(z8a z8aVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = z8aVar;
        this.f = bm.M(7.0f);
    }
}
