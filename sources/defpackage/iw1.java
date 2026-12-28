package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class iw1 extends LinearLayout {
    public final jw1[] a;

    public iw1(Context context) {
        super(context);
        this.a = new jw1[2];
    }

    public final void a(ts1 ts1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = ts1Var;
            addView(ts1Var, layoutParams);
        }
    }

    public jw1[] getButtons() {
        return this.a;
    }
}
