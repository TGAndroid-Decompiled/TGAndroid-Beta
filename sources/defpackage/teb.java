package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
public final class teb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final TextView a;
    public final nkb b;
    public final TextView c;
    public final nm9 d;

    public teb(nm9 nm9Var, TextView textView, nkb nkbVar, TextView textView2) {
        this.d = nm9Var;
        this.a = textView;
        this.b = nkbVar;
        this.c = textView2;
    }

    @Override
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = bm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        nm9 nm9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(k1f.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(k1f.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            nm9Var.requestLayout();
        }
        nm9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
