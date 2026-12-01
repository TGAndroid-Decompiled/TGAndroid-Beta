package defpackage;

import android.content.Context;
public final class c71 extends yx0 {
    public static final int i1 = 0;
    public final byte h1;

    public c71(int i, atb atbVar, Context context, boolean z) {
        super(i, atbVar, context, z);
        this.h1 = (byte) 2;
    }

    @Override
    public final boolean C() {
        switch (this.h1) {
            case 0:
                return false;
            default:
                return super.C();
        }
    }

    @Override
    public final void l0() {
        switch (this.h1) {
            case 2:
                super.l0();
                try {
                    int v0 = etb.v0(etb.h5, this.H0);
                    if (this.F0 != v0) {
                        H(v0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            default:
                super.l0();
                return;
        }
    }

    public c71(byte b, Context context, boolean z) {
        super(context, z);
        this.h1 = b;
    }
}
