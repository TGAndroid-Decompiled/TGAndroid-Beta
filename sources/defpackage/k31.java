package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public abstract class k31 extends t31 {
    private j31 button;
    private int childrenMeasuredWidth;
    ule resourcesProvider;
    public h41 timerView;
    private boolean wrapWidth;

    public k31(Context context, ule uleVar) {
        super(context, uleVar);
        this.resourcesProvider = uleVar;
    }

    public j31 getButton() {
        return this.button;
    }

    @Override
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        j31 j31Var = this.button;
        if (j31Var != null && view != j31Var) {
            i2 = oq1.h(12.0f, j31Var.getMeasuredWidth(), i2);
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

    public void setButton(j31 j31Var) {
        j31 j31Var2 = this.button;
        if (j31Var2 != null) {
            removeCallback(j31Var2);
            removeView(this.button);
        }
        this.button = j31Var;
        if (j31Var != null) {
            addCallback(j31Var);
            addView(j31Var, 0, euh.h(-2.0f, -2.0f, 8388629));
        }
    }

    public void setTimer() {
        h41 h41Var = new h41(getContext(), this.resourcesProvider);
        this.timerView = h41Var;
        h41Var.b = 5000L;
        addView(h41Var, euh.i(20.0f, 20.0f, 8388627, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public void setWrapWidth() {
        this.wrapWidth = true;
    }
}
