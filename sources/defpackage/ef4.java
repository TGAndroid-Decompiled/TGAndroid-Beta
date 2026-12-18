package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
public final class ef4 {
    public final byte a;
    public final df4 b;
    public Interpolator c;
    public long d;
    public byte e;
    public float f;
    public float g;
    public boolean h;
    public ValueAnimator i;

    public ef4(int i, df4 df4Var, Interpolator interpolator, long j, float f) {
        this.a = i;
        this.b = df4Var;
        this.c = interpolator;
        this.d = j;
        this.f = f;
    }

    public final void a(float f) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (this.h) {
                b();
            }
            float f2 = this.f;
            int i = (f2 > f ? 1 : (f2 == f ? 0 : -1));
            byte b = this.a;
            df4 df4Var = this.b;
            if (i == 0) {
                df4Var.z0(f2, b);
                return;
            }
            if (!this.h) {
                this.h = true;
            }
            float f3 = f - f2;
            long j = this.d;
            if (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled()) {
                j = 0;
            }
            if (j <= 0) {
                d(f, 1.0f);
                if (this.h) {
                    this.h = false;
                }
                df4Var.z0(f, b);
                return;
            }
            this.g = f;
            DecelerateInterpolator decelerateInterpolator = wo.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.i = ofFloat;
            ofFloat.setDuration(j);
            this.i.setInterpolator(this.c);
            this.i.addUpdateListener(new m02(this, f2, f3, (byte) 3));
            this.i.addListener(new cf4(this, f2, f3, (byte) 0));
            long j2 = this.e;
            if (j2 != 0) {
                this.i.setStartDelay(j2);
            }
            try {
                this.i.start();
                return;
            } catch (Throwable th) {
                Log.e("tgx", "Cannot start animation", th);
                c(f);
                return;
            }
        }
        wd5.i();
    }

    public final boolean b() {
        if (this.h) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                if (this.h) {
                    this.h = false;
                }
                ValueAnimator valueAnimator = this.i;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.i = null;
                    return true;
                }
                return true;
            }
            wd5.i();
        }
        return false;
    }

    public final void c(float f) {
        boolean b = b();
        if (!d(f, 1.0f) && !b) {
            return;
        }
        this.b.z0(f, this.a);
    }

    public final boolean d(float f, float f2) {
        if (this.f != f) {
            this.f = f;
            this.b.L(this.a, f, f2, this);
            return true;
        }
        return false;
    }

    public ef4(int i, df4 df4Var, Interpolator interpolator, long j) {
        this.a = i;
        this.b = df4Var;
        this.c = interpolator;
        this.d = j;
    }
}
