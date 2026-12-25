package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
public final class flb extends yi9 implements w6c {
    public float H;
    public float I;
    public ValueAnimator J;
    public ValueAnimator K;
    public final jlb L;
    public int r;
    public float s;
    public ValueAnimator w;
    public boolean x;
    public long y;

    public flb(jlb jlbVar, Context context) {
        super(context);
        int u0;
        z6c z6cVar = jlbVar.r2;
        this.L = jlbVar;
        this.x = false;
        this.H = 1.0f;
        if (jlbVar.H3) {
            u0 = mr2.p(d7c.u0(d7c.Fl, z6cVar), 102);
        } else {
            u0 = d7c.u0(d7c.yf, z6cVar);
        }
        k(u0);
        setScaleType(ImageView.ScaleType.CENTER);
        setLayerNum(null);
    }

    @Override
    public final void c() {
        this.x = true;
        if (this.H < 1.0f) {
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.K = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new clb(this, (byte) 2));
            this.K.addListener(new elb(this, (byte) 0));
            this.K.setDuration(320L);
            this.K.setInterpolator(k93.h);
            this.K.start();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        if (isPressed()) {
            float f = this.I;
            if (f != 1.0f) {
                this.I = Utilities.i(((1000.0f / cn.r) / 100.0f) + f, 1.0f, 0.0f);
                invalidate();
                this.L.invalidate();
            }
        }
        float z = pl4.z(1.0f, this.I, 0.15f, 0.85f) * this.H;
        int i = (z > 1.0f ? 1 : (z == 1.0f ? 0 : -1));
        if (i != 0) {
            canvas.save();
            canvas.scale(z, z, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        }
        super.draw(canvas);
        if (i != 0) {
            canvas.restore();
        }
    }

    public final void j() {
        if (System.currentTimeMillis() - this.y > 250) {
            this.y = System.currentTimeMillis();
            vi9 animatedDrawable = getAnimatedDrawable();
            if (animatedDrawable == null && getImageReceiver() != null) {
                animatedDrawable = getImageReceiver().x();
            }
            if (animatedDrawable != null) {
                animatedDrawable.stop();
                animatedDrawable.I(0);
                animatedDrawable.D(true);
            } else if (animatedDrawable == null) {
                setProgress(0.0f);
                d();
            }
        }
    }

    public final void k(int i) {
        if (this.r != i) {
            this.r = i;
            setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
    }

    public final void l(boolean z, boolean z2) {
        if (Math.abs(this.s - (z ? 1.0f : 0.0f)) > 0.01f) {
            ValueAnimator valueAnimator = this.w;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.w = null;
            }
            float f = 0.0f;
            if (z2) {
                float f2 = this.s;
                if (z) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.w = ofFloat;
                ofFloat.addUpdateListener(new clb(this, (byte) 1));
                this.w.addListener(new elb(this, (byte) 1));
                this.w.setDuration(350L);
                this.w.setInterpolator(k93.h);
                this.w.start();
                return;
            }
            if (z) {
                f = 1.0f;
            }
            m(f);
        }
    }

    public final void m(float f) {
        this.s = f;
        jlb jlbVar = this.L;
        z6c z6cVar = jlbVar.r2;
        if (jlbVar.H3) {
            k(mr2.p(d7c.u0(d7c.Fl, z6cVar), (int) (cn.V1(0.4f, 0.8f, f) * 255.0f)));
        } else {
            k(mr2.f(this.s, d7c.u0(d7c.yf, z6cVar), d7c.u0(d7c.Af, z6cVar)));
        }
        invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        super.onMeasure(k09.g(4.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override
    public final void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            this.L.invalidate();
            if (z && (valueAnimator = this.J) != null) {
                valueAnimator.removeAllListeners();
                this.J.cancel();
            }
            if (!z) {
                float f = this.I;
                if (f != 0.0f) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                    this.J = ofFloat;
                    ofFloat.addUpdateListener(new clb(this, (byte) 0));
                    this.J.addListener(new elb(this, (byte) 2));
                    y50.p(3.0f, this.J);
                    this.J.setDuration(350L);
                    this.J.start();
                }
            }
        }
    }

    @Override
    public final void updateColors() {
        try {
            if (this.w == null) {
                m(this.s);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
