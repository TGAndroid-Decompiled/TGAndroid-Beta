package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public abstract class bm5 extends FrameLayout {
    public int a;
    public bo5 b;
    public um5 c;
    public eh2 d;
    public boolean e;
    public final boolean f;

    public bm5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        int measuredHeight;
        bo5 bo5Var = this.b;
        if (bo5Var != null) {
            measuredHeight = bo5Var.F();
        } else {
            measuredHeight = getMeasuredHeight();
        }
        return measuredHeight;
    }

    public eh2 getParticipant() {
        return this.d;
    }

    public um5 getRenderer() {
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
        if (ul5.t5) {
            f = 3.0f;
        } else {
            f = 2.0f;
        }
        int M = cn.q.x - (cn.M(14.0f) << 1);
        if (ul5.t5) {
            i3 = -cn.M(90.0f);
        } else {
            i3 = 0;
        }
        float f3 = M + i3;
        if (ul5.u5) {
            f2 = f3 / 2.0f;
        } else {
            f2 = f3 / f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (f2 + cn.M(4.0f)), 1073741824));
    }

    public void setRenderer(um5 um5Var) {
        this.c = um5Var;
    }
}
