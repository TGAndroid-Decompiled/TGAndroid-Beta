package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public abstract class kb5 extends FrameLayout {
    public int a;
    public md5 b;
    public ec5 c;
    public ce2 d;
    public boolean e;
    public final boolean f;

    public kb5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        int measuredHeight;
        md5 md5Var = this.b;
        if (md5Var != null) {
            measuredHeight = md5Var.F();
        } else {
            measuredHeight = getMeasuredHeight();
        }
        return measuredHeight;
    }

    public ce2 getParticipant() {
        return this.d;
    }

    public ec5 getRenderer() {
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
        if (db5.u5) {
            f = 3.0f;
        } else {
            f = 2.0f;
        }
        int L = hm.q.x - (hm.L(14.0f) << 1);
        if (db5.u5) {
            i3 = -hm.L(90.0f);
        } else {
            i3 = 0;
        }
        float f3 = L + i3;
        if (db5.v5) {
            f2 = f3 / 2.0f;
        } else {
            f2 = f3 / f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (f2 + hm.L(4.0f)), 1073741824));
    }

    public void setRenderer(ec5 ec5Var) {
        this.c = ec5Var;
    }
}
