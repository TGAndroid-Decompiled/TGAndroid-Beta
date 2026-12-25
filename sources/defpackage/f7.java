package defpackage;

import android.widget.FrameLayout;
public final class f7 extends go2 {
    public final byte h;
    public final Object i;

    public f7(b94 b94Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = b94Var;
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
                return d7c.u0(d7c.vf, (z6c) obj);
            case 2:
                return d7c.u0(d7c.vf, ((b94) obj).K.d2);
            case 3:
                return ((q65) obj).q;
            case 4:
                return d7c.u0(d7c.K5, ((ida) obj).e);
            default:
                return d7c.u0(d7c.vf, ((oha) obj).J.d1);
        }
    }

    public f7(q65 q65Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = q65Var;
    }

    public f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    public f7(z6c z6cVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = z6cVar;
        this.f = cn.M(7.0f);
    }

    public f7(oha ohaVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = ohaVar;
        this.f = cn.M(7.0f);
    }
}
