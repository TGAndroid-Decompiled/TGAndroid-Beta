package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
public final class i35 extends om {
    public final j35 N;

    public i35(j35 j35Var, View view, int i) {
        super(i, view);
        this.N = j35Var;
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
