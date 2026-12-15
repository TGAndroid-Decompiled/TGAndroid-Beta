package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class gd9 extends xg9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final md9 e;

    public gd9(md9 md9Var) {
        this.e = md9Var;
    }

    public static ValueAnimator c(float f, float f2, fw2 fw2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new h29(fw2Var, (byte) 10));
        duration.addListener(new c19(runnable, (byte) 5));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        md9 md9Var = this.e;
        wh2 wh2Var = md9Var.a0;
        boolean z2 = false;
        if (wh2Var.K0() != 0) {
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
            float f3 = md9Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new fw2(this) {
                public final gd9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    gd9 gd9Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            md9 md9Var2 = gd9Var.e;
                            Paint paint = md9Var2.h;
                            float floatValue = f4.floatValue();
                            md9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            md9Var2.invalidate();
                            return;
                        default:
                            md9 md9Var3 = gd9Var.e;
                            Paint paint2 = md9Var3.n;
                            float floatValue2 = f4.floatValue();
                            md9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            md9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final gd9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    gd9 gd9Var = this.b;
                    switch (b) {
                        case 0:
                            gd9Var.c = null;
                            return;
                        default:
                            gd9Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (wh2Var.M0() != md9Var.b0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = md9Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new fw2(this) {
                public final gd9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    gd9 gd9Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            md9 md9Var2 = gd9Var.e;
                            Paint paint = md9Var2.h;
                            float floatValue = f42.floatValue();
                            md9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            md9Var2.invalidate();
                            return;
                        default:
                            md9 md9Var3 = gd9Var.e;
                            Paint paint2 = md9Var3.n;
                            float floatValue2 = f42.floatValue();
                            md9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            md9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final gd9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    gd9 gd9Var = this.b;
                    switch (b) {
                        case 0:
                            gd9Var.c = null;
                            return;
                        default:
                            gd9Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
