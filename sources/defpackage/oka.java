package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class oka extends c51 {
    public int c;

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(ord.qj);
            vg0 vg0Var = this.a;
            if (vg0Var != null && themedColor != this.c) {
                this.c = themedColor;
                vg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
