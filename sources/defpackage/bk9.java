package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class bk9 extends sn9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final hk9 e;

    public bk9(hk9 hk9Var) {
        this.e = hk9Var;
    }

    public static ValueAnimator c(float f, float f2, lx2 lx2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new v79(lx2Var, (byte) 11));
        duration.addListener(new t79(runnable, (byte) 5));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        hk9 hk9Var = this.e;
        zi2 zi2Var = hk9Var.d0;
        boolean z2 = false;
        if (zi2Var.K0() != 0) {
            z = true;
        } else {
            z = false;
        }
        float f2 = 0.0f;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f3 = hk9Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new lx2(this) {
                public final bk9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    bk9 bk9Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            hk9 hk9Var2 = bk9Var.e;
                            Paint paint = hk9Var2.h;
                            float floatValue = f4.floatValue();
                            hk9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            hk9Var2.invalidate();
                            return;
                        default:
                            hk9 hk9Var3 = bk9Var.e;
                            Paint paint2 = hk9Var3.n;
                            float floatValue2 = f4.floatValue();
                            hk9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            hk9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final bk9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    bk9 bk9Var = this.b;
                    switch (b) {
                        case 0:
                            bk9Var.c = null;
                            return;
                        default:
                            bk9Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (zi2Var.M0() != hk9Var.e0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = hk9Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new lx2(this) {
                public final bk9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    bk9 bk9Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            hk9 hk9Var2 = bk9Var.e;
                            Paint paint = hk9Var2.h;
                            float floatValue = f42.floatValue();
                            hk9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            hk9Var2.invalidate();
                            return;
                        default:
                            hk9 hk9Var3 = bk9Var.e;
                            Paint paint2 = hk9Var3.n;
                            float floatValue2 = f42.floatValue();
                            hk9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            hk9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final bk9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    bk9 bk9Var = this.b;
                    switch (b) {
                        case 0:
                            bk9Var.c = null;
                            return;
                        default:
                            bk9Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
