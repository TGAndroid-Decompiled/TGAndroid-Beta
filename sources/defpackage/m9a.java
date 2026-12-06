package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class m9a extends l31 {
    public int c;

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(svb.wj);
            gf0 gf0Var = this.a;
            if (gf0Var != null && themedColor != this.c) {
                this.c = themedColor;
                gf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
