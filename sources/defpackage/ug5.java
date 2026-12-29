package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public abstract class ug5 extends FrameLayout {
    public int a;
    public ni5 b;
    public nh5 c;
    public pe2 d;
    public boolean e;
    public final boolean f;

    public ug5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        int measuredHeight;
        ni5 ni5Var = this.b;
        if (ni5Var != null) {
            measuredHeight = ni5Var.F();
        } else {
            measuredHeight = getMeasuredHeight();
        }
        return measuredHeight;
    }

    public pe2 getParticipant() {
        return this.d;
    }

    public nh5 getRenderer() {
        return this.c;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3;
        float f2;
        if (this.f) {
            ((View) getParent()).getMeasuredWidth();
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.b.F(), 1073741824));
            return;
        }
        if (og5.t5) {
            f = 3.0f;
        } else {
            f = 2.0f;
        }
        int M = nm.q.x - (nm.M(14.0f) << 1);
        if (og5.t5) {
            i3 = -nm.M(90.0f);
        } else {
            i3 = 0;
        }
        float f3 = M + i3;
        if (og5.u5) {
            f2 = f3 / 2.0f;
        } else {
            f2 = f3 / f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (f2 + nm.M(4.0f)), 1073741824));
    }

    public void setRenderer(nh5 nh5Var) {
        this.c = nh5Var;
    }
}
