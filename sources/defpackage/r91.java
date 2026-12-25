package defpackage;

import android.content.Context;
public final class r91 extends h01 {
    public static final int l1 = 0;
    public final byte k1;

    public r91(int i, z6c z6cVar, Context context, boolean z) {
        super(i, z6cVar, context, z);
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
                    int u0 = d7c.u0(d7c.b5, this.K0);
                    if (this.I0 != u0) {
                        F(u0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            default:
                super.l0();
                return;
        }
    }

    public r91(byte b, Context context, boolean z) {
        super(context, z);
        this.k1 = b;
    }
}
