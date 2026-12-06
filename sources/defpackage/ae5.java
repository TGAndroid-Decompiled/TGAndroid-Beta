package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public abstract class ae5 extends FrameLayout {
    public int a;
    public bg5 b;
    public te5 c;
    public re2 d;
    public boolean e;
    public final boolean f;

    public ae5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        int measuredHeight;
        bg5 bg5Var = this.b;
        if (bg5Var != null) {
            measuredHeight = bg5Var.F();
        } else {
            measuredHeight = getMeasuredHeight();
        }
        return measuredHeight;
    }

    public re2 getParticipant() {
        return this.d;
    }

    public te5 getRenderer() {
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
        if (td5.q5) {
            f = 3.0f;
        } else {
            f = 2.0f;
        }
        int M = ul.q.x - (ul.M(14.0f) << 1);
        if (td5.q5) {
            i3 = -ul.M(90.0f);
        } else {
            i3 = 0;
        }
        float f3 = M + i3;
        if (td5.r5) {
            f2 = f3 / 2.0f;
        } else {
            f2 = f3 / f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (f2 + ul.M(4.0f)), 1073741824));
    }

    public void setRenderer(te5 te5Var) {
        this.c = te5Var;
    }
}
