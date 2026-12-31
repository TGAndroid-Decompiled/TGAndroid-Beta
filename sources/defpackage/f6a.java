package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class f6a extends o31 {
    public int c;

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(ave.qj);
            wf0 wf0Var = this.a;
            if (wf0Var != null && themedColor != this.c) {
                this.c = themedColor;
                wf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
