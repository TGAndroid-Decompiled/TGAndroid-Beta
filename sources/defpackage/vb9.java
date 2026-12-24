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
public final class vb9 extends View implements f38 {
    public static final float[] H0 = new float[128];
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public float D0;
    public float E0;
    public VelocityTracker F0;
    public tb9 G0;
    public float H;
    public float I;
    public float J;
    public float K;
    public final io L;
    public float M;
    public pgb N;
    public final ArrayList O;
    public final ArrayList P;
    public final HashSet Q;
    public int R;
    public final DecelerateInterpolator S;
    public final LinearInterpolator T;
    public final ArrayList U;
    public boolean V;
    public final ra9 W;
    public boolean a;
    public final float[] a0;
    public boolean b;
    public long b0;
    public final int c;
    public float c0;
    public final long d;
    public float d0;
    public final if6 e;
    public final kc9 e0;
    public final q79 f;
    public boolean f0;
    public IntSupplier g0;
    public boolean h;
    public double h0;
    public double i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public x79 n;
    public float n0;
    public float o0;
    public Object p0;
    public final float[] q0;
    public float r;
    public final float[] r0;
    public float s;
    public int s0;
    public ub9 t0;
    public p55 u0;
    public p55 v0;
    public boolean w;
    public float w0;
    public float x;
    public float x0;
    public float y;
    public float y0;
    public float z0;

    public vb9(Context context, int i, long j, if6 if6Var, q79 q79Var) {
        super(context);
        boolean z;
        if (Build.VERSION.SDK_INT >= 33 && yxa.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.h = true;
        this.L = new io(this, 0L, 350L, m93.h);
        this.M = 1.0f;
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new HashSet();
        this.S = new DecelerateInterpolator();
        this.T = new LinearInterpolator();
        this.U = new ArrayList();
        this.W = new ra9();
        this.a0 = new float[2];
        this.e0 = kc9.x;
        this.l0 = 1.0f;
        this.q0 = new float[112];
        this.r0 = new float[112];
        this.c = i;
        this.d = j;
        this.e = if6Var;
        this.f = q79Var;
    }

    private void setAvatarBeat(float f) {
        float width;
        if (this.l0 != f) {
            this.l0 = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            float f2 = 0.0f;
            q79 q79Var = this.f;
            if (i == 0) {
                width = 0.0f;
            } else {
                width = q79Var.getWidth() / 2.0f;
            }
            q79Var.setPivotX(width);
            if (i != 0) {
                f2 = q79Var.getHeight() / 2.0f;
            }
            q79Var.setPivotY(f2);
            q79Var.setScaleX(f);
            q79Var.setScaleY(f);
        }
    }

    public final void a(android.graphics.Canvas r56, boolean r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vb9.a(android.graphics.Canvas, boolean):void");
    }

    public final boolean b(float f, float f2) {
        if (this.a && this.h && this.V && getVisibility() == 0 && getAlpha() >= 1.0f && this.r <= 0.0f && this.s >= 1.0f && f2 <= this.J && Math.abs(f - this.w0) <= this.y0 && Math.abs(f2 - this.x0) <= this.z0) {
            return true;
        }
        return false;
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vb9.c():void");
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
            kc9 kc9Var = this.e0;
            if (z) {
                kc9Var.b++;
                return;
            }
            kc9Var.b = Math.max(0, kc9Var.b - 1);
            if (kc9Var.b == 0) {
                kc9Var.t = 0.0d;
                ic9 ic9Var = kc9Var.u;
                ic9Var.c = 0.0d;
                ic9Var.b = 0.0d;
                ic9Var.a = 0.0d;
                ic9Var.f = 0;
            }
            setAvatarBeat(1.0f);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.M3 && ((Long) objArr[0]).longValue() == this.d) {
            c();
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r78) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vb9.dispatchDraw(android.graphics.Canvas):void");
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        x79 x79Var = this.n;
        if (x79Var == null) {
            x79 x79Var2 = new x79((byte) 1, getContext(), this);
            this.n = x79Var2;
            return x79Var2;
        }
        return x79Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        x79 x79Var = this.n;
        if (x79Var != null) {
            x79Var.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        int i = 0;
        if (cn.x0() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        j38.f(this.c).b(this, j38.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tb9 tb9Var = (tb9) obj;
            tb9Var.l.b(this);
            ta9 ta9Var = tb9Var.x;
            if (ta9Var != null) {
                ta9Var.a.b(this);
            }
        }
        c();
        d();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        j38.f(this.c).n(this, j38.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tb9 tb9Var = (tb9) obj;
            tb9Var.l.o(this);
            ta9 ta9Var = tb9Var.x;
            if (ta9Var != null) {
                ta9Var.a.o(this);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tb9 tb9Var;
        tb9 tb9Var2;
        tb9 tb9Var3;
        if (this.h && !this.a) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.P;
                if (i < arrayList.size()) {
                    if (((tb9) arrayList.get(i)).n.contains(x, y)) {
                        tb9Var = (tb9) arrayList.get(i);
                        break;
                    }
                    i++;
                } else {
                    tb9Var = null;
                    break;
                }
            }
            if (motionEvent.getAction() == 0) {
                this.G0 = tb9Var;
                if (tb9Var != null) {
                    tb9Var.o.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                tb9 tb9Var4 = this.G0;
                if (tb9Var4 != tb9Var && tb9Var4 != null) {
                    tb9Var4.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.G0 != null) {
                    m31.u(getContext(), "https://t.me/nft/" + tb9Var3.e);
                    this.G0.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 3 && (tb9Var2 = this.G0) != null) {
                tb9Var2.o.c(false);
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
        x79 x79Var = this.n;
        if (x79Var != null) {
            x79Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 33 && yxa.o() >= 2 && z) {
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

    public void setLensBackground(ub9 ub9Var) {
        this.t0 = ub9Var;
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.M == f) {
            return;
        }
        this.M = f;
        invalidate();
    }
}
