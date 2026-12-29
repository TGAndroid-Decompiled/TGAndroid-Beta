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
public final class o49 extends View implements ax7 {
    public static final float[] H0 = new float[128];
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public float D0;
    public float E0;
    public VelocityTracker F0;
    public m49 G0;
    public float H;
    public float I;
    public float J;
    public float K;
    public final sn L;
    public float M;
    public y6b N;
    public final ArrayList O;
    public final ArrayList P;
    public final HashSet Q;
    public int R;
    public final DecelerateInterpolator S;
    public final LinearInterpolator T;
    public final ArrayList U;
    public boolean V;
    public final l39 W;
    public boolean a;
    public final float[] a0;
    public boolean b;
    public long b0;
    public final int c;
    public float c0;
    public final long d;
    public float d0;
    public final tx5 e;
    public final d59 e0;
    public final p09 f;
    public boolean f0;
    public IntSupplier g0;
    public boolean h;
    public double h0;
    public double i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public vv8 n;
    public float n0;
    public float o0;
    public Object p0;
    public final float[] q0;
    public float r;
    public final float[] r0;
    public float s;
    public int s0;
    public n49 t0;
    public k15 u0;
    public k15 v0;
    public boolean w;
    public float w0;
    public float x;
    public float x0;
    public float y;
    public float y0;
    public float z0;

    public o49(Context context, int i, long j, tx5 tx5Var, p09 p09Var) {
        super(context);
        boolean z;
        if (Build.VERSION.SDK_INT >= 33 && apa.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.h = true;
        this.L = new sn(this, 0L, 350L, i63.h);
        this.M = 1.0f;
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new HashSet();
        this.S = new DecelerateInterpolator();
        this.T = new LinearInterpolator();
        this.U = new ArrayList();
        this.W = new l39();
        this.a0 = new float[2];
        this.e0 = d59.x;
        this.l0 = 1.0f;
        this.q0 = new float[112];
        this.r0 = new float[112];
        this.c = i;
        this.d = j;
        this.e = tx5Var;
        this.f = p09Var;
    }

    private void setAvatarBeat(float f) {
        float width;
        if (this.l0 != f) {
            this.l0 = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            float f2 = 0.0f;
            p09 p09Var = this.f;
            if (i == 0) {
                width = 0.0f;
            } else {
                width = p09Var.getWidth() / 2.0f;
            }
            p09Var.setPivotX(width);
            if (i != 0) {
                f2 = p09Var.getHeight() / 2.0f;
            }
            p09Var.setPivotY(f2);
            p09Var.setScaleX(f);
            p09Var.setScaleY(f);
        }
    }

    public final void a(android.graphics.Canvas r56, boolean r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o49.a(android.graphics.Canvas, boolean):void");
    }

    public final boolean b(float f, float f2) {
        if (this.a && this.h && this.V && getVisibility() == 0 && getAlpha() >= 1.0f && this.r <= 0.0f && this.s >= 1.0f && f2 <= this.J && Math.abs(f - this.w0) <= this.y0 && Math.abs(f2 - this.x0) <= this.z0) {
            return true;
        }
        return false;
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o49.c():void");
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
            d59 d59Var = this.e0;
            if (z) {
                d59Var.b++;
                return;
            }
            d59Var.b = Math.max(0, d59Var.b - 1);
            if (d59Var.b == 0) {
                d59Var.t = 0.0d;
                b59 b59Var = d59Var.u;
                b59Var.c = 0.0d;
                b59Var.b = 0.0d;
                b59Var.a = 0.0d;
                b59Var.f = 0;
            }
            setAvatarBeat(1.0f);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.M3 && ((Long) objArr[0]).longValue() == this.d) {
            c();
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r78) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o49.dispatchDraw(android.graphics.Canvas):void");
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        vv8 vv8Var = this.n;
        if (vv8Var == null) {
            vv8 vv8Var2 = new vv8((byte) 2, getContext(), this);
            this.n = vv8Var2;
            return vv8Var2;
        }
        return vv8Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        vv8 vv8Var = this.n;
        if (vv8Var != null) {
            vv8Var.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        int i = 0;
        if (nm.x0() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        ex7.f(this.c).b(this, ex7.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m49 m49Var = (m49) obj;
            m49Var.l.b(this);
            n39 n39Var = m49Var.x;
            if (n39Var != null) {
                n39Var.a.b(this);
            }
        }
        c();
        d();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        ex7.f(this.c).n(this, ex7.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m49 m49Var = (m49) obj;
            m49Var.l.o(this);
            n39 n39Var = m49Var.x;
            if (n39Var != null) {
                n39Var.a.o(this);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        m49 m49Var;
        m49 m49Var2;
        m49 m49Var3;
        if (this.h && !this.a) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.P;
                if (i < arrayList.size()) {
                    if (((m49) arrayList.get(i)).n.contains(x, y)) {
                        m49Var = (m49) arrayList.get(i);
                        break;
                    }
                    i++;
                } else {
                    m49Var = null;
                    break;
                }
            }
            if (motionEvent.getAction() == 0) {
                this.G0 = m49Var;
                if (m49Var != null) {
                    m49Var.o.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                m49 m49Var4 = this.G0;
                if (m49Var4 != m49Var && m49Var4 != null) {
                    m49Var4.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.G0 != null) {
                    f21.u(getContext(), "https://t.me/nft/" + m49Var3.e);
                    this.G0.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 3 && (m49Var2 = this.G0) != null) {
                m49Var2.o.c(false);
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
        vv8 vv8Var = this.n;
        if (vv8Var != null) {
            vv8Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 33 && apa.o() >= 2 && z) {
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

    public void setLensBackground(n49 n49Var) {
        this.t0 = n49Var;
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.M == f) {
            return;
        }
        this.M = f;
        invalidate();
    }
}
