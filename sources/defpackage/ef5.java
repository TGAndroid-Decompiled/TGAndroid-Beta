package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public abstract class ef5 extends FrameLayout {
    public int a;
    public fh5 b;
    public yf5 c;
    public ue2 d;
    public boolean e;
    public final boolean f;

    public ef5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        int measuredHeight;
        fh5 fh5Var = this.b;
        if (fh5Var != null) {
            measuredHeight = fh5Var.F();
        } else {
            measuredHeight = getMeasuredHeight();
        }
        return measuredHeight;
    }

    public ue2 getParticipant() {
        return this.d;
    }

    public yf5 getRenderer() {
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
        if (xe5.q5) {
            f = 3.0f;
        } else {
            f = 2.0f;
        }
        int M = am.q.x - (am.M(14.0f) << 1);
        if (xe5.q5) {
            i3 = -am.M(90.0f);
        } else {
            i3 = 0;
        }
        float f3 = M + i3;
        if (xe5.r5) {
            f2 = f3 / 2.0f;
        } else {
            f2 = f3 / f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (f2 + am.M(4.0f)), 1073741824));
    }

    public void setRenderer(yf5 yf5Var) {
        this.c = yf5Var;
    }
}
