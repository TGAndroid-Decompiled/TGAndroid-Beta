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
public final class m19 extends cg0 implements vr5 {
    public final int K;
    public RadialProgress2 L;
    public ValueAnimator M;
    public float N;
    public long O;
    public boolean P;
    public final int Q;
    public final Paint R;
    public i19 S;
    public final s19 T;

    public m19(s19 s19Var, Context context, int i, Paint paint) {
        super(context);
        this.T = s19Var;
        this.K = nm.M(64.0f);
        this.O = -1L;
        this.Q = i;
        this.R = paint;
        setLayerNum(s19Var.p1);
    }

    @Override
    public final void a(i19 i19Var) {
        this.S = i19Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        s19 s19Var = this.T;
        if (s19Var.k1) {
            s19Var.invalidate();
        }
        i19 i19Var = this.S;
        if (i19Var != null) {
            i19Var.run();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        us6 us6Var;
        long j;
        s19 s19Var = this.T;
        float[] fArr = s19Var.S0;
        ArrayList arrayList = s19Var.f1;
        RectF rectF = s19Var.R0;
        om8 om8Var = s19Var.l1;
        if (om8Var == null || !om8Var.n) {
            if (this.L != null) {
                int k = s19Var.H0.k(this.Q);
                if (s19Var.m1) {
                    k--;
                }
                Drawable s = getImageReceiver().s();
                long j2 = 0;
                if (k >= arrayList.size() || arrayList.get(k) == null ? !(s == null || (this.P && (!(s instanceof rn) || ((rn) s).d[4] <= 0))) : ((Float) arrayList.get(k)).floatValue() >= 1.0f) {
                    if (this.M == null) {
                        RadialProgress2 radialProgress2 = this.L;
                        if (radialProgress2.c) {
                            us6Var = radialProgress2.j;
                        } else {
                            us6Var = radialProgress2.i;
                        }
                        if (us6Var.w < 1.0f) {
                            radialProgress2.n(true, 1.0f);
                            j2 = 100;
                        }
                        this.N = this.L.E;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.M = ofFloat;
                        ofFloat.setStartDelay(j2);
                        this.M.setDuration(this.N * 250.0f);
                        this.M.setInterpolator(h63.f);
                        this.M.addUpdateListener(new py8(this, (byte) 3));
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
                            this.L.E = h63.f.getInterpolation(((float) (currentTimeMillis - j)) / 250.0f);
                        }
                    }
                    if (s19Var.k1) {
                        invalidate();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    invalidate();
                }
                int i = s19Var.q1;
                Paint paint = this.R;
                if (i == 0 && s19Var.r1 == 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                } else if (i == s19Var.r1) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    float f = s19Var.q1;
                    canvas.drawRoundRect(rectF, f, f, paint);
                } else {
                    s19Var.Q0.reset();
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    for (int i2 = 0; i2 < 4; i2++) {
                        fArr[i2] = s19Var.q1;
                        fArr[i2 + 4] = s19Var.r1;
                    }
                    s19Var.Q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                    canvas.drawPath(s19Var.Q0, paint);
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
            radialProgress2.o((i - i6) / 2, vs8.h(i7, i6, 2, currentActionBarHeight), (i + i6) / 2, ((i7 + i6) / 2) + currentActionBarHeight);
        }
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        i19 i19Var = this.S;
        if (i19Var != null) {
            i19Var.run();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        i19 i19Var = this.S;
        if (i19Var != null) {
            i19Var.run();
        }
    }
}
