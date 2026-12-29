package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
public final class m45 extends an {
    public final n45 Q;

    public m45(n45 n45Var, View view, int i) {
        super(i, view);
        this.Q = n45Var;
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
