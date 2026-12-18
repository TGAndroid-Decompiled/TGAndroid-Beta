package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public abstract class r31 extends a41 {
    private q31 button;
    private int childrenMeasuredWidth;
    f6c resourcesProvider;
    public p41 timerView;
    private boolean wrapWidth;

    public r31(Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.resourcesProvider = f6cVar;
    }

    public q31 getButton() {
        return this.button;
    }

    @Override
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        q31 q31Var = this.button;
        if (q31Var != null && view != q31Var) {
            i2 = fr1.h(12.0f, q31Var.getMeasuredWidth(), i2);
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

    public void setButton(q31 q31Var) {
        q31 q31Var2 = this.button;
        if (q31Var2 != null) {
            removeCallback(q31Var2);
            removeView(this.button);
        }
        this.button = q31Var;
        if (q31Var != null) {
            addCallback(q31Var);
            addView(q31Var, 0, zdf.h(-2.0f, -2.0f, 8388629));
        }
    }

    public void setTimer() {
        p41 p41Var = new p41(getContext(), this.resourcesProvider);
        this.timerView = p41Var;
        p41Var.b = 5000L;
        addView(p41Var, zdf.i(20.0f, 20.0f, 8388627, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public void setWrapWidth() {
        this.wrapWidth = true;
    }
}
