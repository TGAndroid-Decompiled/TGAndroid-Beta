package defpackage;

import android.widget.FrameLayout;
public final class f7 extends fn2 {
    public final byte h;
    public final Object i;

    public f7(w74 w74Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = w74Var;
        this.f = cm.M(7.0f);
    }

    @Override
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((t7) obj).c.b.v0;
            case 1:
                return j6c.u0(j6c.vf, (f6c) obj);
            case 2:
                return j6c.u0(j6c.vf, ((w74) obj).K.d2);
            case 3:
                return ((m55) obj).q;
            case 4:
                return j6c.u0(j6c.K5, ((tca) obj).e);
            default:
                return j6c.u0(j6c.vf, ((zga) obj).J.d1);
        }
    }

    public f7(m55 m55Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = m55Var;
    }

    public f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    public f7(f6c f6cVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = f6cVar;
        this.f = cm.M(7.0f);
    }

    public f7(zga zgaVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = zgaVar;
        this.f = cm.M(7.0f);
    }
}
