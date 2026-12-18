package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
public final class k75 extends pm {
    public final l75 Q;

    public k75(l75 l75Var, View view, int i) {
        super(i, view);
        this.Q = l75Var;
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
