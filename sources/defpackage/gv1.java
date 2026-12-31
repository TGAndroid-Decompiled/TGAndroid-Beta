package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class gv1 extends LinearLayout {
    public final hv1[] a;

    public gv1(Context context) {
        super(context);
        this.a = new hv1[2];
    }

    public final void a(zr1 zr1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = zr1Var;
            addView(zr1Var, layoutParams);
        }
    }

    public hv1[] getButtons() {
        return this.a;
    }
}
