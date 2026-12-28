package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public abstract class j31 extends s31 {
    private i31 button;
    private int childrenMeasuredWidth;
    wie resourcesProvider;
    public g41 timerView;
    private boolean wrapWidth;

    public j31(Context context, wie wieVar) {
        super(context, wieVar);
        this.resourcesProvider = wieVar;
    }

    public i31 getButton() {
        return this.button;
    }

    @Override
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        i31 i31Var = this.button;
        if (i31Var != null && view != i31Var) {
            i2 = mq1.h(12.0f, i31Var.getMeasuredWidth(), i2);
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
        if (view != this.button) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            this.childrenMeasuredWidth = Math.max(this.childrenMeasuredWidth, view.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        this.childrenMeasuredWidth = 0;
        if (this.wrapWidth) {
            i = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.button != null && View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(this.button.getMeasuredWidth() + this.childrenMeasuredWidth, getMeasuredHeight());
        }
    }

    public void setButton(i31 i31Var) {
        i31 i31Var2 = this.button;
        if (i31Var2 != null) {
            removeCallback(i31Var2);
            removeView(this.button);
        }
        this.button = i31Var;
        if (i31Var != null) {
            addCallback(i31Var);
            addView(i31Var, 0, nqh.h(-2.0f, -2.0f, 8388629));
        }
    }

    public void setTimer() {
        g41 g41Var = new g41(getContext(), this.resourcesProvider);
        this.timerView = g41Var;
        g41Var.b = 5000L;
        addView(g41Var, nqh.i(20.0f, 20.0f, 8388627, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public void setWrapWidth() {
        this.wrapWidth = true;
    }
}
