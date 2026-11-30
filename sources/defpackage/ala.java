package defpackage;

import android.content.Context;
public final class ala extends ec2 {
    public final byte Md = 1;

    public ala(Context context, int i) {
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

    public ala(Context context, int i, boolean z, vy6 vy6Var, kqb kqbVar) {
        super(context, i, z, vy6Var, kqbVar);
    }
}
