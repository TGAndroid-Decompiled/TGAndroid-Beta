package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
public final class c05 extends tl {
    public final d05 N;

    public c05(d05 d05Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = d05Var;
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
