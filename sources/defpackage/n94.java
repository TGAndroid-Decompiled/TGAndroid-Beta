package defpackage;

import android.content.Context;
public final class n94 extends hhc {
    public final byte Q;

    public n94(ce9 ce9Var, Context context, int i, int i2, boolean z, fkc fkcVar, nvb nvbVar, byte b) {
        super(ce9Var, context, i, i2, z, fkcVar, nvbVar);
        this.Q = b;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(ef9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == svb.i5) {
                    return -15921907;
                }
                return svb.w0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
