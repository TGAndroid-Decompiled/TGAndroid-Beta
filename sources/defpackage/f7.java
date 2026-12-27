package defpackage;

import android.widget.FrameLayout;
public final class f7 extends ao2 {
    public final byte h;
    public final Object i;

    public f7(x84 x84Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = x84Var;
        this.f = an.M(7.0f);
    }

    @Override
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((t7) obj).c.b.v0;
            case 1:
                return ord.u0(ord.vf, (krd) obj);
            case 2:
                return ord.u0(ord.vf, ((x84) obj).K.d2);
            case 3:
                return ((n65) obj).q;
            case 4:
                return ord.u0(ord.K5, ((aea) obj).e);
            default:
                return ord.u0(ord.vf, ((hia) obj).J.d1);
        }
    }

    public f7(n65 n65Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = n65Var;
    }

    public f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    public f7(krd krdVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = krdVar;
        this.f = an.M(7.0f);
    }

    public f7(hia hiaVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = hiaVar;
        this.f = an.M(7.0f);
    }
}
