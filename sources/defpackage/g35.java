package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
public final class g35 extends om {
    public final h35 N;

    public g35(h35 h35Var, View view, int i) {
        super(i, view);
        this.N = h35Var;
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
