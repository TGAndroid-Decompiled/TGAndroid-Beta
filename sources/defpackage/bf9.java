package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class bf9 extends si9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final hf9 e;

    public bf9(hf9 hf9Var) {
        this.e = hf9Var;
    }

    public static ValueAnimator c(float f, float f2, dw2 dw2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new s39(dw2Var, (byte) 10));
        duration.addListener(new o29(runnable, (byte) 5));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        hf9 hf9Var = this.e;
        wh2 wh2Var = hf9Var.a0;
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
            float f3 = hf9Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new dw2(this) {
                public final bf9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    bf9 bf9Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            hf9 hf9Var2 = bf9Var.e;
                            Paint paint = hf9Var2.h;
                            float floatValue = f4.floatValue();
                            hf9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            hf9Var2.invalidate();
                            return;
                        default:
                            hf9 hf9Var3 = bf9Var.e;
                            Paint paint2 = hf9Var3.n;
                            float floatValue2 = f4.floatValue();
                            hf9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            hf9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final bf9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    bf9 bf9Var = this.b;
                    switch (b) {
                        case 0:
                            bf9Var.c = null;
                            return;
                        default:
                            bf9Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (wh2Var.M0() != hf9Var.b0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = hf9Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new dw2(this) {
                public final bf9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    bf9 bf9Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            hf9 hf9Var2 = bf9Var.e;
                            Paint paint = hf9Var2.h;
                            float floatValue = f42.floatValue();
                            hf9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            hf9Var2.invalidate();
                            return;
                        default:
                            hf9 hf9Var3 = bf9Var.e;
                            Paint paint2 = hf9Var3.n;
                            float floatValue2 = f42.floatValue();
                            hf9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            hf9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final bf9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    bf9 bf9Var = this.b;
                    switch (b) {
                        case 0:
                            bf9Var.c = null;
                            return;
                        default:
                            bf9Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
