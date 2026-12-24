package defpackage;

import android.content.Context;
public final class t91 extends i01 {
    public static final int l1 = 0;
    public final byte k1;

    public t91(int i, h8c h8cVar, Context context, boolean z) {
        super(i, h8cVar, context, z);
        this.k1 = (byte) 2;
    }

    @Override
    public final boolean B() {
        switch (this.k1) {
            case 0:
                return false;
            default:
                return super.B();
        }
    }

    @Override
    public final void l0() {
        switch (this.k1) {
            case 2:
                super.l0();
                try {
                    int u0 = l8c.u0(l8c.b5, this.K0);
                    if (this.I0 != u0) {
                        F(u0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                super.l0();
                return;
        }
    }

    public t91(byte b, Context context, boolean z) {
        super(context, z);
        this.k1 = b;
    }
}
