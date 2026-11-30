package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public abstract class oa5 extends FrameLayout {
    public int a;
    public qc5 b;
    public hb5 c;
    public ed2 d;
    public boolean e;
    public final boolean f;

    public oa5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        int measuredHeight;
        qc5 qc5Var = this.b;
        if (qc5Var != null) {
            measuredHeight = qc5Var.F();
        } else {
            measuredHeight = getMeasuredHeight();
        }
        return measuredHeight;
    }

    public ed2 getParticipant() {
        return this.d;
    }

    public hb5 getRenderer() {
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
        if (ha5.u5) {
            f = 3.0f;
        } else {
            f = 2.0f;
        }
        int M = gl.q.x - (gl.M(14.0f) << 1);
        if (ha5.u5) {
            i3 = -gl.M(90.0f);
        } else {
            i3 = 0;
        }
        float f3 = M + i3;
        if (ha5.v5) {
            f2 = f3 / 2.0f;
        } else {
            f2 = f3 / f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (f2 + gl.M(4.0f)), 1073741824));
    }

    public void setRenderer(hb5 hb5Var) {
        this.c = hb5Var;
    }
}
