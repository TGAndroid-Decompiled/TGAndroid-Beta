package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public abstract class md5 extends FrameLayout {
    public int a;
    public of5 b;
    public ge5 c;
    public ne2 d;
    public boolean e;
    public final boolean f;

    public md5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        int measuredHeight;
        of5 of5Var = this.b;
        if (of5Var != null) {
            measuredHeight = of5Var.F();
        } else {
            measuredHeight = getMeasuredHeight();
        }
        return measuredHeight;
    }

    public ne2 getParticipant() {
        return this.d;
    }

    public ge5 getRenderer() {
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
        if (fd5.q5) {
            f = 3.0f;
        } else {
            f = 2.0f;
        }
        int M = pl.q.x - (pl.M(14.0f) << 1);
        if (fd5.q5) {
            i3 = -pl.M(90.0f);
        } else {
            i3 = 0;
        }
        float f3 = M + i3;
        if (fd5.r5) {
            f2 = f3 / 2.0f;
        } else {
            f2 = f3 / f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (f2 + pl.M(4.0f)), 1073741824));
    }

    public void setRenderer(ge5 ge5Var) {
        this.c = ge5Var;
    }
}
