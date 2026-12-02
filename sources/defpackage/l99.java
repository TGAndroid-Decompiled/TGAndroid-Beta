package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class l99 extends fd9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final r99 e;

    public l99(r99 r99Var) {
        this.e = r99Var;
    }

    public static ValueAnimator c(float f, float f2, lv2 lv2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new p89(lv2Var, (byte) 3));
        duration.addListener(new kb8(runnable, (byte) 28));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        r99 r99Var = this.e;
        eh2 eh2Var = r99Var.a0;
        boolean z2 = false;
        if (eh2Var.K0() != 0) {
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
            float f3 = r99Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new lv2(this) {
                public final l99 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    l99 l99Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            r99 r99Var2 = l99Var.e;
                            Paint paint = r99Var2.h;
                            float floatValue = f4.floatValue();
                            r99Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            r99Var2.invalidate();
                            return;
                        default:
                            r99 r99Var3 = l99Var.e;
                            Paint paint2 = r99Var3.n;
                            float floatValue2 = f4.floatValue();
                            r99Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            r99Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final l99 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    l99 l99Var = this.b;
                    switch (b) {
                        case 0:
                            l99Var.c = null;
                            return;
                        default:
                            l99Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (eh2Var.M0() != r99Var.b0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = r99Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new lv2(this) {
                public final l99 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    l99 l99Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            r99 r99Var2 = l99Var.e;
                            Paint paint = r99Var2.h;
                            float floatValue = f42.floatValue();
                            r99Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            r99Var2.invalidate();
                            return;
                        default:
                            r99 r99Var3 = l99Var.e;
                            Paint paint2 = r99Var3.n;
                            float floatValue2 = f42.floatValue();
                            r99Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            r99Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final l99 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    l99 l99Var = this.b;
                    switch (b) {
                        case 0:
                            l99Var.c = null;
                            return;
                        default:
                            l99Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
