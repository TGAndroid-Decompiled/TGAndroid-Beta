package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
public final class hz4 extends um {
    public final iz4 N;

    public hz4(iz4 iz4Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = iz4Var;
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
