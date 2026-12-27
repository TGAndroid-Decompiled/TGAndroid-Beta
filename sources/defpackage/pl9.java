package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class pl9 extends fp9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final vl9 e;

    public pl9(vl9 vl9Var) {
        this.e = vl9Var;
    }

    public static ValueAnimator c(float f, float f2, gy2 gy2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new d79(gy2Var, (byte) 13));
        duration.addListener(new e59(runnable, (byte) 7));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        vl9 vl9Var = this.e;
        uj2 uj2Var = vl9Var.d0;
        boolean z2 = false;
        if (uj2Var.K0() != 0) {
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
            float f3 = vl9Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new gy2(this) {
                public final pl9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    pl9 pl9Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            vl9 vl9Var2 = pl9Var.e;
                            Paint paint = vl9Var2.h;
                            float floatValue = f4.floatValue();
                            vl9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            vl9Var2.invalidate();
                            return;
                        default:
                            vl9 vl9Var3 = pl9Var.e;
                            Paint paint2 = vl9Var3.n;
                            float floatValue2 = f4.floatValue();
                            vl9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            vl9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final pl9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    pl9 pl9Var = this.b;
                    switch (b) {
                        case 0:
                            pl9Var.c = null;
                            return;
                        default:
                            pl9Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (uj2Var.M0() != vl9Var.e0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = vl9Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new gy2(this) {
                public final pl9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    pl9 pl9Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            vl9 vl9Var2 = pl9Var.e;
                            Paint paint = vl9Var2.h;
                            float floatValue = f42.floatValue();
                            vl9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            vl9Var2.invalidate();
                            return;
                        default:
                            vl9 vl9Var3 = pl9Var.e;
                            Paint paint2 = vl9Var3.n;
                            float floatValue2 = f42.floatValue();
                            vl9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            vl9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final pl9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    pl9 pl9Var = this.b;
                    switch (b) {
                        case 0:
                            pl9Var.c = null;
                            return;
                        default:
                            pl9Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
