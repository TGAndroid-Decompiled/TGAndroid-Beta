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
public final class v09 extends FrameLayout {
    public static final int V = 0;
    public RadialGradient H;
    public final Matrix I;
    public final Paint J;
    public int K;
    public int L;
    public final an M;
    public final sn N;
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
    public final sn d;
    public int e;
    public int f;
    public final rm h;
    public final rm n;
    public int r;
    public int s;
    public int w;
    public float x;
    public float y;

    public v09(ProfileActivity profileActivity, Context context) {
        super(context);
        this.U = profileActivity;
        this.b = new Paint();
        h63 h63Var = h63.h;
        this.d = new sn(350L, this, h63Var);
        this.h = new rm(this, 350L, h63Var);
        this.n = new rm(this, 350L, h63Var);
        this.I = new Matrix();
        this.J = new Paint(1);
        this.M = new an(nm.M(20.0f), 13, this, false);
        this.N = new sn(this, 0L, 440L, h63Var);
        new sn(this, 0L, 440L, h63Var);
        this.Q = new Paint();
        this.R = new RectF();
        setWillNotDraw(false);
    }

    public final void a(xi7 xi7Var, boolean z) {
        ProfileActivity profileActivity = this.U;
        if (xi7Var != null) {
            this.c = true;
            this.e = xi7Var.c(aje.I.o());
            int d = xi7Var.d(aje.I.o());
            this.f = d;
            profileActivity.f1 = ro2.f(0.25f, this.e, d);
            int i = xi7Var.a;
            if (i != 0) {
                this.K = i;
                this.L = aje.q1(0.45f, i);
            } else {
                this.K = uc8.H0(this.e);
                this.L = aje.q1(0.15f, uc8.H0(this.e));
            }
        } else {
            profileActivity.f1 = this.a;
            this.c = false;
            int i2 = aje.m8;
            if (nm.B(aje.u0(i2, profileActivity.D0)) > 0.8f) {
                this.K = -1;
                this.L = -1;
            } else {
                int i3 = (nm.B(aje.u0(i2, profileActivity.D0)) > 0.2f ? 1 : (nm.B(aje.u0(i2, profileActivity.D0)) == 0.2f ? 0 : -1));
                wie wieVar = profileActivity.D0;
                if (i3 < 0) {
                    this.K = aje.q1(0.5f, aje.a(0.02f, 0.25f, aje.u0(i2, wieVar)));
                    this.L = aje.q1(0.35f, aje.a(0.02f, 0.25f, aje.u0(i2, profileActivity.D0)));
                } else {
                    this.K = uc8.H0(aje.u0(i2, wieVar));
                    this.L = aje.q1(0.15f, uc8.H0(aje.u0(i2, profileActivity.D0)));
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
        an anVar = this.M;
        boolean z2 = true;
        anVar.j(j, true);
        anVar.k(Integer.valueOf(this.K));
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
        my8 my8Var;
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
        tm tmVar;
        c65 c65Var;
        boolean z2 = this.S;
        ProfileActivity profileActivity = this.U;
        if (!z2 && !this.T) {
            c65Var = ((e) profileActivity).glassEngine;
            c65Var.g();
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) profileActivity).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i = nm.m;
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
            mx8 mx8Var = profileActivity.d0;
            if (mx8Var != null) {
                int i5 = this.L;
                boolean z4 = this.c;
                f2 = 1.0f;
                if (mx8Var.T == null || mx8Var.R != i5 || mx8Var.S != z4) {
                    mx8Var.R = i5;
                    mx8Var.S = z4;
                    mx8Var.g();
                }
            } else {
                f2 = 1.0f;
            }
            m39 m39Var = profileActivity.f0;
            if (m39Var != null) {
                m39Var.d(this.L, this.c);
            }
            d19 d19Var = profileActivity.a6;
            if (d19Var != null) {
                int i6 = this.L;
                boolean z5 = this.c;
                if (d19Var.j != i6 || d19Var.k != z5) {
                    d19Var.j = i6;
                    d19Var.k = z5;
                    d19Var.b();
                }
            }
            int width = getWidth() / 2;
            RadialGradient radialGradient = this.H;
            f = 0.0f;
            Paint paint2 = this.J;
            if (radialGradient != null && this.r == a && this.s == a2 && this.w == width) {
                f3 = 2.0f;
            } else {
                this.x = nm.M(96.0f) << 1;
                aVar2 = ((e) profileActivity).actionBar;
                if (aVar2.getOccupyStatusBar()) {
                    i2 = nm.m;
                } else {
                    i2 = 0;
                }
                aVar3 = ((e) profileActivity).actionBar;
                this.y = aVar3.getTranslationY() + ((a.getCurrentActionBarHeight() + i2) - (nm.p * 21.0f));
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
                an anVar = this.M;
                if (!z6) {
                    if (anVar != null) {
                        Drawable drawable = anVar.f[0];
                        if ((drawable instanceof cn) && (tmVar = ((cn) drawable).k) != null && tmVar.B()) {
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
                        f7 = nm.m;
                    } else {
                        f7 = 0.0f;
                    }
                    aVar5 = ((e) profileActivity).actionBar;
                    float x = mq1.x(aVar5.getHeight(), f7, f6, profileActivity.s2() + f7);
                    int measuredWidth = getMeasuredWidth();
                    float Q1 = profileActivity.Q1();
                    sx5 sx5Var = profileActivity.b0;
                    float[][] fArr = xya.a;
                    RectF rectF = nm.P;
                    rectF.set(sx5Var.getX(), sx5Var.getY(), (sx5Var.getScaleX() * sx5Var.getWidth()) + sx5Var.getX(), (sx5Var.getScaleY() * sx5Var.getHeight()) + sx5Var.getY());
                    canvas2 = canvas;
                    xya.c(canvas2, anVar, measuredWidth, x, Q1, rectF, 1.0f);
                    canvas2.restore();
                }
            }
            o02 o02Var = profileActivity.v5;
            if (o02Var != null) {
                a actionBar = ((e) o02Var).getActionBar();
                r6 r6Var = actionBar.I;
                View view = (View) actionBar.getParent();
                if (r6Var != null && view != null) {
                    RectF rectF2 = this.R;
                    if (wff.c(r6Var, view, rectF2)) {
                        int save = canvas2.save();
                        canvas2.translate(rectF2.left, rectF2.top);
                        canvas2.saveLayerAlpha(0.0f, 0.0f, r6Var.getMeasuredWidth(), r6Var.getMeasuredHeight(), (int) ((f2 - profileActivity.W1) * f5), 31);
                        r6Var.draw(canvas2);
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
            if (f11 < f8 && (my8Var = profileActivity.R) != null && my8Var.isAttachedToWindow()) {
                float y = (profileActivity.R.getY() + profileActivity.a.getY()) - profileActivity.m6;
                if (y > f11) {
                    int u0 = aje.u0(aje.U6, profileActivity.D0);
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
