package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
public final class gz4 extends ul {
    public final hz4 N;

    public gz4(hz4 hz4Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = hz4Var;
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
