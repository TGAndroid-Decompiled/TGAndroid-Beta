package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
public final class v8b implements ViewTreeObserver.OnGlobalLayoutListener {
    public final TextView a;
    public final teb b;
    public final TextView c;
    public final zi9 d;

    public v8b(zi9 zi9Var, TextView textView, teb tebVar, TextView textView2) {
        this.d = zi9Var;
        this.a = textView;
        this.b = tebVar;
        this.c = textView2;
    }

    @Override
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = pm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        zi9 zi9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(g2i.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(g2i.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            zi9Var.requestLayout();
        }
        zi9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
