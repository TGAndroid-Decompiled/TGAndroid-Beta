package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class haa extends q31 {
    public int c;

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(nwb.wj);
            lf0 lf0Var = this.a;
            if (lf0Var != null && themedColor != this.c) {
                this.c = themedColor;
                lf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
