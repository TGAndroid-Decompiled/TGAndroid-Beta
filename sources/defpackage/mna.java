package defpackage;

import android.content.Context;
public final class mna extends yc2 {
    public final byte Md = 1;

    public mna(Context context, int i) {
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
                    M = gl.M(24.0f);
                } else {
                    i = gl.q.x;
                    M = gl.M(24.0f);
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

    public mna(Context context, int i, boolean z, v07 v07Var, ysb ysbVar) {
        super(context, i, z, v07Var, ysbVar);
    }
}
