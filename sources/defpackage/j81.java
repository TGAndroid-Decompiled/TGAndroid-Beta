package defpackage;

import android.content.Context;
public final class j81 extends dz0 {
    public static final int l1 = 0;
    public final byte k1;

    public j81(int i, ule uleVar, Context context, boolean z) {
        super(i, uleVar, context, z);
        this.k1 = (byte) 2;
    }

    @Override
    public final boolean A() {
        switch (this.k1) {
            case 0:
                return false;
            default:
                return super.A();
        }
    }

    @Override
    public final void m0() {
        switch (this.k1) {
            case 2:
                super.m0();
                try {
                    int u0 = yle.u0(yle.b5, this.K0);
                    if (this.I0 != u0) {
                        E(u0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                super.m0();
                return;
        }
    }

    public j81(byte b, Context context, boolean z) {
        super(context, z);
        this.k1 = b;
    }
}
