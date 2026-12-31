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
public final class i5b extends d79 implements tue {
    public float H;
    public float I;
    public ValueAnimator J;
    public ValueAnimator K;
    public final l5b L;
    public int r;
    public float s;
    public ValueAnimator w;
    public boolean x;
    public long y;

    public i5b(l5b l5bVar, Context context) {
        super(context);
        int u0;
        wue wueVar = l5bVar.r2;
        this.L = l5bVar;
        this.x = false;
        this.H = 1.0f;
        if (l5bVar.H3) {
            u0 = en2.p(ave.u0(ave.Fl, wueVar), 102);
        } else {
            u0 = ave.u0(ave.yf, wueVar);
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
            ofFloat.addUpdateListener(new f5b(this, (byte) 2));
            this.K.addListener(new h5b(this, (byte) 0));
            this.K.setDuration(320L);
            this.K.setInterpolator(t43.h);
            this.K.start();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        if (isPressed()) {
            float f = this.I;
            if (f != 1.0f) {
                this.I = Utilities.i(((1000.0f / pm.r) / 100.0f) + f, 1.0f, 0.0f);
                invalidate();
                this.L.invalidate();
            }
        }
        float A = of4.A(1.0f, this.I, 0.15f, 0.85f) * this.H;
        int i = (A > 1.0f ? 1 : (A == 1.0f ? 0 : -1));
        if (i != 0) {
            canvas.save();
            canvas.scale(A, A, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        }
        super.draw(canvas);
        if (i != 0) {
            canvas.restore();
        }
    }

    public final void j() {
        if (System.currentTimeMillis() - this.y > 250) {
            this.y = System.currentTimeMillis();
            a79 animatedDrawable = getAnimatedDrawable();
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
                ofFloat.addUpdateListener(new f5b(this, (byte) 1));
                this.w.addListener(new h5b(this, (byte) 1));
                this.w.setDuration(350L);
                this.w.setInterpolator(t43.h);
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
        l5b l5bVar = this.L;
        wue wueVar = l5bVar.r2;
        if (l5bVar.H3) {
            k(en2.p(ave.u0(ave.Fl, wueVar), (int) (pm.V1(0.4f, 0.8f, f) * 255.0f)));
        } else {
            k(en2.f(this.s, ave.u0(ave.yf, wueVar), ave.u0(ave.Af, wueVar)));
        }
        invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        super.onMeasure(qp8.g(4.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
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
                    ofFloat.addUpdateListener(new f5b(this, (byte) 0));
                    this.J.addListener(new h5b(this, (byte) 2));
                    c50.p(3.0f, this.J);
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
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
