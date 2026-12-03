package defpackage;

import android.content.Context;
public final class boa extends md2 {
    public final byte Pd = 1;

    public boa(Context context, int i) {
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

    public boa(Context context, int i, boolean z, p17 p17Var, stb stbVar) {
        super(context, i, z, p17Var, stbVar);
    }
}
