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
public final class j19 extends lf0 implements vq5 {
    public final int H;
    public RadialProgress2 I;
    public ValueAnimator J;
    public float K;
    public long L;
    public boolean M;
    public final int N;
    public final Paint O;
    public f19 P;
    public final p19 Q;

    public j19(p19 p19Var, Context context, int i, Paint paint) {
        super(context);
        this.Q = p19Var;
        this.H = bm.M(64.0f);
        this.L = -1L;
        this.N = i;
        this.O = paint;
        setLayerNum(p19Var.m1);
    }

    @Override
    public final void a(f19 f19Var) {
        this.P = f19Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        p19 p19Var = this.Q;
        if (p19Var.h1) {
            p19Var.invalidate();
        }
        f19 f19Var = this.P;
        if (f19Var != null) {
            f19Var.run();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        vr6 vr6Var;
        long j;
        p19 p19Var = this.Q;
        float[] fArr = p19Var.P0;
        ArrayList arrayList = p19Var.c1;
        RectF rectF = p19Var.O0;
        em8 em8Var = p19Var.i1;
        if (em8Var == null || !em8Var.n) {
            if (this.I != null) {
                int k = p19Var.E0.k(this.N);
                if (p19Var.j1) {
                    k--;
                }
                Drawable t = getImageReceiver().t();
                long j2 = 0;
                if (k >= arrayList.size() || arrayList.get(k) == null ? !(t == null || (this.M && (!(t instanceof fn) || ((fn) t).d[4] <= 0))) : ((Float) arrayList.get(k)).floatValue() >= 1.0f) {
                    if (this.J == null) {
                        RadialProgress2 radialProgress2 = this.I;
                        if (radialProgress2.c) {
                            vr6Var = radialProgress2.j;
                        } else {
                            vr6Var = radialProgress2.i;
                        }
                        if (vr6Var.w < 1.0f) {
                            radialProgress2.o(true, 1.0f);
                            j2 = 100;
                        }
                        this.K = this.I.E;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.J = ofFloat;
                        ofFloat.setStartDelay(j2);
                        this.J.setDuration(this.K * 250.0f);
                        this.J.setInterpolator(t63.f);
                        this.J.addUpdateListener(new f09(this, (byte) 1));
                        this.J.addListener(new co(this, k, (byte) 7));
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
                            this.I.E = t63.f.getInterpolation(((float) (currentTimeMillis - j)) / 250.0f);
                        }
                    }
                    if (p19Var.h1) {
                        invalidate();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    invalidate();
                }
                int i = p19Var.n1;
                Paint paint = this.O;
                if (i == 0 && p19Var.o1 == 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                } else if (i == p19Var.o1) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    float f = p19Var.n1;
                    canvas.drawRoundRect(rectF, f, f, paint);
                } else {
                    p19Var.N0.reset();
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    for (int i2 = 0; i2 < 4; i2++) {
                        fArr[i2] = p19Var.n1;
                        fArr[i2 + 4] = p19Var.o1;
                    }
                    p19Var.N0.addRoundRect(rectF, fArr, Path.Direction.CW);
                    canvas.drawPath(p19Var.N0, paint);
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
                i5 = bm.m;
            } else {
                i5 = 0;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i5;
            int N = bm.N(80.0f);
            RadialProgress2 radialProgress2 = this.I;
            int i6 = this.H;
            int i7 = (i2 - currentActionBarHeight) - N;
            radialProgress2.p((i - i6) / 2, js8.g(i7, i6, 2, currentActionBarHeight), (i + i6) / 2, ((i7 + i6) / 2) + currentActionBarHeight);
        }
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        f19 f19Var = this.P;
        if (f19Var != null) {
            f19Var.run();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        f19 f19Var = this.P;
        if (f19Var != null) {
            f19Var.run();
        }
    }
}
