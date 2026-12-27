package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
public final class n85 extends nn {
    public final o85 Q;

    public n85(o85 o85Var, View view, int i) {
        super(i, view);
        this.Q = o85Var;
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
