package defpackage;

import android.content.Context;
public final class o71 extends ky0 {
    public static final int i1 = 0;
    public final byte h1;

    public o71(int i, stb stbVar, Context context, boolean z) {
        super(i, stbVar, context, z);
        this.h1 = (byte) 2;
    }

    @Override
    public final boolean A() {
        switch (this.h1) {
            case 0:
                return false;
            default:
                return super.A();
        }
    }

    @Override
    public final void l0() {
        switch (this.h1) {
            case 2:
                super.l0();
                try {
                    int v0 = xtb.v0(xtb.h5, this.H0);
                    if (this.F0 != v0) {
                        H(v0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            default:
                super.l0();
                return;
        }
    }

    public o71(byte b, Context context, boolean z) {
        super(context, z);
        this.h1 = b;
    }
}
