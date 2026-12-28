package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class pc9 extends ag9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final vc9 e;

    public pc9(vc9 vc9Var) {
        this.e = vc9Var;
    }

    public static ValueAnimator c(float f, float f2, ov2 ov2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new py8(ov2Var, (byte) 13));
        duration.addListener(new kw8(runnable, (byte) 8));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        vc9 vc9Var = this.e;
        ih2 ih2Var = vc9Var.d0;
        boolean z2 = false;
        if (ih2Var.K0() != 0) {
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
            float f3 = vc9Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new ov2(this) {
                public final pc9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    pc9 pc9Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            vc9 vc9Var2 = pc9Var.e;
                            Paint paint = vc9Var2.h;
                            float floatValue = f4.floatValue();
                            vc9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            vc9Var2.invalidate();
                            return;
                        default:
                            vc9 vc9Var3 = pc9Var.e;
                            Paint paint2 = vc9Var3.n;
                            float floatValue2 = f4.floatValue();
                            vc9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            vc9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final pc9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    pc9 pc9Var = this.b;
                    switch (b) {
                        case 0:
                            pc9Var.c = null;
                            return;
                        default:
                            pc9Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (ih2Var.M0() != vc9Var.e0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = vc9Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new ov2(this) {
                public final pc9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    pc9 pc9Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            vc9 vc9Var2 = pc9Var.e;
                            Paint paint = vc9Var2.h;
                            float floatValue = f42.floatValue();
                            vc9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            vc9Var2.invalidate();
                            return;
                        default:
                            vc9 vc9Var3 = pc9Var.e;
                            Paint paint2 = vc9Var3.n;
                            float floatValue2 = f42.floatValue();
                            vc9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            vc9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final pc9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    pc9 pc9Var = this.b;
                    switch (b) {
                        case 0:
                            pc9Var.c = null;
                            return;
                        default:
                            pc9Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
