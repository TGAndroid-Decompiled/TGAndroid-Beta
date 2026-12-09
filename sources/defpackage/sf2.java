package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public abstract class sf2 extends FrameLayout {
    public lrc a;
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
        ofFloat.addUpdateListener(new eq1(this, (byte) 12));
        this.e.setInterpolator(t63.h);
        this.e.setDuration(320L);
        this.e.addListener(new a8((byte) 19, this, z));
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
        lrc lrcVar = this.a;
        if (lrcVar != null) {
            lrcVar.setPivotX(lrcVar.getWidth() / 2.0f);
            this.a.setPivotY(0.0f);
            this.a.setScaleX(bm.U1(0.8f, 1.0f, f));
            this.a.setScaleY(bm.U1(0.8f, 1.0f, f));
        }
        setAlpha(f);
        invalidate();
    }

    public void setTabs(lrc lrcVar) {
        this.a = lrcVar;
        addView(lrcVar, k1f.c(-1.0f, -1));
    }
}
