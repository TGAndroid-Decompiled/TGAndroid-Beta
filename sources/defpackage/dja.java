package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class dja extends i41 {
    public int c;

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(j6c.qj);
            xf0 xf0Var = this.a;
            if (xf0Var != null && themedColor != this.c) {
                this.c = themedColor;
                xf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
