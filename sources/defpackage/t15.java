package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
public final class t15 extends cn {
    public final u15 Q;

    public t15(u15 u15Var, View view, int i) {
        super(i, view);
        this.Q = u15Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.Q;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
