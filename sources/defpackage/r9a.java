package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class r9a extends FrameLayout {
    public FrameLayout a;
    public mj b;
    public lt8 c;
    public String d;
    public ValueAnimator e;
    public float f;
    public Boolean h;
    public ValueAnimator n;

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(bm.M(5.0f), bm.M(8.0f), bm.M(5.0f), bm.M(8.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + bm.M(44.0f), 1073741824));
    }
}
