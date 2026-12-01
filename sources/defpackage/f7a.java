package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class f7a extends t21 {
    public int c;

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(etb.yj);
            ne0 ne0Var = this.a;
            if (ne0Var != null && themedColor != this.c) {
                this.c = themedColor;
                ne0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
