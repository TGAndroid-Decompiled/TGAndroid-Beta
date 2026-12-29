package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class fca extends a41 {
    public int c;

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(yle.qj);
            cg0 cg0Var = this.a;
            if (cg0Var != null && themedColor != this.c) {
                this.c = themedColor;
                cg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
