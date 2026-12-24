package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class bja extends FrameLayout {
    public FrameLayout a;
    public nk b;
    public q19 c;
    public String d;
    public ValueAnimator e;
    public float f;
    public Boolean h;
    public ValueAnimator n;

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(cn.M(5.0f), cn.M(8.0f), cn.M(5.0f), cn.M(8.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + cn.M(44.0f), 1073741824));
    }
}
