package defpackage;

import android.content.Context;
public final class q71 extends my0 {
    public static final int m1 = 0;
    public final byte l1;

    public q71(int i, wqb wqbVar, Context context, boolean z) {
        super(i, wqbVar, context, z);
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
    public final void q0() {
        switch (this.l1) {
            case 2:
                super.q0();
                try {
                    int v0 = brb.v0(brb.h5, this.J0);
                    if (this.H0 != v0) {
                        K(v0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            default:
                super.q0();
                return;
        }
    }

    public q71(byte b, Context context, boolean z) {
        super(context, z);
        this.l1 = b;
    }
}
