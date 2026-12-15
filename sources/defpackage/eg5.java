package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public abstract class eg5 extends FrameLayout {
    public int a;
    public fi5 b;
    public yg5 c;
    public af2 d;
    public boolean e;
    public final boolean f;

    public eg5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        int measuredHeight;
        fi5 fi5Var = this.b;
        if (fi5Var != null) {
            measuredHeight = fi5Var.F();
        } else {
            measuredHeight = getMeasuredHeight();
        }
        return measuredHeight;
    }

    public af2 getParticipant() {
        return this.d;
    }

    public yg5 getRenderer() {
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
        if (xf5.q5) {
            f = 3.0f;
        } else {
            f = 2.0f;
        }
        int M = bm.q.x - (bm.M(14.0f) << 1);
        if (xf5.q5) {
            i3 = -bm.M(90.0f);
        } else {
            i3 = 0;
        }
        float f3 = M + i3;
        if (xf5.r5) {
            f2 = f3 / 2.0f;
        } else {
            f2 = f3 / f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (f2 + bm.M(4.0f)), 1073741824));
    }

    public void setRenderer(yg5 yg5Var) {
        this.c = yg5Var;
    }
}
