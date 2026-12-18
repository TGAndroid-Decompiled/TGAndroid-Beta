package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class lha extends FrameLayout {
    public FrameLayout a;
    public nj b;
    public d09 c;
    public String d;
    public ValueAnimator e;
    public float f;
    public Boolean h;
    public ValueAnimator n;

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(cm.M(5.0f), cm.M(8.0f), cm.M(5.0f), cm.M(8.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + cm.M(44.0f), 1073741824));
    }
}
