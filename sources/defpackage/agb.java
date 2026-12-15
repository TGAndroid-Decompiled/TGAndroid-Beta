package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
public final class agb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final TextView a;
    public final ulb b;
    public final TextView c;
    public final jn9 d;

    public agb(jn9 jn9Var, TextView textView, ulb ulbVar, TextView textView2) {
        this.d = jn9Var;
        this.a = textView;
        this.b = ulbVar;
        this.c = textView2;
    }

    @Override
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = bm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        jn9 jn9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(x2f.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(x2f.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            jn9Var.requestLayout();
        }
        jn9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
