package defpackage;

import android.widget.FrameLayout;
public final class f7 extends ql2 {
    public final byte h;
    public final Object i;

    public f7(o44 o44Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = o44Var;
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
                return nwb.w0(nwb.Bf, (iwb) obj);
            case 2:
                return nwb.w0(nwb.Bf, ((o44) obj).H.a2);
            case 3:
                return ((q05) obj).q;
            case 4:
                return nwb.w0(nwb.Q5, ((a4a) obj).e);
            default:
                return nwb.w0(nwb.Bf, ((c8a) obj).G.a1);
        }
    }

    public f7(q05 q05Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = q05Var;
    }

    public f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    public f7(iwb iwbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = iwbVar;
        this.f = bm.M(7.0f);
    }

    public f7(c8a c8aVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = c8aVar;
        this.f = bm.M(7.0f);
    }
}
