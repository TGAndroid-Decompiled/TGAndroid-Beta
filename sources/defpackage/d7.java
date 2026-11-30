package defpackage;

import android.widget.FrameLayout;
public final class d7 extends bk2 {
    public final byte h;
    public final Object i;

    public d7(o24 o24Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = o24Var;
        this.f = hl.M(7.0f);
    }

    @Override
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((r7) obj).c.b.s0;
            case 1:
                return xrb.v0(xrb.Bf, (trb) obj);
            case 2:
                return xrb.v0(xrb.Bf, ((o24) obj).H.a2);
            case 3:
                return xrb.v0(xrb.Q5, ((tz9) obj).e);
            default:
                return xrb.v0(xrb.Bf, ((w3a) obj).G.a1);
        }
    }

    public d7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    public d7(trb trbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = trbVar;
        this.f = hl.M(7.0f);
    }

    public d7(w3a w3aVar) {
        super(1.25f);
        this.h = (byte) 4;
        this.i = w3aVar;
        this.f = hl.M(7.0f);
    }
}
