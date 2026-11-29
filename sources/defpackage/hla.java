package defpackage;

import android.content.Context;
public final class hla extends bd2 {
    public final byte Md = 1;

    public hla(Context context, int i) {
        super(context, i);
    }

    @Override
    public final int getParentWidth() {
        int i;
        int L;
        switch (this.Md) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    L = hm.L(24.0f);
                } else {
                    i = hm.q.x;
                    L = hm.L(24.0f);
                }
                return i - L;
            default:
                return super.getParentWidth();
        }
    }

    @Override
    public final boolean isPressed() {
        byte b = this.Md;
        return false;
    }

    public hla(Context context, int i, boolean z, oz6 oz6Var, wqb wqbVar) {
        super(context, i, z, oz6Var, wqbVar);
    }
}
