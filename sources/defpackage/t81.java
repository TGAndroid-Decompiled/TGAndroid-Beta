package defpackage;

import android.content.Context;
public final class t81 extends jz0 {
    public static final int l1 = 0;
    public final byte k1;

    public t81(int i, f6c f6cVar, Context context, boolean z) {
        super(i, f6cVar, context, z);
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
    public final void k0() {
        switch (this.k1) {
            case 2:
                super.k0();
                try {
                    int u0 = j6c.u0(j6c.b5, this.K0);
                    if (this.I0 != u0) {
                        E(u0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                super.k0();
                return;
        }
    }

    public t81(byte b, Context context, boolean z) {
        super(context, z);
        this.k1 = b;
    }
}
