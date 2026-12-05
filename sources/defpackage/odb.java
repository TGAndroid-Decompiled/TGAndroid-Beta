package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
public final class odb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final TextView a;
    public final ijb b;
    public final TextView c;
    public final il9 d;

    public odb(il9 il9Var, TextView textView, ijb ijbVar, TextView textView2) {
        this.d = il9Var;
        this.a = textView;
        this.b = ijbVar;
        this.c = textView2;
    }

    @Override
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = pl.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        il9 il9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(j0f.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(j0f.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            il9Var.requestLayout();
        }
        il9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
