package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class mw1 extends LinearLayout {
    public final nw1[] a;

    public mw1(Context context) {
        super(context);
        this.a = new nw1[2];
    }

    public final void a(qs1 qs1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = qs1Var;
            addView(qs1Var, layoutParams);
        }
    }

    public nw1[] getButtons() {
        return this.a;
    }
}
