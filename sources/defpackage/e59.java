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
public final class e59 extends View implements tw7 {
    public static final float[] E0 = new float[128];
    public float A0;
    public float B0;
    public VelocityTracker C0;
    public c59 D0;
    public float E;
    public float F;
    public float G;
    public float H;
    public final gn I;
    public float J;
    public r8b K;
    public final ArrayList L;
    public final ArrayList M;
    public final HashSet N;
    public int O;
    public final DecelerateInterpolator P;
    public final LinearInterpolator Q;
    public final ArrayList R;
    public boolean S;
    public final a49 T;
    public final float[] U;
    public long V;
    public float W;
    public boolean a;
    public float a0;
    public boolean b;
    public final u59 b0;
    public final int c;
    public boolean c0;
    public final long d;
    public IntSupplier d0;
    public final bm6 e;
    public double e0;
    public final z09 f;
    public double f0;
    public float g0;
    public boolean h;
    public float h0;
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public Object m0;
    public g19 n;
    public final float[] n0;
    public final float[] o0;
    public int p0;
    public d59 q0;
    public float r;
    public o05 r0;
    public float s;
    public o05 s0;
    public float t0;
    public float u0;
    public float v0;
    public boolean w;
    public float w0;
    public float x;
    public boolean x0;
    public float y;
    public boolean y0;
    public boolean z0;

    public e59(Context context, int i, long j, bm6 bm6Var, z09 z09Var) {
        super(context);
        boolean z;
        if (Build.VERSION.SDK_INT >= 33 && hqa.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.h = true;
        this.I = new gn(this, 0L, 350L, a73.h);
        this.J = 1.0f;
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new HashSet();
        this.P = new DecelerateInterpolator();
        this.Q = new LinearInterpolator();
        this.R = new ArrayList();
        this.T = new a49();
        this.U = new float[2];
        this.b0 = u59.x;
        this.i0 = 1.0f;
        this.n0 = new float[112];
        this.o0 = new float[112];
        this.c = i;
        this.d = j;
        this.e = bm6Var;
        this.f = z09Var;
    }

    private void setAvatarBeat(float f) {
        float width;
        if (this.i0 != f) {
            this.i0 = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            float f2 = 0.0f;
            z09 z09Var = this.f;
            if (i == 0) {
                width = 0.0f;
            } else {
                width = z09Var.getWidth() / 2.0f;
            }
            z09Var.setPivotX(width);
            if (i != 0) {
                f2 = z09Var.getHeight() / 2.0f;
            }
            z09Var.setPivotY(f2);
            z09Var.setScaleX(f);
            z09Var.setScaleY(f);
        }
    }

    public final void a(android.graphics.Canvas r56, boolean r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e59.a(android.graphics.Canvas, boolean):void");
    }

    public final boolean b(float f, float f2) {
        if (this.a && this.h && this.S && getVisibility() == 0 && getAlpha() >= 1.0f && this.r <= 0.0f && this.s >= 1.0f && f2 <= this.G && Math.abs(f - this.t0) <= this.v0 && Math.abs(f2 - this.u0) <= this.w0) {
            return true;
        }
        return false;
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e59.c():void");
    }

    public final void d() {
        boolean z;
        if (this.a && isAttachedToWindow()) {
            z = true;
        } else {
            z = false;
        }
        if (this.c0 != z) {
            this.c0 = z;
            u59 u59Var = this.b0;
            if (z) {
                u59Var.b++;
                return;
            }
            u59Var.b = Math.max(0, u59Var.b - 1);
            if (u59Var.b == 0) {
                u59Var.t = 0.0d;
                s59 s59Var = u59Var.u;
                s59Var.c = 0.0d;
                s59Var.b = 0.0d;
                s59Var.a = 0.0d;
                s59Var.f = 0;
            }
            setAvatarBeat(1.0f);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.M3 && ((Long) objArr[0]).longValue() == this.d) {
            c();
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r78) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e59.dispatchDraw(android.graphics.Canvas):void");
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        g19 g19Var = this.n;
        if (g19Var == null) {
            g19 g19Var2 = new g19((byte) 1, getContext(), this);
            this.n = g19Var2;
            return g19Var2;
        }
        return g19Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        g19 g19Var = this.n;
        if (g19Var != null) {
            g19Var.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        int i = 0;
        if (bm.x0() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        xw7.f(this.c).b(this, xw7.M3);
        ArrayList arrayList = this.M;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c59 c59Var = (c59) obj;
            c59Var.l.b(this);
            c49 c49Var = c59Var.x;
            if (c49Var != null) {
                c49Var.a.b(this);
            }
        }
        c();
        d();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        xw7.f(this.c).n(this, xw7.M3);
        ArrayList arrayList = this.M;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c59 c59Var = (c59) obj;
            c59Var.l.o(this);
            c49 c49Var = c59Var.x;
            if (c49Var != null) {
                c49Var.a.o(this);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        c59 c59Var;
        c59 c59Var2;
        c59 c59Var3;
        if (this.h && !this.a) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.M;
                if (i < arrayList.size()) {
                    if (((c59) arrayList.get(i)).n.contains(x, y)) {
                        c59Var = (c59) arrayList.get(i);
                        break;
                    }
                    i++;
                } else {
                    c59Var = null;
                    break;
                }
            }
            if (motionEvent.getAction() == 0) {
                this.D0 = c59Var;
                if (c59Var != null) {
                    c59Var.o.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                c59 c59Var4 = this.D0;
                if (c59Var4 != c59Var && c59Var4 != null) {
                    c59Var4.o.c(false);
                    this.D0 = null;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.D0 != null) {
                    s11.u(getContext(), "https://t.me/nft/" + c59Var3.e);
                    this.D0.o.c(false);
                    this.D0 = null;
                }
            } else if (motionEvent.getAction() == 3 && (c59Var2 = this.D0) != null) {
                c59Var2.o.c(false);
                this.D0 = null;
            }
            if (this.D0 != null) {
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
        g19 g19Var = this.n;
        if (g19Var != null) {
            g19Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 33 && hqa.o() >= 2 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a = z2;
        d();
    }

    public void setClubColor(IntSupplier intSupplier) {
        this.d0 = intSupplier;
    }

    public void setExpandCoords(float f) {
        this.G = f;
        invalidate();
    }

    public void setExpandProgress(float f) {
        if (this.r != f) {
            this.r = f;
            invalidate();
        }
    }

    public void setLensBackground(d59 d59Var) {
        this.q0 = d59Var;
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.J == f) {
            return;
        }
        this.J = f;
        invalidate();
    }
}
