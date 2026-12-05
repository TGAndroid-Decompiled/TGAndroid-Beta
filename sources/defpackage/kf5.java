package defpackage;

import android.widget.LinearLayout;
import android.widget.TextView;
public abstract class kf5 extends ly0 {
    public vpc h1;
    public if5 i1;
    public LinearLayout j1;
    public TextView[] k1;
    public float l1;
    public int m1;

    public final void y0() {
        TextView textView;
        TextView[] textViewArr = this.k1;
        int i = this.m1;
        TextView textView2 = textViewArr[i];
        if (i < textViewArr.length - 1) {
            textView = textViewArr[i + 1];
        } else {
            textView = null;
        }
        this.b.getMeasuredWidth();
        float measuredWidth = (textView2.getMeasuredWidth() / 2) + textView2.getLeft();
        float measuredWidth2 = (this.b.getMeasuredWidth() / 2) - measuredWidth;
        if (textView != null) {
            measuredWidth2 -= (((textView.getMeasuredWidth() / 2) + textView.getLeft()) - measuredWidth) * this.l1;
        }
        for (int i2 = 0; i2 < textViewArr.length; i2++) {
            int i3 = this.m1;
            float f = 0.9f;
            float f2 = 0.7f;
            if (i2 >= i3 && i2 <= i3 + 1) {
                float f3 = this.l1;
                float f4 = 0.3f * f3;
                if (i2 == i3) {
                    f2 = 1.0f - f4;
                    f = 1.0f - (f3 * 0.1f);
                } else {
                    f2 = 0.7f + f4;
                    f = 0.9f + (f3 * 0.1f);
                }
            }
            textViewArr[i2].setAlpha(f2);
            textViewArr[i2].setScaleX(f);
            textViewArr[i2].setScaleY(f);
        }
        this.j1.setTranslationX(measuredWidth2);
        this.i1.invalidate();
    }
}
