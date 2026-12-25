package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class uja extends g51 {
    public int c;

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(d7c.qj);
            yg0 yg0Var = this.a;
            if (yg0Var != null && themedColor != this.c) {
                this.c = themedColor;
                yg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
