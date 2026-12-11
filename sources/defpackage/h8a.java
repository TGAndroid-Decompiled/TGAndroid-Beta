package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class h8a extends FrameLayout {
    public FrameLayout a;
    public lj b;
    public fs8 c;
    public String d;
    public ValueAnimator e;
    public float f;
    public Boolean h;
    public ValueAnimator n;

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(am.M(5.0f), am.M(8.0f), am.M(5.0f), am.M(8.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + am.M(44.0f), 1073741824));
    }
}
