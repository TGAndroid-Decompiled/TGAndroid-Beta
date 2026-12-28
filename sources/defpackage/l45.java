package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
public final class l45 extends an {
    public final m45 Q;

    public l45(m45 m45Var, View view, int i) {
        super(i, view);
        this.Q = m45Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.Q;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
