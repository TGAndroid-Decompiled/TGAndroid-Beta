package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class j3a extends FrameLayout {
    public FrameLayout a;
    public sj b;
    public an8 c;
    public String d;
    public ValueAnimator e;
    public float f;
    public Boolean h;
    public ValueAnimator n;

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(hm.L(5.0f), hm.L(8.0f), hm.L(5.0f), hm.L(8.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + hm.L(44.0f), 1073741824));
    }
}
