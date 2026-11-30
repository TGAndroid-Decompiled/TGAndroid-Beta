package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class j69 extends da9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final q69 e;

    public j69(q69 q69Var) {
        this.e = q69Var;
    }

    public static ValueAnimator c(float f, float f2, yt2 yt2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new i08(yt2Var, (byte) 29));
        duration.addListener(new la8(runnable, (byte) 26));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        q69 q69Var = this.e;
        xf2 xf2Var = q69Var.a0;
        boolean z2 = false;
        if (xf2Var.K0() != 0) {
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
            float f3 = q69Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new yt2(this) {
                public final j69 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    j69 j69Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            q69 q69Var2 = j69Var.e;
                            Paint paint = q69Var2.h;
                            float floatValue = f4.floatValue();
                            q69Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            q69Var2.invalidate();
                            return;
                        default:
                            q69 q69Var3 = j69Var.e;
                            Paint paint2 = q69Var3.n;
                            float floatValue2 = f4.floatValue();
                            q69Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            q69Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final j69 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    j69 j69Var = this.b;
                    switch (b) {
                        case 0:
                            j69Var.c = null;
                            return;
                        default:
                            j69Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (xf2Var.M0() != q69Var.b0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = q69Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new yt2(this) {
                public final j69 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    j69 j69Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            q69 q69Var2 = j69Var.e;
                            Paint paint = q69Var2.h;
                            float floatValue = f42.floatValue();
                            q69Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            q69Var2.invalidate();
                            return;
                        default:
                            q69 q69Var3 = j69Var.e;
                            Paint paint2 = q69Var3.n;
                            float floatValue2 = f42.floatValue();
                            q69Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            q69Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final j69 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    j69 j69Var = this.b;
                    switch (b) {
                        case 0:
                            j69Var.c = null;
                            return;
                        default:
                            j69Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
