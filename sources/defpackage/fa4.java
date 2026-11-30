package defpackage;

import android.widget.TextView;
public final class fa4 extends TextView {
    public boolean a;
    public boolean b;

    @Override
    public final void requestLayout() {
        if (this.b) {
            invalidate();
        } else {
            super.requestLayout();
        }
    }
}
