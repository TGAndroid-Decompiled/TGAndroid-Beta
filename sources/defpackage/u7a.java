package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class u7a extends FrameLayout {
    public FrameLayout a;
    public gj b;
    public kr8 c;
    public String d;
    public ValueAnimator e;
    public float f;
    public Boolean h;
    public ValueAnimator n;

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(ul.M(5.0f), ul.M(8.0f), ul.M(5.0f), ul.M(8.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + ul.M(44.0f), 1073741824));
    }
}
