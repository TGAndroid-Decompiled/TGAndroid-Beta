package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
public final class aib implements ViewTreeObserver.OnGlobalLayoutListener {
    public final TextView a;
    public final eob b;
    public final TextView c;
    public final lp9 d;

    public aib(lp9 lp9Var, TextView textView, eob eobVar, TextView textView2) {
        this.d = lp9Var;
        this.a = textView;
        this.b = eobVar;
        this.c = textView2;
    }

    @Override
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = bm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        lp9 lp9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(n6f.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(n6f.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            lp9Var.requestLayout();
        }
        lp9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
