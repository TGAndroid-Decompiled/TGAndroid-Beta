package defpackage;

import android.widget.FrameLayout;
public final class d7 extends uk2 {
    public final byte h;
    public final Object i;

    public d7(k34 k34Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = k34Var;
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
                return zsb.v0(zsb.Bf, (vsb) obj);
            case 2:
                return zsb.v0(zsb.Bf, ((k34) obj).H.a2);
            case 3:
                return zsb.v0(zsb.Q5, ((t0a) obj).e);
            default:
                return zsb.v0(zsb.Bf, ((v4a) obj).G.a1);
        }
    }

    public d7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    public d7(vsb vsbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = vsbVar;
        this.f = gl.M(7.0f);
    }

    public d7(v4a v4aVar) {
        super(1.25f);
        this.h = (byte) 4;
        this.i = v4aVar;
        this.f = gl.M(7.0f);
    }
}
