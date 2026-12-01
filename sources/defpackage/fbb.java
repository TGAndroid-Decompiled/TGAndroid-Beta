package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
public final class fbb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final TextView a;
    public final bhb b;
    public final TextView c;
    public final mj9 d;

    public fbb(mj9 mj9Var, TextView textView, bhb bhbVar, TextView textView2) {
        this.d = mj9Var;
        this.a = textView;
        this.b = bhbVar;
        this.c = textView2;
    }

    @Override
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = gl.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        mj9 mj9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(uxe.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(uxe.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            mj9Var.requestLayout();
        }
        mj9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
