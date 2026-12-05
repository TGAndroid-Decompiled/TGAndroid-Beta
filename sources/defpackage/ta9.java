package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class ta9 extends ke9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final za9 e;

    public ta9(za9 za9Var) {
        this.e = za9Var;
    }

    public static ValueAnimator c(float f, float f2, lv2 lv2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new e49(lv2Var, (byte) 7));
        duration.addListener(new x49(runnable, (byte) 2));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        za9 za9Var = this.e;
        eh2 eh2Var = za9Var.a0;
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
            float f3 = za9Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new lv2(this) {
                public final ta9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    ta9 ta9Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            za9 za9Var2 = ta9Var.e;
                            Paint paint = za9Var2.h;
                            float floatValue = f4.floatValue();
                            za9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            za9Var2.invalidate();
                            return;
                        default:
                            za9 za9Var3 = ta9Var.e;
                            Paint paint2 = za9Var3.n;
                            float floatValue2 = f4.floatValue();
                            za9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            za9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final ta9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    ta9 ta9Var = this.b;
                    switch (b) {
                        case 0:
                            ta9Var.c = null;
                            return;
                        default:
                            ta9Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (eh2Var.M0() != za9Var.b0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = za9Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new lv2(this) {
                public final ta9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    ta9 ta9Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            za9 za9Var2 = ta9Var.e;
                            Paint paint = za9Var2.h;
                            float floatValue = f42.floatValue();
                            za9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            za9Var2.invalidate();
                            return;
                        default:
                            za9 za9Var3 = ta9Var.e;
                            Paint paint2 = za9Var3.n;
                            float floatValue2 = f42.floatValue();
                            za9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            za9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final ta9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    ta9 ta9Var = this.b;
                    switch (b) {
                        case 0:
                            ta9Var.c = null;
                            return;
                        default:
                            ta9Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
