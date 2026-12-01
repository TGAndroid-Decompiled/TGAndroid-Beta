package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class p89 extends lc9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final w89 e;

    public p89(w89 w89Var) {
        this.e = w89Var;
    }

    public static ValueAnimator c(float f, float f2, su2 su2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new t79(su2Var, (byte) 3));
        duration.addListener(new qa8(runnable, (byte) 28));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        w89 w89Var = this.e;
        rg2 rg2Var = w89Var.a0;
        boolean z2 = false;
        if (rg2Var.K0() != 0) {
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
            float f3 = w89Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new su2(this) {
                public final p89 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    p89 p89Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            w89 w89Var2 = p89Var.e;
                            Paint paint = w89Var2.h;
                            float floatValue = f4.floatValue();
                            w89Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            w89Var2.invalidate();
                            return;
                        default:
                            w89 w89Var3 = p89Var.e;
                            Paint paint2 = w89Var3.n;
                            float floatValue2 = f4.floatValue();
                            w89Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            w89Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final p89 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    p89 p89Var = this.b;
                    switch (b) {
                        case 0:
                            p89Var.c = null;
                            return;
                        default:
                            p89Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (rg2Var.M0() != w89Var.b0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = w89Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new su2(this) {
                public final p89 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    p89 p89Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            w89 w89Var2 = p89Var.e;
                            Paint paint = w89Var2.h;
                            float floatValue = f42.floatValue();
                            w89Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            w89Var2.invalidate();
                            return;
                        default:
                            w89 w89Var3 = p89Var.e;
                            Paint paint2 = w89Var3.n;
                            float floatValue2 = f42.floatValue();
                            w89Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            w89Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final p89 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    p89 p89Var = this.b;
                    switch (b) {
                        case 0:
                            p89Var.c = null;
                            return;
                        default:
                            p89Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
