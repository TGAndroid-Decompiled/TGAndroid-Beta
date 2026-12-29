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
public final class d39 extends cg0 implements xr5 {
    public final int K;
    public RadialProgress2 L;
    public ValueAnimator M;
    public float N;
    public long O;
    public boolean P;
    public final int Q;
    public final Paint R;
    public z29 S;
    public final j39 T;

    public d39(j39 j39Var, Context context, int i, Paint paint) {
        super(context);
        this.T = j39Var;
        this.K = nm.M(64.0f);
        this.O = -1L;
        this.Q = i;
        this.R = paint;
        setLayerNum(j39Var.p1);
    }

    @Override
    public final void a(z29 z29Var) {
        this.S = z29Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        j39 j39Var = this.T;
        if (j39Var.k1) {
            j39Var.invalidate();
        }
        z29 z29Var = this.S;
        if (z29Var != null) {
            z29Var.run();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        bu6 bu6Var;
        long j;
        j39 j39Var = this.T;
        float[] fArr = j39Var.S0;
        ArrayList arrayList = j39Var.f1;
        RectF rectF = j39Var.R0;
        go8 go8Var = j39Var.l1;
        if (go8Var == null || !go8Var.n) {
            if (this.L != null) {
                int k = j39Var.H0.k(this.Q);
                if (j39Var.m1) {
                    k--;
                }
                Drawable s = getImageReceiver().s();
                long j2 = 0;
                if (k >= arrayList.size() || arrayList.get(k) == null ? !(s == null || (this.P && (!(s instanceof rn) || ((rn) s).d[4] <= 0))) : ((Float) arrayList.get(k)).floatValue() >= 1.0f) {
                    if (this.M == null) {
                        RadialProgress2 radialProgress2 = this.L;
                        if (radialProgress2.c) {
                            bu6Var = radialProgress2.j;
                        } else {
                            bu6Var = radialProgress2.i;
                        }
                        if (bu6Var.w < 1.0f) {
                            radialProgress2.n(true, 1.0f);
                            j2 = 100;
                        }
                        this.N = this.L.E;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.M = ofFloat;
                        ofFloat.setStartDelay(j2);
                        this.M.setDuration(this.N * 250.0f);
                        this.M.setInterpolator(i63.f);
                        this.M.addUpdateListener(new h09(this, (byte) 3));
                        this.M.addListener(new qo(this, k, (byte) 7));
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
                            this.L.E = i63.f.getInterpolation(((float) (currentTimeMillis - j)) / 250.0f);
                        }
                    }
                    if (j39Var.k1) {
                        invalidate();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    invalidate();
                }
                int i = j39Var.q1;
                Paint paint = this.R;
                if (i == 0 && j39Var.r1 == 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                } else if (i == j39Var.r1) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    float f = j39Var.q1;
                    canvas.drawRoundRect(rectF, f, f, paint);
                } else {
                    j39Var.Q0.reset();
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    for (int i2 = 0; i2 < 4; i2++) {
                        fArr[i2] = j39Var.q1;
                        fArr[i2 + 4] = j39Var.r1;
                    }
                    j39Var.Q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                    canvas.drawPath(j39Var.Q0, paint);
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
                i5 = nm.m;
            } else {
                i5 = 0;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i5;
            int N = nm.N(80.0f);
            RadialProgress2 radialProgress2 = this.L;
            int i6 = this.K;
            int i7 = (i2 - currentActionBarHeight) - N;
            radialProgress2.o((i - i6) / 2, nu8.h(i7, i6, 2, currentActionBarHeight), (i + i6) / 2, ((i7 + i6) / 2) + currentActionBarHeight);
        }
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        z29 z29Var = this.S;
        if (z29Var != null) {
            z29Var.run();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        z29 z29Var = this.S;
        if (z29Var != null) {
            z29Var.run();
        }
    }
}
