package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
public final class u8b implements ViewTreeObserver.OnGlobalLayoutListener {
    public final TextView a;
    public final qeb b;
    public final TextView c;
    public final bh9 d;

    public u8b(bh9 bh9Var, TextView textView, qeb qebVar, TextView textView2) {
        this.d = bh9Var;
        this.a = textView;
        this.b = qebVar;
        this.c = textView2;
    }

    @Override
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = gl.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        bh9 bh9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(que.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(que.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            bh9Var.requestLayout();
        }
        bh9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
