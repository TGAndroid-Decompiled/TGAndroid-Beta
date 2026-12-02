package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public abstract class o21 extends x21 {
    private n21 button;
    private int childrenMeasuredWidth;
    stb resourcesProvider;
    public m31 timerView;
    private boolean wrapWidth;

    public o21(Context context, stb stbVar) {
        super(context, stbVar);
        this.resourcesProvider = stbVar;
    }

    public n21 getButton() {
        return this.button;
    }

    @Override
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        n21 n21Var = this.button;
        if (n21Var != null && view != n21Var) {
            i2 = z00.A(12.0f, n21Var.getMeasuredWidth(), i2);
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

    public void setButton(n21 n21Var) {
        n21 n21Var2 = this.button;
        if (n21Var2 != null) {
            removeCallback(n21Var2);
            removeView(this.button);
        }
        this.button = n21Var;
        if (n21Var != null) {
            addCallback(n21Var);
            addView(n21Var, 0, tye.h(-2.0f, -2.0f, 8388629));
        }
    }

    public void setTimer() {
        m31 m31Var = new m31(getContext(), this.resourcesProvider);
        this.timerView = m31Var;
        m31Var.b = 5000L;
        addView(m31Var, tye.i(20.0f, 20.0f, 8388627, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public void setWrapWidth() {
        this.wrapWidth = true;
    }
}
