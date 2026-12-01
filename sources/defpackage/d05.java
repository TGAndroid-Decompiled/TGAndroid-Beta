package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
public final class d05 extends tl {
    public final e05 N;

    public d05(e05 e05Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = e05Var;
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
