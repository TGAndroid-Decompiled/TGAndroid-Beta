package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class tia extends FrameLayout {
    public FrameLayout a;
    public mk b;
    public n19 c;
    public String d;
    public ValueAnimator e;
    public float f;
    public Boolean h;
    public ValueAnimator n;

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(an.M(5.0f), an.M(8.0f), an.M(5.0f), an.M(8.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + an.M(44.0f), 1073741824));
    }
}
