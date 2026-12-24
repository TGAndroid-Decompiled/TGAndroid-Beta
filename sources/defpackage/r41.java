package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public abstract class r41 extends a51 {
    private q41 button;
    private int childrenMeasuredWidth;
    h8c resourcesProvider;
    public p51 timerView;
    private boolean wrapWidth;

    public r41(Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.resourcesProvider = h8cVar;
    }

    public q41 getButton() {
        return this.button;
    }

    @Override
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        q41 q41Var = this.button;
        if (q41Var != null && view != q41Var) {
            i2 = ds1.h(12.0f, q41Var.getMeasuredWidth(), i2);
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

    public void setButton(q41 q41Var) {
        q41 q41Var2 = this.button;
        if (q41Var2 != null) {
            removeCallback(q41Var2);
            removeView(this.button);
        }
        this.button = q41Var;
        if (q41Var != null) {
            addCallback(q41Var);
            addView(q41Var, 0, mgf.h(-2.0f, -2.0f, 8388629));
        }
    }

    public void setTimer() {
        p51 p51Var = new p51(getContext(), this.resourcesProvider);
        this.timerView = p51Var;
        p51Var.b = 5000L;
        addView(p51Var, mgf.i(20.0f, 20.0f, 8388627, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public void setWrapWidth() {
        this.wrapWidth = true;
    }
}
