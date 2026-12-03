package defpackage;

import android.content.Context;
public final class aoa extends ld2 {
    public final byte Pd = 1;

    public aoa(Context context, int i) {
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
                    M = ol.M(24.0f);
                } else {
                    i = ol.q.x;
                    M = ol.M(24.0f);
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

    public aoa(Context context, int i, boolean z, n17 n17Var, rtb rtbVar) {
        super(context, i, z, n17Var, rtbVar);
    }
}
