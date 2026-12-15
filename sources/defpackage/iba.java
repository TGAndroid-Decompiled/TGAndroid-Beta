package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class iba extends q31 {
    public int c;

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(eyb.qj);
            mf0 mf0Var = this.a;
            if (mf0Var != null && themedColor != this.c) {
                this.c = themedColor;
                mf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
