package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class hy1 extends LinearLayout {
    public final iy1[] a;

    public hy1(Context context) {
        super(context);
        this.a = new iy1[2];
    }

    public final void a(lu1 lu1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = lu1Var;
            addView(lu1Var, layoutParams);
        }
    }

    public iy1[] getButtons() {
        return this.a;
    }
}
