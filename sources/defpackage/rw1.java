package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class rw1 extends LinearLayout {
    public final sw1[] a;

    public rw1(Context context) {
        super(context);
        this.a = new sw1[2];
    }

    public final void a(ys1 ys1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = ys1Var;
            addView(ys1Var, layoutParams);
        }
    }

    public sw1[] getButtons() {
        return this.a;
    }
}
