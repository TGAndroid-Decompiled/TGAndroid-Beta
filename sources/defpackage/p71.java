package defpackage;

import android.content.Context;
public final class p71 extends ly0 {
    public static final int i1 = 0;
    public final byte h1;

    public p71(int i, hvb hvbVar, Context context, boolean z) {
        super(i, hvbVar, context, z);
        this.h1 = (byte) 2;
    }

    @Override
    public final boolean B() {
        switch (this.h1) {
            case 0:
                return false;
            default:
                return super.B();
        }
    }

    @Override
    public final void l0() {
        switch (this.h1) {
            case 2:
                super.l0();
                try {
                    int v0 = lvb.v0(lvb.h5, this.H0);
                    if (this.F0 != v0) {
                        G(v0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            default:
                super.l0();
                return;
        }
    }

    public p71(byte b, Context context, boolean z) {
        super(context, z);
        this.h1 = b;
    }
}
