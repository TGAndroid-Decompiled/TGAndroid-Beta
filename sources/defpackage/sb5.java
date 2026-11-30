package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public abstract class sb5 extends FrameLayout {
    public int a;
    public ud5 b;
    public mc5 c;
    public fd2 d;
    public boolean e;
    public final boolean f;

    public sb5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        int measuredHeight;
        ud5 ud5Var = this.b;
        if (ud5Var != null) {
            measuredHeight = ud5Var.F();
        } else {
            measuredHeight = getMeasuredHeight();
        }
        return measuredHeight;
    }

    public fd2 getParticipant() {
        return this.d;
    }

    public mc5 getRenderer() {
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
        if (lb5.u5) {
            f = 3.0f;
        } else {
            f = 2.0f;
        }
        int M = hl.q.x - (hl.M(14.0f) << 1);
        if (lb5.u5) {
            i3 = -hl.M(90.0f);
        } else {
            i3 = 0;
        }
        float f3 = M + i3;
        if (lb5.v5) {
            f2 = f3 / 2.0f;
        } else {
            f2 = f3 / f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (f2 + hl.M(4.0f)), 1073741824));
    }

    public void setRenderer(mc5 mc5Var) {
        this.c = mc5Var;
    }
}
