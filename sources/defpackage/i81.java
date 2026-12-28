package defpackage;

import android.content.Context;
public final class i81 extends dz0 {
    public static final int l1 = 0;
    public final byte k1;

    public i81(int i, wie wieVar, Context context, boolean z) {
        super(i, wieVar, context, z);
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
                    int u0 = aje.u0(aje.b5, this.K0);
                    if (this.I0 != u0) {
                        E(u0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            default:
                super.m0();
                return;
        }
    }

    public i81(byte b, Context context, boolean z) {
        super(context, z);
        this.k1 = b;
    }
}
