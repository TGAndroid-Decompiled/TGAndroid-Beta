package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
public final class d35 extends om {
    public final e35 N;

    public d35(e35 e35Var, View view, int i) {
        super(i, view);
        this.N = e35Var;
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
