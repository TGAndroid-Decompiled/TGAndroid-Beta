package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public abstract class u21 extends d31 {
    private t21 button;
    private int childrenMeasuredWidth;
    nvb resourcesProvider;
    public s31 timerView;
    private boolean wrapWidth;

    public u21(Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.resourcesProvider = nvbVar;
    }

    public t21 getButton() {
        return this.button;
    }

    @Override
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        t21 t21Var = this.button;
        if (t21Var != null && view != t21Var) {
            i2 = f10.A(12.0f, t21Var.getMeasuredWidth(), i2);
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

    public void setButton(t21 t21Var) {
        t21 t21Var2 = this.button;
        if (t21Var2 != null) {
            removeCallback(t21Var2);
            removeView(this.button);
        }
        this.button = t21Var;
        if (t21Var != null) {
            addCallback(t21Var);
            addView(t21Var, 0, n0f.h(-2.0f, -2.0f, 8388629));
        }
    }

    public void setTimer() {
        s31 s31Var = new s31(getContext(), this.resourcesProvider);
        this.timerView = s31Var;
        s31Var.b = 5000L;
        addView(s31Var, n0f.i(20.0f, 20.0f, 8388627, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public void setWrapWidth() {
        this.wrapWidth = true;
    }
}
