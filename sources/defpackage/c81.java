package defpackage;

import android.content.Context;
public final class c81 extends vy0 {
    public static final int i1 = 0;
    public final byte h1;

    public c81(int i, ayb aybVar, Context context, boolean z) {
        super(i, aybVar, context, z);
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
                    int u0 = eyb.u0(eyb.b5, this.H0);
                    if (this.F0 != u0) {
                        H(u0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            default:
                super.l0();
                return;
        }
    }

    public c81(byte b, Context context, boolean z) {
        super(context, z);
        this.h1 = b;
    }
}
