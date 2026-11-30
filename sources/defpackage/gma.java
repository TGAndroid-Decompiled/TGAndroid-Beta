package defpackage;

import android.content.Context;
public final class gma extends fc2 {
    public final byte Md = 1;

    public gma(Context context, int i) {
        super(context, i);
    }

    @Override
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.Md) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = hl.M(24.0f);
                } else {
                    i = hl.q.x;
                    M = hl.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override
    public final boolean isPressed() {
        byte b = this.Md;
        return false;
    }

    public gma(Context context, int i, boolean z, wz6 wz6Var, trb trbVar) {
        super(context, i, z, wz6Var, trbVar);
    }
}
