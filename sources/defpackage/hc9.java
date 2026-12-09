package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class hc9 extends yf9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final nc9 e;

    public hc9(nc9 nc9Var) {
        this.e = nc9Var;
    }

    public static ValueAnimator c(float f, float f2, vv2 vv2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new f09(vv2Var, (byte) 11));
        duration.addListener(new h39(runnable, (byte) 4));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        nc9 nc9Var = this.e;
        nh2 nh2Var = nc9Var.a0;
        boolean z2 = false;
        if (nh2Var.K0() != 0) {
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
            float f3 = nc9Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new vv2(this) {
                public final hc9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    hc9 hc9Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            nc9 nc9Var2 = hc9Var.e;
                            Paint paint = nc9Var2.h;
                            float floatValue = f4.floatValue();
                            nc9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            nc9Var2.invalidate();
                            return;
                        default:
                            nc9 nc9Var3 = hc9Var.e;
                            Paint paint2 = nc9Var3.n;
                            float floatValue2 = f4.floatValue();
                            nc9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            nc9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final hc9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    hc9 hc9Var = this.b;
                    switch (b) {
                        case 0:
                            hc9Var.c = null;
                            return;
                        default:
                            hc9Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (nh2Var.M0() != nc9Var.b0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = nc9Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new vv2(this) {
                public final hc9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    hc9 hc9Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            nc9 nc9Var2 = hc9Var.e;
                            Paint paint = nc9Var2.h;
                            float floatValue = f42.floatValue();
                            nc9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            nc9Var2.invalidate();
                            return;
                        default:
                            nc9 nc9Var3 = hc9Var.e;
                            Paint paint2 = nc9Var3.n;
                            float floatValue2 = f42.floatValue();
                            nc9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            nc9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final hc9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    hc9 hc9Var = this.b;
                    switch (b) {
                        case 0:
                            hc9Var.c = null;
                            return;
                        default:
                            hc9Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
