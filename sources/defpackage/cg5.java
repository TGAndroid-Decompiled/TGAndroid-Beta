package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public abstract class cg5 extends FrameLayout {
    public int a;
    public di5 b;
    public wg5 c;
    public af2 d;
    public boolean e;
    public final boolean f;

    public cg5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        int measuredHeight;
        di5 di5Var = this.b;
        if (di5Var != null) {
            measuredHeight = di5Var.F();
        } else {
            measuredHeight = getMeasuredHeight();
        }
        return measuredHeight;
    }

    public af2 getParticipant() {
        return this.d;
    }

    public wg5 getRenderer() {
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
        if (vf5.q5) {
            f = 3.0f;
        } else {
            f = 2.0f;
        }
        int M = bm.q.x - (bm.M(14.0f) << 1);
        if (vf5.q5) {
            i3 = -bm.M(90.0f);
        } else {
            i3 = 0;
        }
        float f3 = M + i3;
        if (vf5.r5) {
            f2 = f3 / 2.0f;
        } else {
            f2 = f3 / f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (f2 + bm.M(4.0f)), 1073741824));
    }

    public void setRenderer(wg5 wg5Var) {
        this.c = wg5Var;
    }
}
