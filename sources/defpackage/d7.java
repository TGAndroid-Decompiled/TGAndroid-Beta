package defpackage;

import android.widget.FrameLayout;
public final class d7 extends hl2 {
    public final byte h;
    public final Object i;

    public d7(f44 f44Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = f44Var;
        this.f = ol.M(7.0f);
    }

    @Override
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((r7) obj).c.b.s0;
            case 1:
                return wtb.v0(wtb.Bf, (rtb) obj);
            case 2:
                return wtb.v0(wtb.Bf, ((f44) obj).H.a2);
            case 3:
                return wtb.v0(wtb.Q5, ((m1a) obj).e);
            default:
                return wtb.v0(wtb.Bf, ((o5a) obj).G.a1);
        }
    }

    public d7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    public d7(rtb rtbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = rtbVar;
        this.f = ol.M(7.0f);
    }

    public d7(o5a o5aVar) {
        super(1.25f);
        this.h = (byte) 4;
        this.i = o5aVar;
        this.f = ol.M(7.0f);
    }
}
