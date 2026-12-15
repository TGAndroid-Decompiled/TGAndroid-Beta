package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
public final class dgb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final TextView a;
    public final bmb b;
    public final TextView c;
    public final mn9 d;

    public dgb(mn9 mn9Var, TextView textView, bmb bmbVar, TextView textView2) {
        this.d = mn9Var;
        this.a = textView;
        this.b = bmbVar;
        this.c = textView2;
    }

    @Override
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = bm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        mn9 mn9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(h3f.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(h3f.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            mn9Var.requestLayout();
        }
        mn9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
