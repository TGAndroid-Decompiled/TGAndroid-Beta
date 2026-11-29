package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
public final class i0 extends xnb {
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
            int L = hm.L(3.0f);
            float L2 = (hm.L(60.0f) - ((measuredHeight + L) + measuredHeight2)) / 2.0f;
            childAt.setTranslationY(hm.R1((hm.L(50.0f) - measuredHeight) / 2.0f, L2, this.M) - childAt.getTop());
            valueTextView.setTranslationY((((1.0f - this.M) * hm.L(5.0f)) + ((L2 + measuredHeight) + L)) - valueTextView.getTop());
            valueTextView.setAlpha(this.M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), Math.round(hm.U1(this.M, hm.L(50.0f), hm.L(60.0f))));
    }
}
