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
public final class l99 extends yg0 implements px5 {
    public final int K;
    public RadialProgress2 L;
    public ValueAnimator M;
    public float N;
    public long O;
    public boolean P;
    public final int Q;
    public final Paint R;
    public h99 S;
    public final q99 T;

    public l99(q99 q99Var, Context context, int i, Paint paint) {
        super(context);
        this.T = q99Var;
        this.K = cn.M(64.0f);
        this.O = -1L;
        this.Q = i;
        this.R = paint;
        setLayerNum(q99Var.p1);
    }

    @Override
    public final void a(h99 h99Var) {
        this.S = h99Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        q99 q99Var = this.T;
        if (q99Var.k1) {
            q99Var.invalidate();
        }
        h99 h99Var = this.S;
        if (h99Var != null) {
            h99Var.run();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        lz6 lz6Var;
        long j;
        q99 q99Var = this.T;
        float[] fArr = q99Var.S0;
        ArrayList arrayList = q99Var.f1;
        RectF rectF = q99Var.R0;
        cu8 cu8Var = q99Var.l1;
        if (cu8Var == null || !cu8Var.n) {
            if (this.L != null) {
                int k = q99Var.H0.k(this.Q);
                if (q99Var.m1) {
                    k--;
                }
                Drawable s = getImageReceiver().s();
                long j2 = 0;
                if (k >= arrayList.size() || arrayList.get(k) == null ? !(s == null || (this.P && (!(s instanceof ho) || ((ho) s).d[4] <= 0))) : ((Float) arrayList.get(k)).floatValue() >= 1.0f) {
                    if (this.M == null) {
                        RadialProgress2 radialProgress2 = this.L;
                        if (radialProgress2.c) {
                            lz6Var = radialProgress2.j;
                        } else {
                            lz6Var = radialProgress2.i;
                        }
                        if (lz6Var.w < 1.0f) {
                            radialProgress2.n(true, 1.0f);
                            j2 = 100;
                        }
                        this.N = this.L.E;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.M = ofFloat;
                        ofFloat.setStartDelay(j2);
                        this.M.setDuration(this.N * 250.0f);
                        this.M.setInterpolator(k93.f);
                        this.M.addUpdateListener(new j69(this, (byte) 3));
                        this.M.addListener(new fp(this, k, (byte) 7));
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
                            this.L.E = k93.f.getInterpolation(((float) (currentTimeMillis - j)) / 250.0f);
                        }
                    }
                    if (q99Var.k1) {
                        invalidate();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    invalidate();
                }
                int i = q99Var.q1;
                Paint paint = this.R;
                if (i == 0 && q99Var.r1 == 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                } else if (i == q99Var.r1) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    float f = q99Var.q1;
                    canvas.drawRoundRect(rectF, f, f, paint);
                } else {
                    q99Var.Q0.reset();
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    for (int i2 = 0; i2 < 4; i2++) {
                        fArr[i2] = q99Var.q1;
                        fArr[i2 + 4] = q99Var.r1;
                    }
                    q99Var.Q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                    canvas.drawPath(q99Var.Q0, paint);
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
                i5 = cn.m;
            } else {
                i5 = 0;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i5;
            int N = cn.N(80.0f);
            RadialProgress2 radialProgress2 = this.L;
            int i6 = this.K;
            int i7 = (i2 - currentActionBarHeight) - N;
            radialProgress2.o((i - i6) / 2, k09.h(i7, i6, 2, currentActionBarHeight), (i + i6) / 2, ((i7 + i6) / 2) + currentActionBarHeight);
        }
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        h99 h99Var = this.S;
        if (h99Var != null) {
            h99Var.run();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        h99 h99Var = this.S;
        if (h99Var != null) {
            h99Var.run();
        }
    }
}
