package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
public final class ly4 extends tl {
    public final my4 N;

    public ly4(my4 my4Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = my4Var;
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
