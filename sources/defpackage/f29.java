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
public final class f29 extends mf0 implements rr5 {
    public final int H;
    public RadialProgress2 I;
    public ValueAnimator J;
    public float K;
    public long L;
    public boolean M;
    public final int N;
    public final Paint O;
    public a29 P;
    public final k29 Q;

    public f29(k29 k29Var, Context context, int i, Paint paint) {
        super(context);
        this.Q = k29Var;
        this.H = bm.M(64.0f);
        this.L = -1L;
        this.N = i;
        this.O = paint;
        setLayerNum(k29Var.m1);
    }

    @Override
    public final void a(a29 a29Var) {
        this.P = a29Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        k29 k29Var = this.Q;
        if (k29Var.h1) {
            k29Var.invalidate();
        }
        a29 a29Var = this.P;
        if (a29Var != null) {
            a29Var.run();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        qs6 qs6Var;
        long j;
        k29 k29Var = this.Q;
        float[] fArr = k29Var.P0;
        ArrayList arrayList = k29Var.c1;
        RectF rectF = k29Var.O0;
        xm8 xm8Var = k29Var.i1;
        if (xm8Var == null || !xm8Var.n) {
            if (this.I != null) {
                int k = k29Var.E0.k(this.N);
                if (k29Var.j1) {
                    k--;
                }
                Drawable t = getImageReceiver().t();
                long j2 = 0;
                if (k >= arrayList.size() || arrayList.get(k) == null ? !(t == null || (this.M && (!(t instanceof fn) || ((fn) t).d[4] <= 0))) : ((Float) arrayList.get(k)).floatValue() >= 1.0f) {
                    if (this.J == null) {
                        RadialProgress2 radialProgress2 = this.I;
                        if (radialProgress2.c) {
                            qs6Var = radialProgress2.j;
                        } else {
                            qs6Var = radialProgress2.i;
                        }
                        if (qs6Var.w < 1.0f) {
                            radialProgress2.n(true, 1.0f);
                            j2 = 100;
                        }
                        this.K = this.I.E;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.J = ofFloat;
                        ofFloat.setStartDelay(j2);
                        this.J.setDuration(this.K * 250.0f);
                        this.J.setInterpolator(f73.f);
                        this.J.addUpdateListener(new e29(this, (byte) 0));
                        this.J.addListener(new eo(this, k, (byte) 7));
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
                            this.I.E = f73.f.getInterpolation(((float) (currentTimeMillis - j)) / 250.0f);
                        }
                    }
                    if (k29Var.h1) {
                        invalidate();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    invalidate();
                }
                int i = k29Var.n1;
                Paint paint = this.O;
                if (i == 0 && k29Var.o1 == 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    if (i == k29Var.o1) {
                        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                        float f = k29Var.n1;
                        canvas2.drawRoundRect(rectF, f, f, paint);
                    } else {
                        k29Var.N0.reset();
                        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                        for (int i2 = 0; i2 < 4; i2++) {
                            fArr[i2] = k29Var.n1;
                            fArr[i2 + 4] = k29Var.o1;
                        }
                        k29Var.N0.addRoundRect(rectF, fArr, Path.Direction.CW);
                        canvas2.drawPath(k29Var.N0, paint);
                    }
                }
            } else {
                canvas2 = canvas;
            }
            super.onDraw(canvas);
            RadialProgress2 radialProgress22 = this.I;
            if (radialProgress22 != null && radialProgress22.E > 0.0f) {
                radialProgress22.draw(canvas2);
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        super.onSizeChanged(i, i2, i3, i4);
        if (this.I != null) {
            if (this.Q.A0.getOccupyStatusBar()) {
                i5 = bm.m;
            } else {
                i5 = 0;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i5;
            int N = bm.N(80.0f);
            RadialProgress2 radialProgress2 = this.I;
            int i6 = this.H;
            int i7 = (i2 - currentActionBarHeight) - N;
            radialProgress2.o((i - i6) / 2, ct8.g(i7, i6, 2, currentActionBarHeight), (i + i6) / 2, ((i7 + i6) / 2) + currentActionBarHeight);
        }
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        a29 a29Var = this.P;
        if (a29Var != null) {
            a29Var.run();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        a29 a29Var = this.P;
        if (a29Var != null) {
            a29Var.run();
        }
    }
}
