package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public abstract class gi2 extends FrameLayout {
    public y5d a;
    public float b;
    public boolean c;
    public float d;
    public ValueAnimator e;

    public abstract void a(boolean z);

    public final void b(boolean z) {
        float f;
        this.c = z;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            this.e = null;
            valueAnimator.cancel();
        }
        if (z) {
            setVisibility(0);
        }
        float f2 = this.d;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.e = ofFloat;
        ofFloat.addUpdateListener(new cv1(this, (byte) 12));
        this.e.setInterpolator(m93.h);
        this.e.setDuration(320L);
        this.e.addListener(new a8((byte) 18, this, z));
        this.e.start();
    }

    public int getCurrentHeight() {
        return (int) (getMeasuredHeight() * this.b);
    }

    @Override
    public final boolean isShown() {
        return this.c;
    }

    public void setShown(float f) {
        this.b = f;
        y5d y5dVar = this.a;
        if (y5dVar != null) {
            y5dVar.setPivotX(y5dVar.getWidth() / 2.0f);
            this.a.setPivotY(0.0f);
            this.a.setScaleX(cn.V1(0.8f, 1.0f, f));
            this.a.setScaleY(cn.V1(0.8f, 1.0f, f));
        }
        setAlpha(f);
        invalidate();
    }

    public void setTabs(y5d y5dVar) {
        this.a = y5dVar;
        addView(y5dVar, mgf.c(-1.0f, -1));
    }
}
