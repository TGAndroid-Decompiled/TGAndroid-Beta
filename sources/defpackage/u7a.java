package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class u7a extends f31 {
    public int c;

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(xtb.yj);
            af0 af0Var = this.a;
            if (af0Var != null && themedColor != this.c) {
                this.c = themedColor;
                af0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
