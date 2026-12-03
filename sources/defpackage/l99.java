package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class l99 extends fd9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final s99 e;

    public l99(s99 s99Var) {
        this.e = s99Var;
    }

    public static ValueAnimator c(float f, float f2, mv2 mv2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new p89(mv2Var, (byte) 3));
        duration.addListener(new kb8(runnable, (byte) 28));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        s99 s99Var = this.e;
        fh2 fh2Var = s99Var.a0;
        boolean z2 = false;
        if (fh2Var.K0() != 0) {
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
            float f3 = s99Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new mv2(this) {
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
                            s99 s99Var2 = l99Var.e;
                            Paint paint = s99Var2.h;
                            float floatValue = f4.floatValue();
                            s99Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            s99Var2.invalidate();
                            return;
                        default:
                            s99 s99Var3 = l99Var.e;
                            Paint paint2 = s99Var3.n;
                            float floatValue2 = f4.floatValue();
                            s99Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            s99Var3.invalidate();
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
        if (fh2Var.M0() != s99Var.b0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = s99Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new mv2(this) {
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
                            s99 s99Var2 = l99Var.e;
                            Paint paint = s99Var2.h;
                            float floatValue = f42.floatValue();
                            s99Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            s99Var2.invalidate();
                            return;
                        default:
                            s99 s99Var3 = l99Var.e;
                            Paint paint2 = s99Var3.n;
                            float floatValue2 = f42.floatValue();
                            s99Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            s99Var3.invalidate();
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
