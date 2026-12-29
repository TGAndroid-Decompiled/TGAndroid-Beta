package defpackage;

import android.widget.FrameLayout;
public final class d7 extends ml2 {
    public final byte h;
    public final Object i;

    public d7(i34 i34Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = i34Var;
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
                return yle.u0(yle.vf, (ule) obj);
            case 2:
                return yle.u0(yle.vf, ((i34) obj).K.d2);
            case 3:
                return ((n25) obj).q;
            case 4:
                return yle.u0(yle.K5, ((b6a) obj).e);
            default:
                return yle.u0(yle.vf, ((iaa) obj).J.d1);
        }
    }

    public d7(n25 n25Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = n25Var;
    }

    public d7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    public d7(ule uleVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = uleVar;
        this.f = nm.M(7.0f);
    }

    public d7(iaa iaaVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = iaaVar;
        this.f = nm.M(7.0f);
    }
}
