package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
public final class s85 extends pn {
    public final t85 Q;

    public s85(t85 t85Var, View view, int i) {
        super(i, view);
        this.Q = t85Var;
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
