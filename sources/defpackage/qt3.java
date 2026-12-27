package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import org.telegram.ui.Components.a;
import org.telegram.ui.Components.e;
public final class qt3 extends View {
    public final Matrix A0;
    public boolean B0;
    public final float[] C0;
    public boolean D0;
    public float E0;
    public float F0;
    public float G0;
    public boolean H;
    public int H0;
    public final go I;
    public long I0;
    public final go J;
    public long J0;
    public final go K;
    public long K0;
    public final go L;
    public long L0;
    public final go M;
    public Drawable M0;
    public final go N;
    public final int[] N0;
    public int O;
    public boolean O0;
    public float P;
    public final go P0;
    public float Q;
    public final go Q0;
    public float R;
    public final go R0;
    public final float[] S;
    public final Paint S0;
    public int T;
    public final RectF T0;
    public boolean U;
    public long U0;
    public float V;
    public final Matrix V0;
    public float W;
    public final SparseArray W0;
    public final Paint X0;
    public ot3 Y0;
    public eo0 Z0;
    public final nt3 a;
    public final Paint a0;
    private final Path a1;
    public oz1 b;
    private final Path b0;
    public Paint b1;
    public a c;
    public qj9 c0;
    public float c1;
    public final Paint d;
    public int d0;
    public float d1;
    public final Paint e;
    public final Paint e0;
    public long e1;
    public final Paint f;
    public final Paint f0;
    public long f1;
    public final Paint g0;
    public pt3 g1;
    public final Paint h;
    public final Paint h0;
    public int h1;
    public final Paint i0;
    public int i1;
    public final go j0;
    public int j1;
    public final go k0;
    public int k1;
    public float l0;
    public int l1;
    public float m0;
    public boolean m1;
    public final Drawable n;
    public float n0;
    public final o1 n1;
    public boolean o0;
    public boolean o1;
    public final RectF p0;
    public float p1;
    public final RectF q0;
    public float q1;
    public final RectF r;
    public final int[] r0;
    public final RectF s;
    public boolean s0;
    public int t0;
    public int u0;
    public LinearGradient v0;
    public final RectF w;
    public RadialGradient w0;
    public final float[] x;
    public LinearGradient x0;
    public boolean y;
    public final Paint y0;
    public final Paint z0;

