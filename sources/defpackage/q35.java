package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
public final class q35 extends om {
    public final r35 N;

    public q35(r35 r35Var, View view, int i) {
        super(i, view);
        this.N = r35Var;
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
