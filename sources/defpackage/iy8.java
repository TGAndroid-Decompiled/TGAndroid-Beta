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
public final class iy8 extends af0 implements lsa {
    public final int H;
    public RadialProgress2 I;
    public ValueAnimator J;
    public float K;
    public long L;
    public boolean M;
    public final int N;
    public final Paint O;
    public Runnable P;
    public final ny8 Q;

    public iy8(ny8 ny8Var, Context context, int i, Paint paint) {
        super(context);
        this.Q = ny8Var;
        this.H = ol.M(64.0f);
        this.L = -1L;
        this.N = i;
        this.O = paint;
        setLayerNum(ny8Var.m1);
    }

    @Override
    public final void d(Runnable runnable) {
        this.P = runnable;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ny8 ny8Var = this.Q;
        if (ny8Var.h1) {
            ny8Var.invalidate();
        }
        Runnable runnable = this.P;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        wp6 wp6Var;
        long j;
        ny8 ny8Var = this.Q;
        float[] fArr = ny8Var.P0;
        ArrayList arrayList = ny8Var.c1;
        RectF rectF = ny8Var.O0;
        hj8 hj8Var = ny8Var.i1;
        if (hj8Var == null || !hj8Var.n) {
            if (this.I != null) {
                int k = ny8Var.E0.k(this.N);
                if (ny8Var.j1) {
                    k--;
                }
                Drawable t = getImageReceiver().t();
                long j2 = 0;
                if (k >= arrayList.size() || arrayList.get(k) == null ? !(t == null || (this.M && (!(t instanceof sm) || ((sm) t).d[4] <= 0))) : ((Float) arrayList.get(k)).floatValue() >= 1.0f) {
                    if (this.J == null) {
                        RadialProgress2 radialProgress2 = this.I;
                        if (radialProgress2.c) {
                            wp6Var = radialProgress2.j;
                        } else {
                            wp6Var = radialProgress2.i;
                        }
                        if (wp6Var.w < 1.0f) {
                            radialProgress2.o(true, 1.0f);
                            j2 = 100;
                        }
                        this.K = this.I.E;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.J = ofFloat;
                        ofFloat.setStartDelay(j2);
                        this.J.setDuration(this.K * 250.0f);
                        this.J.setInterpolator(j63.f);
                        this.J.addUpdateListener(new lt7(this, (byte) 23));
                        this.J.addListener(new pn(this, k, (byte) 7));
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
                            this.I.E = j63.f.getInterpolation(((float) (currentTimeMillis - j)) / 250.0f);
                        }
                    }
                    if (ny8Var.h1) {
                        invalidate();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    invalidate();
                }
                int i = ny8Var.n1;
                Paint paint = this.O;
                if (i == 0 && ny8Var.o1 == 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                } else if (i == ny8Var.o1) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    float f = ny8Var.n1;
                    canvas.drawRoundRect(rectF, f, f, paint);
                } else {
                    ny8Var.N0.reset();
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    for (int i2 = 0; i2 < 4; i2++) {
                        fArr[i2] = ny8Var.n1;
                        fArr[i2 + 4] = ny8Var.o1;
                    }
                    ny8Var.N0.addRoundRect(rectF, fArr, Path.Direction.CW);
                    canvas.drawPath(ny8Var.N0, paint);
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
                i5 = ol.m;
            } else {
                i5 = 0;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i5;
            int N = ol.N(80.0f);
            RadialProgress2 radialProgress2 = this.I;
            int i6 = this.H;
            int i7 = (i2 - currentActionBarHeight) - N;
            radialProgress2.p((i - i6) / 2, np8.g(i7, i6, 2, currentActionBarHeight), (i + i6) / 2, ((i7 + i6) / 2) + currentActionBarHeight);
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
