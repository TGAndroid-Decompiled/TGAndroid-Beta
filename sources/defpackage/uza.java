package defpackage;

import android.content.Context;
public final class uza extends bf2 {
    public final byte qe = 1;

    public uza(Context context, int i) {
        super(context, i);
    }

    @Override
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.qe) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = cm.M(24.0f);
                } else {
                    i = cm.q.x;
                    M = cm.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override
    public final boolean isPressed() {
        byte b = this.qe;
        return false;
    }

    public uza(Context context, int i, boolean z, p97 p97Var, f6c f6cVar) {
        super(context, i, z, p97Var, f6cVar);
    }
}
