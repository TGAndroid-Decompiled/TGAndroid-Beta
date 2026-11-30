package defpackage;

import android.content.Context;
public final class r61 extends nx0 {
    public static final int m1 = 0;
    public final byte l1;

    public r61(int i, kqb kqbVar, Context context, boolean z) {
        super(i, kqbVar, context, z);
        this.l1 = (byte) 2;
    }

    @Override
    public final boolean E() {
        switch (this.l1) {
            case 0:
                return false;
            default:
                return super.E();
        }
    }

    @Override
    public final void p0() {
        switch (this.l1) {
            case 2:
                super.p0();
                try {
                    int v0 = pqb.v0(pqb.h5, this.J0);
                    if (this.H0 != v0) {
                        K(v0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            default:
                super.p0();
                return;
        }
    }

    public r61(byte b, Context context, boolean z) {
        super(context, z);
        this.l1 = b;
    }
}
