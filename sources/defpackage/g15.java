package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
public final class g15 extends cm {
    public final h15 N;

    public g15(h15 h15Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = h15Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.N;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
