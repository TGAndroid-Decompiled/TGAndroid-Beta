package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public abstract class kd5 extends FrameLayout {
    public int a;
    public mf5 b;
    public ee5 c;
    public me2 d;
    public boolean e;
    public final boolean f;

    public kd5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        int measuredHeight;
        mf5 mf5Var = this.b;
        if (mf5Var != null) {
            measuredHeight = mf5Var.F();
        } else {
            measuredHeight = getMeasuredHeight();
        }
        return measuredHeight;
    }

    public me2 getParticipant() {
        return this.d;
    }

    public ee5 getRenderer() {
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
        if (dd5.q5) {
            f = 3.0f;
        } else {
            f = 2.0f;
        }
        int M = ol.q.x - (ol.M(14.0f) << 1);
        if (dd5.q5) {
            i3 = -ol.M(90.0f);
        } else {
            i3 = 0;
        }
        float f3 = M + i3;
        if (dd5.r5) {
            f2 = f3 / 2.0f;
        } else {
            f2 = f3 / f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (f2 + ol.M(4.0f)), 1073741824));
    }

    public void setRenderer(ee5 ee5Var) {
        this.c = ee5Var;
    }
}
