package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public abstract class qc5 extends FrameLayout {
    public int a;
    public se5 b;
    public kd5 c;
    public zd2 d;
    public boolean e;
    public final boolean f;

    public qc5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        int measuredHeight;
        se5 se5Var = this.b;
        if (se5Var != null) {
            measuredHeight = se5Var.F();
        } else {
            measuredHeight = getMeasuredHeight();
        }
        return measuredHeight;
    }

    public zd2 getParticipant() {
        return this.d;
    }

    public kd5 getRenderer() {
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
        if (jc5.q5) {
            f = 3.0f;
        } else {
            f = 2.0f;
        }
        int M = gl.q.x - (gl.M(14.0f) << 1);
        if (jc5.q5) {
            i3 = -gl.M(90.0f);
        } else {
            i3 = 0;
        }
        float f3 = M + i3;
        if (jc5.r5) {
            f2 = f3 / 2.0f;
        } else {
            f2 = f3 / f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (f2 + gl.M(4.0f)), 1073741824));
    }

    public void setRenderer(kd5 kd5Var) {
        this.c = kd5Var;
    }
}
