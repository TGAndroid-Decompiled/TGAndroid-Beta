package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class he9 extends sh9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final ne9 e;

    public he9(ne9 ne9Var) {
        this.e = ne9Var;
    }

    public static ValueAnimator c(float f, float f2, pv2 pv2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new h09(pv2Var, (byte) 13));
        duration.addListener(new by8(runnable, (byte) 8));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        ne9 ne9Var = this.e;
        jh2 jh2Var = ne9Var.d0;
        boolean z2 = false;
        if (jh2Var.K0() != 0) {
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
            float f3 = ne9Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new pv2(this) {
                public final he9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    he9 he9Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            ne9 ne9Var2 = he9Var.e;
                            Paint paint = ne9Var2.h;
                            float floatValue = f4.floatValue();
                            ne9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            ne9Var2.invalidate();
                            return;
                        default:
                            ne9 ne9Var3 = he9Var.e;
                            Paint paint2 = ne9Var3.n;
                            float floatValue2 = f4.floatValue();
                            ne9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            ne9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final he9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    he9 he9Var = this.b;
                    switch (b) {
                        case 0:
                            he9Var.c = null;
                            return;
                        default:
                            he9Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (jh2Var.M0() != ne9Var.e0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = ne9Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new pv2(this) {
                public final he9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    he9 he9Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            ne9 ne9Var2 = he9Var.e;
                            Paint paint = ne9Var2.h;
                            float floatValue = f42.floatValue();
                            ne9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            ne9Var2.invalidate();
                            return;
                        default:
                            ne9 ne9Var3 = he9Var.e;
                            Paint paint2 = ne9Var3.n;
                            float floatValue2 = f42.floatValue();
                            ne9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            ne9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final he9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    he9 he9Var = this.b;
                    switch (b) {
                        case 0:
                            he9Var.c = null;
                            return;
                        default:
                            he9Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