    public qt3(Context context, nt3 nt3Var) {
        super(context);
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = new Paint(1);
        this.f = new Paint(1);
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.r = new RectF();
        this.s = new RectF();
        this.w = new RectF();
        this.x = new float[2];
        d93 d93Var = d93.g;
        this.I = new go(this, 0L, 220L, d93Var);
        d93 d93Var2 = d93.h;
        this.J = new go(this, 0L, 320L, d93Var2);
        d93 d93Var3 = d93.j;
        this.K = new go(this, 0L, 200L, d93Var3);
        this.L = new go(this, 0L, 300L, d93Var2);
        this.M = new go(this, 0L, 200L, d93Var3);
        this.N = new go(this, 0L, 160L, d93Var2);
        this.O = 0;
        this.S = new float[3];
        this.T = -1;
        this.a0 = new Paint(1);
        this.b0 = new Path();
        this.e0 = new Paint(1);
        this.f0 = new Paint(1);
        this.g0 = new Paint(1);
        this.h0 = new Paint(1);
        this.i0 = new Paint(1);
        this.j0 = new go(this, 0L, 320L, new d93(0.25d, 0.1d, 0.25d, 1.0d));
        this.k0 = new go(this, 0L, 150L, d93Var);
        this.p0 = new RectF();
        this.q0 = new RectF();
        this.r0 = new int[2];
        this.y0 = new Paint(1);
        this.z0 = new Paint(1);
        this.A0 = new Matrix();
        this.C0 = new float[5];
        this.N0 = new int[2];
        this.P0 = new go(this, 0L, 220L, d93Var);
        this.Q0 = new go(this, 0L, 420L, d93Var3);
        this.R0 = new go(this, 0L, 260L, d93Var);
        this.S0 = new Paint(1);
        this.T0 = new RectF();
        this.V0 = new Matrix();
        this.W0 = new SparseArray();
        this.X0 = new Paint(1);
        this.a1 = new Path();
        this.h1 = -15820126;
        this.i1 = -14910766;
        this.j1 = -14910766;
        this.k1 = -7696492;
        this.l1 = -1726275033;
        this.n1 = new o1(this, (byte) 24);
        this.a = nt3Var;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(an.O(2.0f));
        paint2.setColor(-1);
        Drawable e = w50.e(context, 2131232725);
        this.n = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final boolean a(View view, float[] fArr) {
        if (view != null && view.getWidth() != 0) {
            float width = view.getWidth() / 2.0f;
            float height = view.getHeight() / 2.0f;
            ViewParent parent = getParent();
            while (view != null) {
                if (view != parent) {
                    width += view.getTranslationX() + view.getLeft();
                    height += view.getTranslationY() + view.getTop();
                    ViewParent parent2 = view.getParent();
                    if (parent2 instanceof View) {
                        view = (View) parent2;
                    } else {
                        view = null;
                    }
                } else {
                    fArr[0] = width - getLeft();
                    fArr[1] = height - getTop();
                    return true;
                }
            }
        }
        return false;
    }

    public final int b(int i) {
        if (this.s0) {
            return g(i);
        }
        float max = Math.max(0.0f, Math.min(1.0f, this.d1)) * st3.c(11);
        int i2 = (max > 0.004f ? 1 : (max == 0.004f ? 0 : -1));
        int i3 = this.l1;
        if (i2 <= 0) {
            return i3;
        }
        return gr2.f(max, i3, gr2.f(0.5f, i, this.j1) | (-16777216));
    }

    public final void c(Canvas canvas, float f, float f2, float f3, float f4, int i, float f5) {
        if (f5 <= 0.01f) {
            return;
        }
        int i2 = (i & 16316664) | (-16777216);
        SparseArray sparseArray = this.W0;
        SweepGradient sweepGradient = (SweepGradient) sparseArray.get(i2);
        if (sweepGradient == null) {
            int i3 = 16777215 & i2;
            SweepGradient sweepGradient2 = new SweepGradient(0.0f, 0.0f, new int[]{i3, i2, i3, i3}, new float[]{0.0f, 0.19444445f, 0.3888889f, 1.0f});
            if (sparseArray.size() > 256) {
                sparseArray.clear();
            }
            sparseArray.put(i2, sweepGradient2);
            sweepGradient = sweepGradient2;
        }
        float f6 = f4 - 70.0f;
        Matrix matrix = this.V0;
        matrix.setRotate(f6);
        matrix.postTranslate(f, f2);
        sweepGradient.setLocalMatrix(matrix);
        Paint paint = this.X0;
        paint.setShader(sweepGradient);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setStrokeWidth(Math.max(1.0f, an.O(1.1f)));
        paint.setColor(-1);
        paint.setAlpha((int) (Math.min(1.0f, f5) * 255.0f));
        RectF rectF = this.w;
        rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
        canvas.drawArc(rectF, f6, 140.0f, false, paint);
        paint.setShader(null);
    }

    public final void d(android.graphics.Canvas r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qt3.d(android.graphics.Canvas):void");
    }

    public final void e() {
        this.y = false;
        this.H = false;
        this.I.f(true, 0.0f);
        this.J.f(true, 0.0f);
        setVisibility(8);
    }

    public final int f(float f, float f2) {
        if (this.o0) {
            RectF rectF = this.p0;
            if (!rectF.isEmpty() && this.j0.c > 0.7f && rectF.contains(f, f2)) {
                return 1;
            }
        }
        if (this.I.c >= 0.6f && this.y) {
            RectF rectF2 = this.r;
            if (!rectF2.isEmpty() && this.H && rectF2.contains(f, f2)) {
                return 0;
            }
            if (this.s.contains(f, f2)) {
                return 2;
            }
        }
        return -1;
    }

    public final int g(int i) {
        if (this.s0) {
            return gr2.f(0.4f, i, -1);
        }
        return gr2.f(st3.c(11), this.k1, gr2.f(0.5f, i, this.j1));
    }

    public int getRightMode() {
        return this.O;
    }

    public final void h() {
        if (!this.m1 && isAttachedToWindow()) {
            this.m1 = true;
            postOnAnimation(this.n1);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            h();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.n1);
        this.m1 = false;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r71) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qt3.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.y) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.T = f(motionEvent.getX(), motionEvent.getY());
                invalidate();
                if (this.T < 0) {
                    return false;
                }
            } else if (actionMasked == 1) {
                int f = f(motionEvent.getX(), motionEvent.getY());
                int i = this.T;
                this.T = -1;
                invalidate();
                if (i >= 0 && i == f) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    nt3 nt3Var = this.a;
                    if (i == 0) {
                        nt3Var.v();
                    } else if (i == 1) {
                        nt3Var.w();
                    } else {
                        e eVar = nt3Var.f;
                        byte b = nt3Var.r;
                        if (b == 1) {
                            Editable text = eVar.a.I0.getText();
                            if (nt3Var.s.getRightMode() == 2 || (text != null && ((nt3Var.z() > 0 || nt3Var.R > 0) && text.toString().trim().length() > 0))) {
                                nt3Var.E();
                            }
                        } else if (b == 3) {
                            eVar.a.K1();
                        }
                    }
                }
            } else {
                if (actionMasked == 3) {
                    this.T = -1;
                    invalidate();
                }
                if (this.T < 0) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0 && getVisibility() == 0) {
            h();
        }
    }

    public void setBorderColorSource(ot3 ot3Var) {
        this.Y0 = ot3Var;
    }

    public void setBubbleProvider(pt3 pt3Var) {
        this.g1 = pt3Var;
    }

    public void setCancelShown(boolean z) {
        this.H = z;
        if (!z) {
            this.U = false;
        }
        invalidate();
    }

    public void setDayIconBase(int i) {
        this.k1 = (-16777216) | i;
        this.l1 = i;
    }

    public void setHandOff(boolean z) {
        this.o1 = z;
        invalidate();
    }

    public void setLevel(float f) {
        this.Q = f;
    }

    public void setRightMode(int i) {
        if (this.O == i) {
            return;
        }
        this.O = i;
        invalidate();
    }

    public void setSendIconColor(int i) {
        this.n.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
    }

    public void setShown(boolean z) {
        float f;
        if (this.y == z && this.H == z) {
            return;
        }
        this.y = z;
        this.H = z;
        if (z) {
            setVisibility(0);
            h();
            this.J.f(true, 0.0f);
            this.O0 = false;
            this.o1 = false;
            this.P0.f(true, 0.0f);
            this.J0 = 0L;
            if (this.D0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.I.f(true, f);
            this.O = 0;
            this.K.f(true, 1.0f);
            this.L.f(true, 0.0f);
            this.M.f(true, 0.0f);
        }
        invalidate();
    }

    public void setStopGlass(eo0 eo0Var) {
        this.Z0 = eo0Var;
        if (eo0Var != null) {
            eo0Var.s(0.0f);
            eo0Var.a0 = 0.0f;
        }
    }

    public void setStopIsland(boolean z) {
        if (this.o0 == z) {
            return;
        }
        this.o0 = z;
        go goVar = this.j0;
        if (z) {
            goVar.f(true, 0.0f);
            this.k0.f(true, 0.0f);
        } else {
            float f = goVar.c;
            this.l0 = f;
            goVar.f(true, f);
        }
        invalidate();
    }
}
