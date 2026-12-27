package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.function.IntSupplier;
public final class rb9 extends View implements a38 {
    public static final float[] H0 = new float[128];
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public float D0;
    public float E0;
    public VelocityTracker F0;
    public pb9 G0;
    public float H;
    public float I;
    public float J;
    public float K;
    public final go L;
    public float M;
    public jgb N;
    public final ArrayList O;
    public final ArrayList P;
    public final HashSet Q;
    public int R;
    public final DecelerateInterpolator S;
    public final LinearInterpolator T;
    public final ArrayList U;
    public boolean V;
    public final na9 W;
    public boolean a;
    public final float[] a0;
    public boolean b;
    public long b0;
    public final int c;
    public float c0;
    public final long d;
    public float d0;
    public final af6 e;
    public final gc9 e0;
    public final n79 f;
    public boolean f0;
    public IntSupplier g0;
    public boolean h;
    public double h0;
    public double i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public u79 n;
    public float n0;
    public float o0;
    public Object p0;
    public final float[] q0;
    public float r;
    public final float[] r0;
    public float s;
    public int s0;
    public qb9 t0;
    public k55 u0;
    public k55 v0;
    public boolean w;
    public float w0;
    public float x;
    public float x0;
    public float y;
    public float y0;
    public float z0;

    public rb9(Context context, int i, long j, af6 af6Var, n79 n79Var) {
        super(context);
        boolean z;
        if (Build.VERSION.SDK_INT >= 33 && pxa.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.h = true;
        this.L = new go(this, 0L, 350L, d93.h);
        this.M = 1.0f;
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new HashSet();
        this.S = new DecelerateInterpolator();
        this.T = new LinearInterpolator();
        this.U = new ArrayList();
        this.W = new na9();
        this.a0 = new float[2];
        this.e0 = gc9.x;
        this.l0 = 1.0f;
        this.q0 = new float[112];
        this.r0 = new float[112];
        this.c = i;
        this.d = j;
        this.e = af6Var;
        this.f = n79Var;
    }

    private void setAvatarBeat(float f) {
        float width;
        if (this.l0 != f) {
            this.l0 = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            float f2 = 0.0f;
            n79 n79Var = this.f;
            if (i == 0) {
                width = 0.0f;
            } else {
                width = n79Var.getWidth() / 2.0f;
            }
            n79Var.setPivotX(width);
            if (i != 0) {
                f2 = n79Var.getHeight() / 2.0f;
            }
            n79Var.setPivotY(f2);
            n79Var.setScaleX(f);
            n79Var.setScaleY(f);
        }
    }

    public final void a(android.graphics.Canvas r56, boolean r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb9.a(android.graphics.Canvas, boolean):void");
    }

    public final boolean b(float f, float f2) {
        if (this.a && this.h && this.V && getVisibility() == 0 && getAlpha() >= 1.0f && this.r <= 0.0f && this.s >= 1.0f && f2 <= this.J && Math.abs(f - this.w0) <= this.y0 && Math.abs(f2 - this.x0) <= this.z0) {
            return true;
        }
        return false;
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb9.c():void");
    }

    public final void d() {
        boolean z;
        if (this.a && isAttachedToWindow()) {
            z = true;
        } else {
            z = false;
        }
        if (this.f0 != z) {
            this.f0 = z;
            gc9 gc9Var = this.e0;
            if (z) {
                gc9Var.b++;
                return;
            }
            gc9Var.b = Math.max(0, gc9Var.b - 1);
            if (gc9Var.b == 0) {
                gc9Var.t = 0.0d;
                ec9 ec9Var = gc9Var.u;
                ec9Var.c = 0.0d;
                ec9Var.b = 0.0d;
                ec9Var.a = 0.0d;
                ec9Var.f = 0;
            }
            setAvatarBeat(1.0f);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.M3 && ((Long) objArr[0]).longValue() == this.d) {
            c();
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r78) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb9.dispatchDraw(android.graphics.Canvas):void");
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        u79 u79Var = this.n;
        if (u79Var == null) {
            u79 u79Var2 = new u79((byte) 1, getContext(), this);
            this.n = u79Var2;
            return u79Var2;
        }
        return u79Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        u79 u79Var = this.n;
        if (u79Var != null) {
            u79Var.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        int i = 0;
        if (an.x0() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        e38.f(this.c).b(this, e38.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pb9 pb9Var = (pb9) obj;
            pb9Var.l.b(this);
            pa9 pa9Var = pb9Var.x;
            if (pa9Var != null) {
                pa9Var.a.b(this);
            }
        }
        c();
        d();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e38.f(this.c).n(this, e38.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pb9 pb9Var = (pb9) obj;
            pb9Var.l.o(this);
            pa9 pa9Var = pb9Var.x;
            if (pa9Var != null) {
                pa9Var.a.o(this);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pb9 pb9Var;
        pb9 pb9Var2;
        pb9 pb9Var3;
        if (this.h && !this.a) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.P;
                if (i < arrayList.size()) {
                    if (((pb9) arrayList.get(i)).n.contains(x, y)) {
                        pb9Var = (pb9) arrayList.get(i);
                        break;
                    }
                    i++;
                } else {
                    pb9Var = null;
                    break;
                }
            }
            if (motionEvent.getAction() == 0) {
                this.G0 = pb9Var;
                if (pb9Var != null) {
                    pb9Var.o.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                pb9 pb9Var4 = this.G0;
                if (pb9Var4 != pb9Var && pb9Var4 != null) {
                    pb9Var4.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.G0 != null) {
                    g31.u(getContext(), "https://t.me/nft/" + pb9Var3.e);
                    this.G0.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 3 && (pb9Var2 = this.G0) != null) {
                pb9Var2.o.c(false);
                this.G0 = null;
            }
            if (this.G0 != null) {
                return true;
            }
        }
        return false;
    }

    public void setActionBarActionMode(float f) {
        this.x = f;
        invalidate();
    }

    public void setActive(boolean z) {
        this.h = z;
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        u79 u79Var = this.n;
        if (u79Var != null) {
            u79Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 33 && pxa.o() >= 2 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a = z2;
        d();
    }

    public void setClubColor(IntSupplier intSupplier) {
        this.g0 = intSupplier;
    }

    public void setExpandCoords(float f) {
        this.J = f;
        invalidate();
    }

    public void setExpandProgress(float f) {
        if (this.r != f) {
            this.r = f;
            invalidate();
        }
    }

    public void setLensBackground(qb9 qb9Var) {
        this.t0 = qb9Var;
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.M == f) {
            return;
        }
        this.M = f;
        invalidate();
    }
}
