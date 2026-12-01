package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class s89 extends oc9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final y89 e;

    public s89(y89 y89Var) {
        this.e = y89Var;
    }

    public static ValueAnimator c(float f, float f2, su2 su2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new w79(su2Var, (byte) 3));
        duration.addListener(new ta8(runnable, (byte) 28));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        y89 y89Var = this.e;
        rg2 rg2Var = y89Var.a0;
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
            float f3 = y89Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new su2(this) {
                public final s89 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    s89 s89Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            y89 y89Var2 = s89Var.e;
                            Paint paint = y89Var2.h;
                            float floatValue = f4.floatValue();
                            y89Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            y89Var2.invalidate();
                            return;
                        default:
                            y89 y89Var3 = s89Var.e;
                            Paint paint2 = y89Var3.n;
                            float floatValue2 = f4.floatValue();
                            y89Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            y89Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final s89 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    s89 s89Var = this.b;
                    switch (b) {
                        case 0:
                            s89Var.c = null;
                            return;
                        default:
                            s89Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (rg2Var.M0() != y89Var.b0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = y89Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new su2(this) {
                public final s89 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    s89 s89Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            y89 y89Var2 = s89Var.e;
                            Paint paint = y89Var2.h;
                            float floatValue = f42.floatValue();
                            y89Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            y89Var2.invalidate();
                            return;
                        default:
                            y89 y89Var3 = s89Var.e;
                            Paint paint2 = y89Var3.n;
                            float floatValue2 = f42.floatValue();
                            y89Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            y89Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final s89 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    s89 s89Var = this.b;
                    switch (b) {
                        case 0:
                            s89Var.c = null;
                            return;
                        default:
                            s89Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
