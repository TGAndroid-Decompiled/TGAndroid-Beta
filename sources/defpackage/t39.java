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
public final class t39 extends mf0 implements fs5 {
    public final int H;
    public RadialProgress2 I;
    public ValueAnimator J;
    public float K;
    public long L;
    public boolean M;
    public final int N;
    public final Paint O;
    public o39 P;
    public final y39 Q;

    public t39(y39 y39Var, Context context, int i, Paint paint) {
        super(context);
        this.Q = y39Var;
        this.H = bm.M(64.0f);
        this.L = -1L;
        this.N = i;
        this.O = paint;
        setLayerNum(y39Var.m1);
    }

    @Override
    public final void a(o39 o39Var) {
        this.P = o39Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        y39 y39Var = this.Q;
        if (y39Var.h1) {
            y39Var.invalidate();
        }
        o39 o39Var = this.P;
        if (o39Var != null) {
            o39Var.run();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        wt6 wt6Var;
        long j;
        y39 y39Var = this.Q;
        float[] fArr = y39Var.P0;
        ArrayList arrayList = y39Var.c1;
        RectF rectF = y39Var.O0;
        qo8 qo8Var = y39Var.i1;
        if (qo8Var == null || !qo8Var.n) {
            if (this.I != null) {
                int k = y39Var.E0.k(this.N);
                if (y39Var.j1) {
                    k--;
                }
                Drawable s = getImageReceiver().s();
                long j2 = 0;
                if (k >= arrayList.size() || arrayList.get(k) == null ? !(s == null || (this.M && (!(s instanceof fn) || ((fn) s).d[4] <= 0))) : ((Float) arrayList.get(k)).floatValue() >= 1.0f) {
                    if (this.J == null) {
                        RadialProgress2 radialProgress2 = this.I;
                        if (radialProgress2.c) {
                            wt6Var = radialProgress2.j;
                        } else {
                            wt6Var = radialProgress2.i;
                        }
                        if (wt6Var.w < 1.0f) {
                            radialProgress2.n(true, 1.0f);
                            j2 = 100;
                        }
                        this.K = this.I.E;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.J = ofFloat;
                        ofFloat.setStartDelay(j2);
                        this.J.setDuration(this.K * 250.0f);
                        this.J.setInterpolator(a73.f);
                        this.J.addUpdateListener(new s39(this, (byte) 0));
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
                            this.I.E = a73.f.getInterpolation(((float) (currentTimeMillis - j)) / 250.0f);
                        }
                    }
                    if (y39Var.h1) {
                        invalidate();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    invalidate();
                }
                int i = y39Var.n1;
                Paint paint = this.O;
                if (i == 0 && y39Var.o1 == 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    if (i == y39Var.o1) {
                        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                        float f = y39Var.n1;
                        canvas2.drawRoundRect(rectF, f, f, paint);
                    } else {
                        y39Var.N0.reset();
                        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                        for (int i2 = 0; i2 < 4; i2++) {
                            fArr[i2] = y39Var.n1;
                            fArr[i2 + 4] = y39Var.o1;
                        }
                        y39Var.N0.addRoundRect(rectF, fArr, Path.Direction.CW);
                        canvas2.drawPath(y39Var.N0, paint);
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
            radialProgress2.o((i - i6) / 2, vu8.h(i7, i6, 2, currentActionBarHeight), (i + i6) / 2, ((i7 + i6) / 2) + currentActionBarHeight);
        }
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        o39 o39Var = this.P;
        if (o39Var != null) {
            o39Var.run();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        o39 o39Var = this.P;
        if (o39Var != null) {
            o39Var.run();
        }
    }
}
