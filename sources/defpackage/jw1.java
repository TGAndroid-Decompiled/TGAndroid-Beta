package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class jw1 extends LinearLayout {
    public final kw1[] a;

    public jw1(Context context) {
        super(context);
        this.a = new kw1[2];
    }

    public final void a(ps1 ps1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = ps1Var;
            addView(ps1Var, layoutParams);
        }
    }

    public kw1[] getButtons() {
        return this.a;
    }
}
