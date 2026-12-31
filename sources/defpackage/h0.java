package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
public final class h0 extends vre {
    public boolean O;
    public float P;
    public float Q;
    public ValueAnimator R;

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View childAt = getChildAt(0);
        TextView valueTextView = getValueTextView();
        if (childAt != null && valueTextView != null) {
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = valueTextView.getMeasuredHeight();
            int M = pm.M(3.0f);
            float M2 = (pm.M(60.0f) - ((measuredHeight + M) + measuredHeight2)) / 2.0f;
            childAt.setTranslationY(pm.V1((pm.M(50.0f) - measuredHeight) / 2.0f, M2, this.P) - childAt.getTop());
            valueTextView.setTranslationY((((1.0f - this.P) * pm.M(5.0f)) + ((M2 + measuredHeight) + M)) - valueTextView.getTop());
            valueTextView.setAlpha(this.P);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), Math.round(pm.Y1(this.P, pm.M(50.0f), pm.M(60.0f))));
    }
}
