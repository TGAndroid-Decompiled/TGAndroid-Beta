package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public abstract class dh2 extends FrameLayout {
    public o3d a;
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
        ofFloat.addUpdateListener(new h12(this, (byte) 11));
        this.e.setInterpolator(i83.h);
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
        o3d o3dVar = this.a;
        if (o3dVar != null) {
            o3dVar.setPivotX(o3dVar.getWidth() / 2.0f);
            this.a.setPivotY(0.0f);
            this.a.setScaleX(cm.U1(0.8f, 1.0f, f));
            this.a.setScaleY(cm.U1(0.8f, 1.0f, f));
        }
        setAlpha(f);
        invalidate();
    }

    public void setTabs(o3d o3dVar) {
        this.a = o3dVar;
        addView(o3dVar, zdf.c(-1.0f, -1));
    }
}
