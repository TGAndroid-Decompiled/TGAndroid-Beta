package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
public final class q85 extends pn {
    public final r85 Q;

    public q85(r85 r85Var, View view, int i) {
        super(i, view);
        this.Q = r85Var;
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
