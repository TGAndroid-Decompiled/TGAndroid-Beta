package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class vl9 extends lp9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final bm9 e;

    public vl9(bm9 bm9Var) {
        this.e = bm9Var;
    }

    public static ValueAnimator c(float f, float f2, oy2 oy2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new f99(oy2Var, (byte) 12));
        duration.addListener(new j59(runnable, (byte) 7));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        bm9 bm9Var = this.e;
        dk2 dk2Var = bm9Var.d0;
        boolean z2 = false;
        if (dk2Var.K0() != 0) {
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
            float f3 = bm9Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new oy2(this) {
                public final vl9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    vl9 vl9Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            bm9 bm9Var2 = vl9Var.e;
                            Paint paint = bm9Var2.h;
                            float floatValue = f4.floatValue();
                            bm9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            bm9Var2.invalidate();
                            return;
                        default:
                            bm9 bm9Var3 = vl9Var.e;
                            Paint paint2 = bm9Var3.n;
                            float floatValue2 = f4.floatValue();
                            bm9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            bm9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final vl9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    vl9 vl9Var = this.b;
                    switch (b) {
                        case 0:
                            vl9Var.c = null;
                            return;
                        default:
                            vl9Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (dk2Var.M0() != bm9Var.e0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = bm9Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new oy2(this) {
                public final vl9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    vl9 vl9Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            bm9 bm9Var2 = vl9Var.e;
                            Paint paint = bm9Var2.h;
                            float floatValue = f42.floatValue();
                            bm9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            bm9Var2.invalidate();
                            return;
                        default:
                            bm9 bm9Var3 = vl9Var.e;
                            Paint paint2 = bm9Var3.n;
                            float floatValue2 = f42.floatValue();
                            bm9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            bm9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final vl9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    vl9 vl9Var = this.b;
                    switch (b) {
                        case 0:
                            vl9Var.c = null;
                            return;
                        default:
                            vl9Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
