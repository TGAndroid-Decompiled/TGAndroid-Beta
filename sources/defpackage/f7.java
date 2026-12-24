package defpackage;

import android.widget.FrameLayout;
public final class f7 extends cm2 {
    public final byte h;
    public final Object i;

    public f7(b54 b54Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = b54Var;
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
                return p0c.u0(p0c.vf, (k0c) obj);
            case 2:
                return p0c.u0(p0c.vf, ((b54) obj).H.a2);
            case 3:
                return ((s15) obj).q;
            case 4:
                return p0c.u0(p0c.K5, ((y6a) obj).e);
            default:
                return p0c.u0(p0c.vf, ((aba) obj).G.a1);
        }
    }

    public f7(s15 s15Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = s15Var;
    }

    public f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    public f7(k0c k0cVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = k0cVar;
        this.f = bm.M(7.0f);
    }

    public f7(aba abaVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = abaVar;
        this.f = bm.M(7.0f);
    }
}
