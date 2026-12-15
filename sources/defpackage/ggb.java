package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
public final class ggb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final TextView a;
    public final gmb b;
    public final TextView c;
    public final pn9 d;

    public ggb(pn9 pn9Var, TextView textView, gmb gmbVar, TextView textView2) {
        this.d = pn9Var;
        this.a = textView;
        this.b = gmbVar;
        this.c = textView2;
    }

    @Override
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = bm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        pn9 pn9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(l3f.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(l3f.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            pn9Var.requestLayout();
        }
        pn9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
