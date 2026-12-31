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
public final class iz8 extends View implements ss7 {
    public static final float[] H0 = new float[128];
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public float D0;
    public float E0;
    public VelocityTracker F0;
    public gz8 G0;
    public float H;
    public float I;
    public float J;
    public float K;
    public final un L;
    public float M;
    public c0b N;
    public final ArrayList O;
    public final ArrayList P;
    public final HashSet Q;
    public int R;
    public final DecelerateInterpolator S;
    public final LinearInterpolator T;
    public final ArrayList U;
    public boolean V;
    public final gy8 W;
    public boolean a;
    public final float[] a0;
    public boolean b;
    public long b0;
    public final int c;
    public float c0;
    public final long d;
    public float d0;
    public final ju5 e;
    public final xz8 e0;
    public final ov8 f;
    public boolean f0;
    public IntSupplier g0;
    public boolean h;
    public double h0;
    public double i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public ti8 n;
    public float n0;
    public float o0;
    public Object p0;
    public final float[] q0;
    public float r;
    public final float[] r0;
    public float s;
    public int s0;
    public hz8 t0;
    public uy4 u0;
    public uy4 v0;
    public boolean w;
    public float w0;
    public float x;
    public float x0;
    public float y;
    public float y0;
    public float z0;

    public iz8(Context context, int i, long j, ju5 ju5Var, ov8 ov8Var) {
        super(context);
        boolean z;
        if (Build.VERSION.SDK_INT >= 33 && oia.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.h = true;
        this.L = new un(this, 0L, 350L, t43.h);
        this.M = 1.0f;
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new HashSet();
        this.S = new DecelerateInterpolator();
        this.T = new LinearInterpolator();
        this.U = new ArrayList();
        this.W = new gy8();
        this.a0 = new float[2];
        this.e0 = xz8.x;
        this.l0 = 1.0f;
        this.q0 = new float[112];
        this.r0 = new float[112];
        this.c = i;
        this.d = j;
        this.e = ju5Var;
        this.f = ov8Var;
    }

    private void setAvatarBeat(float f) {
        float width;
        if (this.l0 != f) {
            this.l0 = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            float f2 = 0.0f;
            ov8 ov8Var = this.f;
            if (i == 0) {
                width = 0.0f;
            } else {
                width = ov8Var.getWidth() / 2.0f;
            }
            ov8Var.setPivotX(width);
            if (i != 0) {
                f2 = ov8Var.getHeight() / 2.0f;
            }
            ov8Var.setPivotY(f2);
            ov8Var.setScaleX(f);
            ov8Var.setScaleY(f);
        }
    }

    public final void a(android.graphics.Canvas r56, boolean r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz8.a(android.graphics.Canvas, boolean):void");
    }

    public final boolean b(float f, float f2) {
        if (this.a && this.h && this.V && getVisibility() == 0 && getAlpha() >= 1.0f && this.r <= 0.0f && this.s >= 1.0f && f2 <= this.J && Math.abs(f - this.w0) <= this.y0 && Math.abs(f2 - this.x0) <= this.z0) {
            return true;
        }
        return false;
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz8.c():void");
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
            xz8 xz8Var = this.e0;
            if (z) {
                xz8Var.b++;
                return;
            }
            xz8Var.b = Math.max(0, xz8Var.b - 1);
            if (xz8Var.b == 0) {
                xz8Var.t = 0.0d;
                vz8 vz8Var = xz8Var.u;
                vz8Var.c = 0.0d;
                vz8Var.b = 0.0d;
                vz8Var.a = 0.0d;
                vz8Var.f = 0;
            }
            setAvatarBeat(1.0f);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.M3 && ((Long) objArr[0]).longValue() == this.d) {
            c();
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r78) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz8.dispatchDraw(android.graphics.Canvas):void");
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        ti8 ti8Var = this.n;
        if (ti8Var == null) {
            ti8 ti8Var2 = new ti8((byte) 3, getContext(), this);
            this.n = ti8Var2;
            return ti8Var2;
        }
        return ti8Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ti8 ti8Var = this.n;
        if (ti8Var != null) {
            ti8Var.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        int i = 0;
        if (pm.x0() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        ws7.f(this.c).b(this, ws7.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gz8 gz8Var = (gz8) obj;
            gz8Var.l.b(this);
            iy8 iy8Var = gz8Var.x;
            if (iy8Var != null) {
                iy8Var.a.b(this);
            }
        }
        c();
        d();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        ws7.f(this.c).n(this, ws7.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gz8 gz8Var = (gz8) obj;
            gz8Var.l.o(this);
            iy8 iy8Var = gz8Var.x;
            if (iy8Var != null) {
                iy8Var.a.o(this);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gz8 gz8Var;
        gz8 gz8Var2;
        gz8 gz8Var3;
        if (this.h && !this.a) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.P;
                if (i < arrayList.size()) {
                    if (((gz8) arrayList.get(i)).n.contains(x, y)) {
                        gz8Var = (gz8) arrayList.get(i);
                        break;
                    }
                    i++;
                } else {
                    gz8Var = null;
                    break;
                }
            }
            if (motionEvent.getAction() == 0) {
                this.G0 = gz8Var;
                if (gz8Var != null) {
                    gz8Var.o.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                gz8 gz8Var4 = this.G0;
                if (gz8Var4 != gz8Var && gz8Var4 != null) {
                    gz8Var4.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.G0 != null) {
                    j4h.u(getContext(), "https://t.me/nft/" + gz8Var3.e);
                    this.G0.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 3 && (gz8Var2 = this.G0) != null) {
                gz8Var2.o.c(false);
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
        ti8 ti8Var = this.n;
        if (ti8Var != null) {
            ti8Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 33 && oia.o() >= 2 && z) {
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

    public void setLensBackground(hz8 hz8Var) {
        this.t0 = hz8Var;
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.M == f) {
            return;
        }
        this.M = f;
        invalidate();
    }
}
