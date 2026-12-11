package defpackage;

import android.content.Context;
public final class mqa extends td2 {
    public final byte Yd = 1;

    public mqa(Context context, int i) {
        super(context, i);
    }

    @Override
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.Yd) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = am.M(24.0f);
                } else {
                    i = am.q.x;
                    M = am.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override
    public final boolean isPressed() {
        byte b = this.Yd;
        return false;
    }

    public mqa(Context context, int i, boolean z, x27 x27Var, ewb ewbVar) {
        super(context, i, z, x27Var, ewbVar);
    }
}
