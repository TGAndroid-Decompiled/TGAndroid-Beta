package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class jy1 extends LinearLayout {
    public final ky1[] a;

    public jy1(Context context) {
        super(context);
        this.a = new ky1[2];
    }

    public final void a(nu1 nu1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = nu1Var;
            addView(nu1Var, layoutParams);
        }
    }

    public ky1[] getButtons() {
        return this.a;
    }
}
