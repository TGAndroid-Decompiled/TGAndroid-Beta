package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
public final class egb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final TextView a;
    public final emb b;
    public final TextView c;
    public final nn9 d;

    public egb(nn9 nn9Var, TextView textView, emb embVar, TextView textView2) {
        this.d = nn9Var;
        this.a = textView;
        this.b = embVar;
        this.c = textView2;
    }

    @Override
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = bm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        nn9 nn9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(j3f.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(j3f.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            nn9Var.requestLayout();
        }
        nn9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
