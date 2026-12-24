package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.animation.Interpolator;
public final class io {
    public View a;
    public final Runnable b;
    public float c;
    public float d;
    public boolean e;
    public short f;
    public long g;
    public final Interpolator h;
    public boolean i;
    public long j;
    public float k;

    public io(float f, View view, long j, long j2, Interpolator interpolator) {
        this.f = (short) 0;
        this.g = 200L;
        m93 m93Var = m93.f;
        this.a = view;
        this.d = f;
        this.c = f;
        this.f = (int) j;
        this.g = j2;
        this.h = interpolator;
        this.e = false;
    }

    public final void a(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        f(true, f);
    }

    public final float b() {
        if (!this.i) {
            return 0.0f;
        }
        return qhf.a(((float) ((SystemClock.elapsedRealtime() - this.j) - this.f)) / ((float) this.g), 0.0f, 1.0f);
    }

    public final float c() {
        if (this.i) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            float a = qhf.a(((float) ((elapsedRealtime - this.j) - this.f)) / ((float) this.g), 0.0f, 1.0f);
            if (elapsedRealtime - this.j >= this.f) {
                float f = this.k;
                float f2 = this.d;
                Interpolator interpolator = this.h;
                if (interpolator == null) {
                    this.c = cn.V1(f, f2, a);
                } else {
                    this.c = cn.V1(f, f2, interpolator.getInterpolation(a));
                }
            }
            if (a >= 1.0f) {
                this.i = false;
            } else {
                View view = this.a;
                if (view != null) {
                    view.invalidate();
                }
                Runnable runnable = this.b;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
        return this.c;
    }

    public final float d(float f) {
        return f(false, f);
    }

    public final float e(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        return f(false, f);
    }

    public final float f(boolean z, float f) {
        if (!z && this.g > 0 && !this.e) {
            if (Math.abs(this.d - f) > 1.0E-4f) {
                this.i = true;
                this.d = f;
                this.k = this.c;
                this.j = SystemClock.elapsedRealtime();
            }
        } else {
            this.d = f;
            this.c = f;
            this.i = false;
            this.e = false;
        }
        return c();
    }

    public final float g(boolean z, boolean z2) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        return f(z2, f);
    }

    public io(long j, long j2, m93 m93Var) {
        this.f = (short) 0;
        this.g = 200L;
        m93 m93Var2 = m93.f;
        this.a = null;
        this.f = (int) j;
        this.g = j2;
        this.h = m93Var;
        this.e = true;
    }

    public io(View view) {
        this.f = (short) 0;
        this.g = 200L;
        this.h = m93.f;
        this.a = view;
        this.e = true;
    }

    public io(long j, View view, Interpolator interpolator) {
        this.f = (short) 0;
        this.g = 200L;
        m93 m93Var = m93.f;
        this.a = view;
        this.g = j;
        this.h = interpolator;
        this.e = true;
    }

    public io(View view, long j, long j2, Interpolator interpolator) {
        this.f = (short) 0;
        this.g = 200L;
        m93 m93Var = m93.f;
        this.a = view;
        this.f = (int) j;
        this.g = j2;
        this.h = interpolator;
        this.e = true;
    }

    public io(Runnable runnable) {
        this.f = (short) 0;
        this.g = 200L;
        this.h = m93.f;
        this.b = runnable;
        this.e = true;
    }

    public io(Runnable runnable, long j, m93 m93Var) {
        this.f = (short) 0;
        this.g = 200L;
        m93 m93Var2 = m93.f;
        this.b = runnable;
        this.g = j;
        this.h = m93Var;
        this.e = true;
    }

    public io(Runnable runnable, long j, m93 m93Var, int i) {
        this.f = (short) 0;
        this.g = 200L;
        m93 m93Var2 = m93.f;
        this.b = runnable;
        this.f = (short) 0;
        this.g = j;
        this.h = m93Var;
        this.e = true;
    }

    public io(long j, Interpolator interpolator) {
        this.f = (short) 0;
        this.g = 200L;
        m93 m93Var = m93.f;
        this.a = null;
        this.g = j;
        this.h = interpolator;
        this.e = true;
    }

    public io(float f, Runnable runnable, long j, long j2, m93 m93Var) {
        this.f = (short) 0;
        this.g = 200L;
        m93 m93Var2 = m93.f;
        this.b = runnable;
        this.d = f;
        this.c = f;
        this.f = (int) j;
        this.g = j2;
        this.h = m93Var;
        this.e = false;
    }
}
