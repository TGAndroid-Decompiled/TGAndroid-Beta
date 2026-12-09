package defpackage;

import android.content.Context;
public final class sqa extends vd2 {
    public final byte Nd = 1;

    public sqa(Context context, int i) {
        super(context, i);
    }

    @Override
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.Nd) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = bm.M(24.0f);
                } else {
                    i = bm.q.x;
                    M = bm.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override
    public final boolean isPressed() {
        byte b = this.Nd;
        return false;
    }

    public sqa(Context context, int i, boolean z, j37 j37Var, iwb iwbVar) {
        super(context, i, z, j37Var, iwbVar);
    }
}
