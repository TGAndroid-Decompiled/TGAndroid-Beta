package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.RadialProgress2;
public final class ov8 extends df0 implements opa {
    public final int H;
    public RadialProgress2 I;
    public ValueAnimator J;
    public float K;
    public long L;
    public boolean M;
    public final int N;
    public final Paint O;
    public Runnable P;
    public final tv8 Q;

    public ov8(tv8 tv8Var, Context context, int i, Paint paint) {
        super(context);
        this.Q = tv8Var;
        this.H = hm.L(64.0f);
        this.L = -1L;
        this.N = i;
        this.O = paint;
        setLayerNum(tv8Var.m1);
    }

    @Override
    public final void d(Runnable runnable) {
        this.P = runnable;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        tv8 tv8Var = this.Q;
        if (tv8Var.h1) {
            tv8Var.invalidate();
        }
        Runnable runnable = this.P;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        xn6 xn6Var;
        long j;
        tv8 tv8Var = this.Q;
        float[] fArr = tv8Var.P0;
        ArrayList arrayList = tv8Var.c1;
        RectF rectF = tv8Var.O0;
        og8 og8Var = tv8Var.i1;
        if (og8Var == null || !og8Var.n) {
            if (this.I != null) {
                int k = tv8Var.E0.k(this.N);
                if (tv8Var.j1) {
                    k--;
                }
                Drawable t = getImageReceiver().t();
                long j2 = 0;
                if (k >= arrayList.size() || arrayList.get(k) == null ? !(t == null || (this.M && (!(t instanceof ln) || ((ln) t).d[4] <= 0))) : ((Float) arrayList.get(k)).floatValue() >= 1.0f) {
                    if (this.J == null) {
                        RadialProgress2 radialProgress2 = this.I;
                        if (radialProgress2.c) {
                            xn6Var = radialProgress2.j;
                        } else {
                            xn6Var = radialProgress2.i;
                        }
                        if (xn6Var.w < 1.0f) {
                            radialProgress2.o(true, 1.0f);
                            j2 = 100;
                        }
                        this.K = this.I.E;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.J = ofFloat;
                        ofFloat.setStartDelay(j2);
                        this.J.setDuration(this.K * 250.0f);
                        this.J.setInterpolator(r53.f);
                        this.J.addUpdateListener(new fx7(this, (byte) 21));
                        this.J.addListener(new eo(this, k, (byte) 8));
                        this.J.start();
                    }
                } else {
                    if (this.L < 0) {
                        this.L = System.currentTimeMillis();
                    } else {
                        long currentTimeMillis = System.currentTimeMillis() - this.L;
                        if (this.M) {
                            j = 250;
                        } else {
                            j = 750;
                        }
                        if (currentTimeMillis <= 250 + j && currentTimeMillis > j) {
                            this.I.E = r53.f.getInterpolation(((float) (currentTimeMillis - j)) / 250.0f);
                        }
                    }
                    if (tv8Var.h1) {
                        invalidate();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    invalidate();
                }
                int i = tv8Var.n1;
                Paint paint = this.O;
                if (i == 0 && tv8Var.o1 == 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                } else if (i == tv8Var.o1) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    float f = tv8Var.n1;
                    canvas.drawRoundRect(rectF, f, f, paint);
                } else {
                    tv8Var.N0.reset();
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    for (int i2 = 0; i2 < 4; i2++) {
                        fArr[i2] = tv8Var.n1;
                        fArr[i2 + 4] = tv8Var.o1;
                    }
                    tv8Var.N0.addRoundRect(rectF, fArr, Path.Direction.CW);
                    canvas.drawPath(tv8Var.N0, paint);
                }
            }
            super.onDraw(canvas);
            RadialProgress2 radialProgress22 = this.I;
            if (radialProgress22 != null && radialProgress22.E > 0.0f) {
                radialProgress22.draw(canvas);
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        super.onSizeChanged(i, i2, i3, i4);
        if (this.I != null) {
            if (this.Q.A0.getOccupyStatusBar()) {
                i5 = hm.m;
            } else {
                i5 = 0;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i5;
            int M = hm.M(80.0f);
            RadialProgress2 radialProgress2 = this.I;
            int i6 = this.H;
            int i7 = (i2 - currentActionBarHeight) - M;
            radialProgress2.p((i - i6) / 2, um8.g(i7, i6, 2, currentActionBarHeight), (i + i6) / 2, ((i7 + i6) / 2) + currentActionBarHeight);
        }
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        Runnable runnable = this.P;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        Runnable runnable = this.P;
        if (runnable != null) {
            runnable.run();
        }
    }
}
