package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public abstract class l41 extends u41 {
    private k41 button;
    private int childrenMeasuredWidth;
    krd resourcesProvider;
    public j51 timerView;
    private boolean wrapWidth;

    public l41(Context context, krd krdVar) {
        super(context, krdVar);
        this.resourcesProvider = krdVar;
    }

    public k41 getButton() {
        return this.button;
    }

    @Override
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        k41 k41Var = this.button;
        if (k41Var != null && view != k41Var) {
            i2 = xr1.h(12.0f, k41Var.getMeasuredWidth(), i2);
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

    public void setButton(k41 k41Var) {
        k41 k41Var2 = this.button;
        if (k41Var2 != null) {
            removeCallback(k41Var2);
            removeView(this.button);
        }
        this.button = k41Var;
        if (k41Var != null) {
            addCallback(k41Var);
            addView(k41Var, 0, tzg.h(-2.0f, -2.0f, 8388629));
        }
    }

    public void setTimer() {
        j51 j51Var = new j51(getContext(), this.resourcesProvider);
        this.timerView = j51Var;
        j51Var.b = 5000L;
        addView(j51Var, tzg.i(20.0f, 20.0f, 8388627, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public void setWrapWidth() {
        this.wrapWidth = true;
    }
}
