package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class jx8 extends FrameLayout {
    public static final int V = 0;
    public RadialGradient H;
    public final Matrix I;
    public final Paint J;
    public int K;
    public int L;
    public final cn M;
    public final un N;
    public boolean O;
    public boolean P;
    public final Paint Q;
    public final RectF R;
    public boolean S;
    public boolean T;
    public final ProfileActivity U;
    public int a;
    public final Paint b;
    public boolean c;
    public final un d;
    public int e;
    public int f;
    public final tm h;
    public final tm n;
    public int r;
    public int s;
    public int w;
    public float x;
    public float y;

    public jx8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.U = profileActivity;
        this.b = new Paint();
        t43 t43Var = t43.h;
        this.d = new un(350L, this, t43Var);
        this.h = new tm(this, 350L, t43Var);
        this.n = new tm(this, 350L, t43Var);
        this.I = new Matrix();
        this.J = new Paint(1);
        this.M = new cn(pm.M(20.0f), 13, this, false);
        this.N = new un(this, 0L, 440L, t43Var);
        new un(this, 0L, 440L, t43Var);
        this.Q = new Paint();
        this.R = new RectF();
        setWillNotDraw(false);
    }

    public final void a(wf7 wf7Var, boolean z) {
        ProfileActivity profileActivity = this.U;
        if (wf7Var != null) {
            this.c = true;
            this.e = wf7Var.c(ave.I.o());
            int d = wf7Var.d(ave.I.o());
            this.f = d;
            profileActivity.f1 = en2.f(0.25f, this.e, d);
            int i = wf7Var.a;
            if (i != 0) {
                this.K = i;
                this.L = ave.q1(0.45f, i);
            } else {
                this.K = w98.H0(this.e);
                this.L = ave.q1(0.15f, w98.H0(this.e));
            }
        } else {
            profileActivity.f1 = this.a;
            this.c = false;
            int i2 = ave.m8;
            if (pm.B(ave.u0(i2, profileActivity.D0)) > 0.8f) {
                this.K = -1;
                this.L = -1;
            } else {
                int i3 = (pm.B(ave.u0(i2, profileActivity.D0)) > 0.2f ? 1 : (pm.B(ave.u0(i2, profileActivity.D0)) == 0.2f ? 0 : -1));
                wue wueVar = profileActivity.D0;
                if (i3 < 0) {
                    this.K = ave.q1(0.5f, ave.a(0.02f, 0.25f, ave.u0(i2, wueVar)));
                    this.L = ave.q1(0.35f, ave.a(0.02f, 0.25f, ave.u0(i2, profileActivity.D0)));
                } else {
                    this.K = w98.H0(ave.u0(i2, wueVar));
                    this.L = ave.q1(0.15f, w98.H0(ave.u0(i2, profileActivity.D0)));
                }
            }
        }
        if (!z) {
            this.h.a(this.e, true);
            this.n.a(this.f, true);
        }
        invalidate();
    }

    public final void b(long j, boolean z) {
        cn cnVar = this.M;
        boolean z2 = true;
        cnVar.j(j, true);
        cnVar.k(Integer.valueOf(this.K));
        if (!this.O && (j == 0 || j == -1)) {
            z2 = false;
        }
        this.O = z2;
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.M.b();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        int i;
        boolean z;
        Canvas canvas2;
        float f;
        dv8 dv8Var;
        float f2;
        a aVar2;
        int i2;
        a aVar3;
        float f3;
        float f4;
        float f5;
        float f6;
        a aVar4;
        float f7;
        a aVar5;
        vm vmVar;
        j35 j35Var;
        boolean z2 = this.S;
        ProfileActivity profileActivity = this.U;
        if (!z2 && !this.T) {
            j35Var = ((e) profileActivity).glassEngine;
            j35Var.g();
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) profileActivity).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i = pm.m;
        } else {
            i = 0;
        }
        float f8 = currentActionBarHeight + i + profileActivity.T1 + profileActivity.X1;
        int i3 = (int) ((1.0f - profileActivity.i6) * f8);
        boolean z3 = true;
        if (profileActivity.R5 > 0.0f && i3 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), i3, (int) ((1.0f - profileActivity.R5) * 255.0f));
        }
        if (i3 != 0) {
            int i4 = this.a;
            Paint paint = this.b;
            paint.setColor(i4);
            int a = this.h.a(this.e, false);
            int a2 = this.n.a(this.f, false);
            du8 du8Var = profileActivity.d0;
            if (du8Var != null) {
                int i5 = this.L;
                boolean z4 = this.c;
                f2 = 1.0f;
                if (du8Var.T == null || du8Var.R != i5 || du8Var.S != z4) {
                    du8Var.R = i5;
                    du8Var.S = z4;
                    du8Var.g();
                }
            } else {
                f2 = 1.0f;
            }
            yz8 yz8Var = profileActivity.f0;
            if (yz8Var != null) {
                yz8Var.d(this.L, this.c);
            }
            rx8 rx8Var = profileActivity.a6;
            if (rx8Var != null) {
                int i6 = this.L;
                boolean z5 = this.c;
                if (rx8Var.j != i6 || rx8Var.k != z5) {
                    rx8Var.j = i6;
                    rx8Var.k = z5;
                    rx8Var.b();
                }
            }
            int width = getWidth() / 2;
            RadialGradient radialGradient = this.H;
            f = 0.0f;
            Paint paint2 = this.J;
            if (radialGradient != null && this.r == a && this.s == a2 && this.w == width) {
                f3 = 2.0f;
            } else {
                this.x = pm.M(96.0f) << 1;
                aVar2 = ((e) profileActivity).actionBar;
                if (aVar2.getOccupyStatusBar()) {
                    i2 = pm.m;
                } else {
                    i2 = 0;
                }
                aVar3 = ((e) profileActivity).actionBar;
                this.y = aVar3.getTranslationY() + ((a.getCurrentActionBarHeight() + i2) - (pm.p * 21.0f));
                this.w = width;
                float f9 = this.y;
                f3 = 2.0f;
                float f10 = this.x;
                this.s = a2;
                this.r = a;
                RadialGradient radialGradient2 = new RadialGradient(width, (f10 / 2.0f) + f9, f10, new int[]{a2, a}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.H = radialGradient2;
                radialGradient2.setLocalMatrix(this.I);
                paint2.setShader(this.H);
            }
            if (profileActivity.M1 == 0) {
                f4 = f2;
            } else {
                f4 = profileActivity.W1;
            }
            float e = this.d.e(this.c) * f4;
            if (e < f2) {
                f5 = 255.0f;
                f6 = f3;
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), i3, paint);
            } else {
                f5 = 255.0f;
                f6 = f3;
            }
            if (e > 0.0f) {
                paint2.setAlpha((int) (e * f5));
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), i3, paint2);
            } else {
                canvas2 = canvas;
            }
            if (this.O && !this.S) {
                boolean z6 = this.P;
                cn cnVar = this.M;
                if (!z6) {
                    if (cnVar != null) {
                        Drawable drawable = cnVar.f[0];
                        if ((drawable instanceof en) && (vmVar = ((en) drawable).k) != null && vmVar.B()) {
                            this.P = true;
                        }
                    }
                    z3 = false;
                }
                float e2 = this.N.e(z3);
                if ((!profileActivity.J1 || profileActivity.M1 != 2) && e2 > 0.0f && profileActivity.b0 != null) {
                    canvas2.save();
                    canvas2.clipRect(0, 0, getMeasuredWidth(), i3);
                    aVar4 = ((e) profileActivity).actionBar;
                    if (aVar4.getOccupyStatusBar()) {
                        f7 = pm.m;
                    } else {
                        f7 = 0.0f;
                    }
                    aVar5 = ((e) profileActivity).actionBar;
                    float x = vp1.x(aVar5.getHeight(), f7, f6, profileActivity.s2() + f7);
                    int measuredWidth = getMeasuredWidth();
                    float Q1 = profileActivity.Q1();
                    ju5 ju5Var = profileActivity.b0;
                    float[][] fArr = aua.a;
                    RectF rectF = pm.P;
                    rectF.set(ju5Var.getX(), ju5Var.getY(), (ju5Var.getScaleX() * ju5Var.getWidth()) + ju5Var.getX(), (ju5Var.getScaleY() * ju5Var.getHeight()) + ju5Var.getY());
                    canvas2 = canvas;
                    aua.c(canvas2, cnVar, measuredWidth, x, Q1, rectF, 1.0f);
                    canvas2.restore();
                }
            }
            lz1 lz1Var = profileActivity.v5;
            if (lz1Var != null) {
                a actionBar = ((e) lz1Var).getActionBar();
                t6 t6Var = actionBar.I;
                View view = (View) actionBar.getParent();
                if (t6Var != null && view != null) {
                    RectF rectF2 = this.R;
                    if (xrf.c(t6Var, view, rectF2)) {
                        int save = canvas2.save();
                        canvas2.translate(rectF2.left, rectF2.top);
                        canvas2.saveLayerAlpha(0.0f, 0.0f, t6Var.getMeasuredWidth(), t6Var.getMeasuredHeight(), (int) ((f2 - profileActivity.W1) * f5), 31);
                        t6Var.draw(canvas2);
                        canvas2.restoreToCount(save);
                    }
                }
            }
        } else {
            canvas2 = canvas;
            f = 0.0f;
        }
        if (z) {
            canvas2.restore();
        }
        if (profileActivity.i6 > f) {
            float f11 = i3;
            if (f11 < f8 && (dv8Var = profileActivity.R) != null && dv8Var.isAttachedToWindow()) {
                float y = (profileActivity.R.getY() + profileActivity.a.getY()) - profileActivity.m6;
                if (y > f11) {
                    int u0 = ave.u0(ave.U6, profileActivity.D0);
                    Paint paint3 = this.Q;
                    paint3.setColor(u0);
                    canvas.drawRect(0.0f, f11, getMeasuredWidth(), Math.min(f8, y), paint3);
                }
            }
        }
    }

    @Override
    public final void setBackgroundColor(int i) {
        if (i != this.a) {
            this.a = i;
            this.b.setColor(i);
            invalidate();
            if (!this.c) {
                this.U.f1 = this.a;
            }
        }
    }
}
