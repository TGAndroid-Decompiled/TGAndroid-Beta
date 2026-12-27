package defpackage;

import android.content.Context;
public final class n91 extends d01 {
    public static final int l1 = 0;
    public final byte k1;

    public n91(int i, krd krdVar, Context context, boolean z) {
        super(i, krdVar, context, z);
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
                    int u0 = ord.u0(ord.b5, this.K0);
                    if (this.I0 != u0) {
                        E(u0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            default:
                super.m0();
                return;
        }
    }

    public n91(byte b, Context context, boolean z) {
        super(context, z);
        this.k1 = b;
    }
}
