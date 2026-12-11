package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
public final class oeb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final TextView a;
    public final ikb b;
    public final TextView c;
    public final fm9 d;

    public oeb(fm9 fm9Var, TextView textView, ikb ikbVar, TextView textView2) {
        this.d = fm9Var;
        this.a = textView;
        this.b = ikbVar;
        this.c = textView2;
    }

    @Override
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = am.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        fm9 fm9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(b1f.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(b1f.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            fm9Var.requestLayout();
        }
        fm9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
