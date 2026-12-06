package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
public final class m15 extends hm {
    public final n15 N;

    public m15(n15 n15Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = n15Var;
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
