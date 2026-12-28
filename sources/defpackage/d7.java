package defpackage;

import android.widget.FrameLayout;
public final class d7 extends ll2 {
    public final byte h;
    public final Object i;

    public d7(h34 h34Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = h34Var;
        this.f = nm.M(7.0f);
    }

    @Override
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((r7) obj).c.b.v0;
            case 1:
                return aje.u0(aje.vf, (wie) obj);
            case 2:
                return aje.u0(aje.vf, ((h34) obj).K.d2);
            case 3:
                return ((m25) obj).q;
            case 4:
                return aje.u0(aje.K5, ((g4a) obj).e);
            default:
                return aje.u0(aje.vf, ((n8a) obj).J.d1);
        }
    }

    public d7(m25 m25Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = m25Var;
    }

    public d7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    public d7(wie wieVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = wieVar;
        this.f = nm.M(7.0f);
    }

    public d7(n8a n8aVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = n8aVar;
        this.f = nm.M(7.0f);
    }
}
