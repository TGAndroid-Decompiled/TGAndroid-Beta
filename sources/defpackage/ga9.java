package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.HashSet;
public final class ga9 extends View implements r18 {
    public static final boolean s0;
    public static final double t0;
    public static final float[] u0;
    public static final float[] v0;
    public float H;
    public float I;
    public final hn J;
    public float K;
    public reb L;
    public final ArrayList M;
    public final ArrayList N;
    public final HashSet O;
    public int P;
    public final DecelerateInterpolator Q;
    public final LinearInterpolator R;
    public final ArrayList S;
    public float T;
    public float U;
    public float V;
    public boolean W;
    public boolean a;
    public double a0;
    public final int b;
    public long b0;
    public final long c;
    public float c0;
    public final la6 d;
    public float d0;
    public boolean e;
    public float e0;
    public l69 f;
    public float f0;
    public float g0;
    public float h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public float k0;
    public float l0;
    public float m0;
    public float n;
    public long n0;
    public float o0;
    public float p0;
    public VelocityTracker q0;
    public boolean r;
    public fa9 r0;
    public float s;
    public float w;
    public float x;
    public float y;

    static {
        boolean z;
        if (Build.VERSION.SDK_INT >= 33) {
            z = true;
        } else {
            z = false;
        }
        s0 = z;
        t0 = 0.3839724354387525d;
        u0 = new float[]{-24.0f, 16.0f, -8.0f, 28.0f, -16.0f, 6.0f};
        v0 = new float[]{1.0f, 0.9f, 1.06f, 0.95f, 1.03f, 0.88f};
    }

    public ga9(Context context, int i, long j, la6 la6Var) {
        super(context);
        this.a = s0;
        this.e = true;
        this.J = new hn(this, 0L, 350L, i83.h);
        this.K = 1.0f;
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new HashSet();
        this.Q = new DecelerateInterpolator();
        this.R = new LinearInterpolator();
        this.S = new ArrayList();
        this.d0 = 1.0f;
        this.p0 = 1.0f;
        this.b = i;
        this.c = j;
        this.d = la6Var;
    }

    public final void a(Canvas canvas, boolean z) {
        boolean z2;
        if (this.W) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getWidth(), this.H);
            int i = 0;
            while (true) {
                ArrayList arrayList = this.S;
                if (i >= arrayList.size()) {
                    break;
                }
                fa9 fa9Var = (fa9) arrayList.get(i);
                if (fa9Var.s >= 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 == z && fa9Var.t > 0.0f) {
                    float a = fa9Var.o.a(0.1f) * fa9Var.r;
                    float M = cm.M(21.0f) * a;
                    RectF rectF = fa9Var.n;
                    float f = fa9Var.p;
                    float f2 = fa9Var.q;
                    rectF.set(f - M, f2 - M, f + M, f2 + M);
                    canvas.save();
                    canvas.translate(fa9Var.p, fa9Var.q);
                    canvas.scale(a, a);
                    if (fa9Var.k != null && canvas.isHardwareAccelerated()) {
                        fa9Var.k.setAlpha((int) (fa9Var.t * 255.0f));
                        canvas.drawCircle(0.0f, 0.0f, cm.M(10.0f) + cm.M(21.0f), fa9Var.k);
                    } else {
                        Paint paint = fa9Var.j;
                        if (paint != null) {
                            paint.setAlpha((int) (fa9Var.t * 255.0f));
                            canvas.drawCircle(0.0f, 0.0f, cm.M(10.0f) + cm.M(21.0f), fa9Var.j);
                        }
                    }
                    fa9Var.g.d();
                    fa9Var.g.b(canvas, j6c.p1(0.9f, -1), fa9Var.t);
                    if (fa9Var.l != null) {
                        int M2 = cm.M(26.0f);
                        int i2 = (-M2) / 2;
                        int i3 = M2 / 2;
                        fa9Var.l.setBounds(i2, i2, i3, i3);
                        fa9Var.l.setAlpha((int) (fa9Var.t * 255.0f));
                        fa9Var.l.draw(canvas);
                    }
                    canvas.restore();
                }
                i++;
            }
            canvas.restore();
            if (!z) {
                if (fk6.e(131072) || this.c0 != 0.0f || this.j0) {
                    postInvalidateOnAnimation();
                }
            }
        }
    }

    public final boolean b(float f, float f2) {
        if (this.a && this.e && this.W && getVisibility() == 0 && getAlpha() >= 1.0f && this.h <= 0.0f && this.n >= 1.0f && f2 <= this.H && Math.abs(f - this.e0) <= this.g0 && Math.abs(f2 - this.f0) <= this.h0) {
            return true;
        }
        return false;
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga9.c():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.J3 && ((Long) objArr[0]).longValue() == this.c) {
            c();
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga9.dispatchDraw(android.graphics.Canvas):void");
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        l69 l69Var = this.f;
        if (l69Var == null) {
            l69 l69Var2 = new l69((byte) 1, getContext(), this);
            this.f = l69Var2;
            return l69Var2;
        }
        return l69Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        l69 l69Var = this.f;
        if (l69Var != null) {
            l69Var.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.b).b(this, v18.J3);
        ArrayList arrayList = this.N;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fa9) obj).l.b(this);
        }
        c();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.b).n(this, v18.J3);
        ArrayList arrayList = this.N;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fa9) obj).l.o(this);
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setActionBarActionMode(float f) {
        this.s = f;
        invalidate();
    }

    public void setActive(boolean z) {
        this.e = z;
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        l69 l69Var = this.f;
        if (l69Var != null) {
            l69Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        boolean z2;
        if (s0 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a = z2;
    }

    public void setExpandCoords(float f) {
        this.H = f;
        invalidate();
    }

    public void setExpandProgress(float f) {
        if (this.h != f) {
            this.h = f;
            invalidate();
        }
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.K == f) {
            return;
        }
        this.K = f;
        invalidate();
    }
}
