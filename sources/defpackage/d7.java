package defpackage;

import android.widget.FrameLayout;
public final class d7 extends il2 {
    public final byte h;
    public final Object i;

    public d7(g44 g44Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = g44Var;
        this.f = pl.M(7.0f);
    }

    @Override
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((r7) obj).c.b.s0;
            case 1:
                return wtb.v0(wtb.Bf, (stb) obj);
            case 2:
                return wtb.v0(wtb.Bf, ((g44) obj).H.a2);
            case 3:
                return wtb.v0(wtb.Q5, ((n1a) obj).e);
            default:
                return wtb.v0(wtb.Bf, ((p5a) obj).G.a1);
        }
    }

    public d7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    public d7(stb stbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = stbVar;
        this.f = pl.M(7.0f);
    }

    public d7(p5a p5aVar) {
        super(1.25f);
        this.h = (byte) 4;
        this.i = p5aVar;
        this.f = pl.M(7.0f);
    }
}
