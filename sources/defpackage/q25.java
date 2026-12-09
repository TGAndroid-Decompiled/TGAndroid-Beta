package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
public final class q25 extends om {
    public final r25 N;

    public q25(r25 r25Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = r25Var;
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
