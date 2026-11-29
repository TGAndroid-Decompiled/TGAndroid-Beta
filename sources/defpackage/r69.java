package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class r69 extends na9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final x69 e;

    public r69(x69 x69Var) {
        this.e = x69Var;
    }

    public static ValueAnimator c(float f, float f2, uu2 uu2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new o69(uu2Var, (byte) 1));
        duration.addListener(new t88(runnable, (byte) 28));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        x69 x69Var = this.e;
        ug2 ug2Var = x69Var.a0;
        boolean z2 = false;
        if (ug2Var.K0() != 0) {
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
            float f3 = x69Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new uu2(this) {
                public final r69 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    r69 r69Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            x69 x69Var2 = r69Var.e;
                            Paint paint = x69Var2.h;
                            float floatValue = f4.floatValue();
                            x69Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            x69Var2.invalidate();
                            return;
                        default:
                            x69 x69Var3 = r69Var.e;
                            Paint paint2 = x69Var3.n;
                            float floatValue2 = f4.floatValue();
                            x69Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            x69Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final r69 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    r69 r69Var = this.b;
                    switch (b) {
                        case 0:
                            r69Var.c = null;
                            return;
                        default:
                            r69Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (ug2Var.M0() != x69Var.b0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = x69Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new uu2(this) {
                public final r69 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    r69 r69Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            x69 x69Var2 = r69Var.e;
                            Paint paint = x69Var2.h;
                            float floatValue = f42.floatValue();
                            x69Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            x69Var2.invalidate();
                            return;
                        default:
                            x69 x69Var3 = r69Var.e;
                            Paint paint2 = x69Var3.n;
                            float floatValue2 = f42.floatValue();
                            x69Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            x69Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final r69 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    r69 r69Var = this.b;
                    switch (b) {
                        case 0:
                            r69Var.c = null;
                            return;
                        default:
                            r69Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
