package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class p79 extends kb9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final w79 e;

    public p79(w79 w79Var) {
        this.e = w79Var;
    }

    public static ValueAnimator c(float f, float f2, yt2 yt2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new p18(yt2Var, (byte) 29));
        duration.addListener(new sb8(runnable, (byte) 26));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        w79 w79Var = this.e;
        yf2 yf2Var = w79Var.a0;
        boolean z2 = false;
        if (yf2Var.K0() != 0) {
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
            float f3 = w79Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new yt2(this) {
                public final p79 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    p79 p79Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            w79 w79Var2 = p79Var.e;
                            Paint paint = w79Var2.h;
                            float floatValue = f4.floatValue();
                            w79Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            w79Var2.invalidate();
                            return;
                        default:
                            w79 w79Var3 = p79Var.e;
                            Paint paint2 = w79Var3.n;
                            float floatValue2 = f4.floatValue();
                            w79Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            w79Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final p79 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    p79 p79Var = this.b;
                    switch (b) {
                        case 0:
                            p79Var.c = null;
                            return;
                        default:
                            p79Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (yf2Var.M0() != w79Var.b0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = w79Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new yt2(this) {
                public final p79 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    p79 p79Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            w79 w79Var2 = p79Var.e;
                            Paint paint = w79Var2.h;
                            float floatValue = f42.floatValue();
                            w79Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            w79Var2.invalidate();
                            return;
                        default:
                            w79 w79Var3 = p79Var.e;
                            Paint paint2 = w79Var3.n;
                            float floatValue2 = f42.floatValue();
                            w79Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            w79Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final p79 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    p79 p79Var = this.b;
                    switch (b) {
                        case 0:
                            p79Var.c = null;
                            return;
                        default:
                            p79Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
