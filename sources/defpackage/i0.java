package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
public final class i0 extends lnb {
    public boolean L;
    public float M;
    public float N;
    public ValueAnimator O;

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View childAt = getChildAt(0);
        TextView valueTextView = getValueTextView();
        if (childAt != null && valueTextView != null) {
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = valueTextView.getMeasuredHeight();
            int M = gl.M(3.0f);
            float M2 = (gl.M(60.0f) - ((measuredHeight + M) + measuredHeight2)) / 2.0f;
            childAt.setTranslationY(gl.S1((gl.M(50.0f) - measuredHeight) / 2.0f, M2, this.M) - childAt.getTop());
            valueTextView.setTranslationY((((1.0f - this.M) * gl.M(5.0f)) + ((M2 + measuredHeight) + M)) - valueTextView.getTop());
            valueTextView.setAlpha(this.M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), Math.round(gl.V1(this.M, gl.M(50.0f), gl.M(60.0f))));
    }
}
