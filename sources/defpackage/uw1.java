package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class uw1 extends LinearLayout {
    public final vw1[] a;

    public uw1(Context context) {
        super(context);
        this.a = new vw1[2];
    }

    public final void a(at1 at1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = at1Var;
            addView(at1Var, layoutParams);
        }
    }

    public vw1[] getButtons() {
        return this.a;
    }
}
