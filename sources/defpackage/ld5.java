package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public abstract class ld5 extends FrameLayout {
    public int a;
    public nf5 b;
    public fe5 c;
    public me2 d;
    public boolean e;
    public final boolean f;

    public ld5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        int measuredHeight;
        nf5 nf5Var = this.b;
        if (nf5Var != null) {
            measuredHeight = nf5Var.F();
        } else {
            measuredHeight = getMeasuredHeight();
        }
        return measuredHeight;
    }

    public me2 getParticipant() {
        return this.d;
    }

    public fe5 getRenderer() {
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
        if (ed5.q5) {
            f = 3.0f;
        } else {
            f = 2.0f;
        }
        int M = ol.q.x - (ol.M(14.0f) << 1);
        if (ed5.q5) {
            i3 = -ol.M(90.0f);
        } else {
            i3 = 0;
        }
        float f3 = M + i3;
        if (ed5.r5) {
            f2 = f3 / 2.0f;
        } else {
            f2 = f3 / f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (f2 + ol.M(4.0f)), 1073741824));
    }

    public void setRenderer(fe5 fe5Var) {
        this.c = fe5Var;
    }
}
