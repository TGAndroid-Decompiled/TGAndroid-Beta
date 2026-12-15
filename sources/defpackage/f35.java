package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
public final class f35 extends om {
    public final g35 N;

    public f35(g35 g35Var, View view, int i) {
        super(i, view);
        this.N = g35Var;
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
