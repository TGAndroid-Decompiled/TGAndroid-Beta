package defpackage;

import android.widget.FrameLayout;
public final class f7 extends io2 {
    public final byte h;
    public final Object i;

    public f7(d94 d94Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = d94Var;
        this.f = cn.M(7.0f);
    }

    @Override
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((t7) obj).c.b.v0;
            case 1:
                return l8c.u0(l8c.vf, (h8c) obj);
            case 2:
                return l8c.u0(l8c.vf, ((d94) obj).K.d2);
            case 3:
                return ((t65) obj).q;
            case 4:
                return l8c.u0(l8c.K5, ((iea) obj).e);
            default:
                return l8c.u0(l8c.vf, ((pia) obj).J.d1);
        }
    }

    public f7(t65 t65Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = t65Var;
    }

    public f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    public f7(h8c h8cVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = h8cVar;
        this.f = cn.M(7.0f);
    }

    public f7(pia piaVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = piaVar;
        this.f = cn.M(7.0f);
    }
}
