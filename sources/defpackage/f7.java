package defpackage;

import android.widget.FrameLayout;
public final class f7 extends cm2 {
    public final byte h;
    public final Object i;

    public f7(c54 c54Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = c54Var;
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
                return cyb.u0(cyb.vf, (yxb) obj);
            case 2:
                return cyb.u0(cyb.vf, ((c54) obj).H.a2);
            case 3:
                return ((i15) obj).q;
            case 4:
                return cyb.u0(cyb.K5, ((z4a) obj).e);
            default:
                return cyb.u0(cyb.vf, ((c9a) obj).G.a1);
        }
    }

    public f7(i15 i15Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = i15Var;
    }

    public f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    public f7(yxb yxbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = yxbVar;
        this.f = bm.M(7.0f);
    }

    public f7(c9a c9aVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = c9aVar;
        this.f = bm.M(7.0f);
    }
}
