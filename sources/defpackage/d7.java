package defpackage;

import android.widget.FrameLayout;
public final class d7 extends uk2 {
    public final byte h;
    public final Object i;

    public d7(l34 l34Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = l34Var;
        this.f = gl.M(7.0f);
    }

    @Override
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((r7) obj).c.b.s0;
            case 1:
                return ctb.v0(ctb.Bf, (ysb) obj);
            case 2:
                return ctb.v0(ctb.Bf, ((l34) obj).H.a2);
            case 3:
                return ctb.v0(ctb.Q5, ((v0a) obj).e);
            default:
                return ctb.v0(ctb.Bf, ((y4a) obj).G.a1);
        }
    }

    public d7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    public d7(ysb ysbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = ysbVar;
        this.f = gl.M(7.0f);
    }

    public d7(y4a y4aVar) {
        super(1.25f);
        this.h = (byte) 4;
        this.i = y4aVar;
        this.f = gl.M(7.0f);
    }
}
