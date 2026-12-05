package defpackage;

import android.content.Context;
public final class jpa extends ld2 {
    public final byte Pd = 1;

    public jpa(Context context, int i) {
        super(context, i);
    }

    @Override
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.Pd) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = pl.M(24.0f);
                } else {
                    i = pl.q.x;
                    M = pl.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override
    public final boolean isPressed() {
        byte b = this.Pd;
        return false;
    }

    public jpa(Context context, int i, boolean z, z17 z17Var, hvb hvbVar) {
        super(context, i, z, z17Var, hvbVar);
    }
}
