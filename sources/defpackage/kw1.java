package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class kw1 extends LinearLayout {
    public final lw1[] a;

    public kw1(Context context) {
        super(context);
        this.a = new lw1[2];
    }

    public final void a(rs1 rs1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = rs1Var;
            addView(rs1Var, layoutParams);
        }
    }

    public lw1[] getButtons() {
        return this.a;
    }
}
