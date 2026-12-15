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
public final class m39 extends View implements ov7 {
    public static final boolean p0;
    public static final double q0;
    public static final float[] r0;
    public static final float[] s0;
    public float E;
    public float F;
    public final gn G;
    public float H;
    public v6b I;
    public final ArrayList J;
    public final ArrayList K;
    public final HashSet L;
    public int M;
    public final DecelerateInterpolator N;
    public final LinearInterpolator O;
    public final ArrayList P;
    public float Q;
    public float R;
    public float S;
    public boolean T;
    public double U;
    public long V;
    public float W;
    public boolean a;
    public float a0;
    public final int b;
    public float b0;
    public final long c;
    public float c0;
    public final t86 d;
    public float d0;
    public boolean e;
    public float e0;
    public qz8 f;
    public boolean f0;
    public boolean g0;
    public float h;
    public float h0;
    public float i0;
    public float j0;
    public long k0;
    public float l0;
    public float m0;
    public float n;
    public VelocityTracker n0;
    public l39 o0;
    public boolean r;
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
        p0 = z;
        q0 = 0.3839724354387525d;
        r0 = new float[]{-24.0f, 16.0f, -8.0f, 28.0f, -16.0f, 6.0f};
        s0 = new float[]{1.0f, 0.9f, 1.06f, 0.95f, 1.03f, 0.88f};
    }

    public m39(Context context, int i, long j, t86 t86Var) {
        super(context);
        this.a = p0;
        this.e = true;
        this.G = new gn(this, 0L, 350L, f73.h);
        this.H = 1.0f;
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new HashSet();
        this.N = new DecelerateInterpolator();
        this.O = new LinearInterpolator();
        this.P = new ArrayList();
        this.a0 = 1.0f;
        this.m0 = 1.0f;
        this.b = i;
        this.c = j;
        this.d = t86Var;
    }

    public final void a(Canvas canvas, boolean z) {
        boolean z2;
        if (this.T) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getWidth(), this.E);
            int i = 0;
            while (true) {
                ArrayList arrayList = this.P;
                if (i >= arrayList.size()) {
                    break;
                }
                l39 l39Var = (l39) arrayList.get(i);
                if (l39Var.s >= 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 == z && l39Var.t > 0.0f) {
                    float a = l39Var.o.a(0.1f) * l39Var.r;
                    float M = bm.M(21.0f) * a;
                    RectF rectF = l39Var.n;
                    float f = l39Var.p;
                    float f2 = l39Var.q;
                    rectF.set(f - M, f2 - M, f + M, f2 + M);
                    canvas.save();
                    canvas.translate(l39Var.p, l39Var.q);
                    canvas.scale(a, a);
                    if (l39Var.k != null && canvas.isHardwareAccelerated()) {
                        l39Var.k.setAlpha((int) (l39Var.t * 255.0f));
                        canvas.drawCircle(0.0f, 0.0f, bm.M(10.0f) + bm.M(21.0f), l39Var.k);
                    } else {
                        Paint paint = l39Var.j;
                        if (paint != null) {
                            paint.setAlpha((int) (l39Var.t * 255.0f));
                            canvas.drawCircle(0.0f, 0.0f, bm.M(10.0f) + bm.M(21.0f), l39Var.j);
                        }
                    }
                    l39Var.g.d();
                    l39Var.g.b(canvas, eyb.p1(0.9f, -1), l39Var.t);
                    if (l39Var.l != null) {
                        int M2 = bm.M(26.0f);
                        int i2 = (-M2) / 2;
                        int i3 = M2 / 2;
                        l39Var.l.setBounds(i2, i2, i3, i3);
                        l39Var.l.setAlpha((int) (l39Var.t * 255.0f));
                        l39Var.l.draw(canvas);
                    }
                    canvas.restore();
                }
                i++;
            }
            canvas.restore();
            if (!z) {
                if (ze6.e(131072) || this.W != 0.0f || this.g0) {
                    postInvalidateOnAnimation();
                }
            }
        }
    }

    public final boolean b(float f, float f2) {
        if (this.a && this.e && this.T && getVisibility() == 0 && getAlpha() >= 1.0f && this.h <= 0.0f && this.n >= 1.0f && f2 <= this.E && Math.abs(f - this.b0) <= this.d0 && Math.abs(f2 - this.c0) <= this.e0) {
            return true;
        }
        return false;
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m39.c():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.J3 && ((Long) objArr[0]).longValue() == this.c) {
            c();
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m39.dispatchDraw(android.graphics.Canvas):void");
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        qz8 qz8Var = this.f;
        if (qz8Var == null) {
            qz8 qz8Var2 = new qz8((byte) 1, getContext(), this);
            this.f = qz8Var2;
            return qz8Var2;
        }
        return qz8Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        qz8 qz8Var = this.f;
        if (qz8Var != null) {
            qz8Var.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.f(this.b).b(this, sv7.J3);
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((l39) obj).l.b(this);
        }
        c();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.b).n(this, sv7.J3);
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((l39) obj).l.o(this);
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m39.onTouchEvent(android.view.MotionEvent):boolean");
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
        qz8 qz8Var = this.f;
        if (qz8Var != null) {
            qz8Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        boolean z2;
        if (p0 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a = z2;
    }

    public void setExpandCoords(float f) {
        this.E = f;
        invalidate();
    }

    public void setExpandProgress(float f) {
        if (this.h != f) {
            this.h = f;
            invalidate();
        }
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.H == f) {
            return;
        }
        this.H = f;
        invalidate();
    }
}
