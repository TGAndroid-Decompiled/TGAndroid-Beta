package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class fda extends n31 {
    public int c;

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(p0c.qj);
            mf0 mf0Var = this.a;
            if (mf0Var != null && themedColor != this.c) {
                this.c = themedColor;
                mf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
