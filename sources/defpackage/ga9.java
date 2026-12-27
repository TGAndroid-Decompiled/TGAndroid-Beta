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
public final class ga9 extends vg0 implements kx5 {
    public final int K;
    public RadialProgress2 L;
    public ValueAnimator M;
    public float N;
    public long O;
    public boolean P;
    public final int Q;
    public final Paint R;
    public ca9 S;
    public final la9 T;

    public ga9(la9 la9Var, Context context, int i, Paint paint) {
        super(context);
        this.T = la9Var;
        this.K = an.M(64.0f);
        this.O = -1L;
        this.Q = i;
        this.R = paint;
        setLayerNum(la9Var.p1);
    }

    @Override
    public final void a(ca9 ca9Var) {
        this.S = ca9Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        la9 la9Var = this.T;
        if (la9Var.k1) {
            la9Var.invalidate();
        }
        ca9 ca9Var = this.S;
        if (ca9Var != null) {
            ca9Var.run();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        sz6 sz6Var;
        long j;
        la9 la9Var = this.T;
        float[] fArr = la9Var.S0;
        ArrayList arrayList = la9Var.f1;
        RectF rectF = la9Var.R0;
        yu8 yu8Var = la9Var.l1;
        if (yu8Var == null || !yu8Var.n) {
            if (this.L != null) {
                int k = la9Var.H0.k(this.Q);
                if (la9Var.m1) {
                    k--;
                }
                Drawable s = getImageReceiver().s();
                long j2 = 0;
                if (k >= arrayList.size() || arrayList.get(k) == null ? !(s == null || (this.P && (!(s instanceof fo) || ((fo) s).d[4] <= 0))) : ((Float) arrayList.get(k)).floatValue() >= 1.0f) {
                    if (this.M == null) {
                        RadialProgress2 radialProgress2 = this.L;
                        if (radialProgress2.c) {
                            sz6Var = radialProgress2.j;
                        } else {
                            sz6Var = radialProgress2.i;
                        }
                        if (sz6Var.w < 1.0f) {
                            radialProgress2.n(true, 1.0f);
                            j2 = 100;
                        }
                        this.N = this.L.E;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.M = ofFloat;
                        ofFloat.setStartDelay(j2);
                        this.M.setDuration(this.N * 250.0f);
                        this.M.setInterpolator(d93.f);
                        this.M.addUpdateListener(new d79(this, (byte) 3));
                        this.M.addListener(new dp(this, k, (byte) 7));
                        this.M.start();
                    }
                } else {
                    if (this.O < 0) {
                        this.O = System.currentTimeMillis();
                    } else {
                        long currentTimeMillis = System.currentTimeMillis() - this.O;
                        if (this.P) {
                            j = 250;
                        } else {
                            j = 750;
                        }
                        if (currentTimeMillis <= 250 + j && currentTimeMillis > j) {
                            this.L.E = d93.f.getInterpolation(((float) (currentTimeMillis - j)) / 250.0f);
                        }
                    }
                    if (la9Var.k1) {
                        invalidate();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    invalidate();
                }
                int i = la9Var.q1;
                Paint paint = this.R;
                if (i == 0 && la9Var.r1 == 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                } else if (i == la9Var.r1) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    float f = la9Var.q1;
                    canvas.drawRoundRect(rectF, f, f, paint);
                } else {
                    la9Var.Q0.reset();
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    for (int i2 = 0; i2 < 4; i2++) {
                        fArr[i2] = la9Var.q1;
                        fArr[i2 + 4] = la9Var.r1;
                    }
                    la9Var.Q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                    canvas.drawPath(la9Var.Q0, paint);
                }
            }
            super.onDraw(canvas);
            RadialProgress2 radialProgress22 = this.L;
            if (radialProgress22 != null && radialProgress22.E > 0.0f) {
                radialProgress22.draw(canvas);
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        super.onSizeChanged(i, i2, i3, i4);
        if (this.L != null) {
            if (this.T.D0.getOccupyStatusBar()) {
                i5 = an.m;
            } else {
                i5 = 0;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i5;
            int N = an.N(80.0f);
            RadialProgress2 radialProgress2 = this.L;
            int i6 = this.K;
            int i7 = (i2 - currentActionBarHeight) - N;
            radialProgress2.o((i - i6) / 2, g19.h(i7, i6, 2, currentActionBarHeight), (i + i6) / 2, ((i7 + i6) / 2) + currentActionBarHeight);
        }
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        ca9 ca9Var = this.S;
        if (ca9Var != null) {
            ca9Var.run();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ca9 ca9Var = this.S;
        if (ca9Var != null) {
            ca9Var.run();
        }
    }
}
