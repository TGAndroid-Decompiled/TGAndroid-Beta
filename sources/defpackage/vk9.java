package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class vk9 extends lo9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final bl9 e;

    public vk9(bl9 bl9Var) {
        this.e = bl9Var;
    }

    public static ValueAnimator c(float f, float f2, my2 my2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new j69(my2Var, (byte) 13));
        duration.addListener(new k49(runnable, (byte) 7));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        bl9 bl9Var = this.e;
        bk2 bk2Var = bl9Var.d0;
        boolean z2 = false;
        if (bk2Var.K0() != 0) {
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
            float f3 = bl9Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new my2(this) {
                public final vk9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    vk9 vk9Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            bl9 bl9Var2 = vk9Var.e;
                            Paint paint = bl9Var2.h;
                            float floatValue = f4.floatValue();
                            bl9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            bl9Var2.invalidate();
                            return;
                        default:
                            bl9 bl9Var3 = vk9Var.e;
                            Paint paint2 = bl9Var3.n;
                            float floatValue2 = f4.floatValue();
                            bl9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            bl9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final vk9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    vk9 vk9Var = this.b;
                    switch (b) {
                        case 0:
                            vk9Var.c = null;
                            return;
                        default:
                            vk9Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (bk2Var.M0() != bl9Var.e0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = bl9Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new my2(this) {
                public final vk9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    vk9 vk9Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            bl9 bl9Var2 = vk9Var.e;
                            Paint paint = bl9Var2.h;
                            float floatValue = f42.floatValue();
                            bl9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            bl9Var2.invalidate();
                            return;
                        default:
                            bl9 bl9Var3 = vk9Var.e;
                            Paint paint2 = bl9Var3.n;
                            float floatValue2 = f42.floatValue();
                            bl9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            bl9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final vk9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    vk9 vk9Var = this.b;
                    switch (b) {
                        case 0:
                            vk9Var.c = null;
                            return;
                        default:
                            vk9Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
