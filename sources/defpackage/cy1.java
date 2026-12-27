package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class cy1 extends LinearLayout {
    public final dy1[] a;

    public cy1(Context context) {
        super(context);
        this.a = new dy1[2];
    }

    public final void a(gu1 gu1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = gu1Var;
            addView(gu1Var, layoutParams);
        }
    }

    public dy1[] getButtons() {
        return this.a;
    }
}
