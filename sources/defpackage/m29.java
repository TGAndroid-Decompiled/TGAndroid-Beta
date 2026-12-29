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
public final class m29 extends FrameLayout {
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

    public m29(ProfileActivity profileActivity, Context context) {
        super(context);
        this.U = profileActivity;
        this.b = new Paint();
        i63 i63Var = i63.h;
        this.d = new sn(350L, this, i63Var);
        this.h = new rm(this, 350L, i63Var);
        this.n = new rm(this, 350L, i63Var);
        this.I = new Matrix();
        this.J = new Paint(1);
        this.M = new an(nm.M(20.0f), 13, this, false);
        this.N = new sn(this, 0L, 440L, i63Var);
        new sn(this, 0L, 440L, i63Var);
        this.Q = new Paint();
        this.R = new RectF();
        setWillNotDraw(false);
    }

    public final void a(ck7 ck7Var, boolean z) {
        ProfileActivity profileActivity = this.U;
        if (ck7Var != null) {
            this.c = true;
            this.e = ck7Var.c(yle.I.o());
            int d = ck7Var.d(yle.I.o());
            this.f = d;
            profileActivity.f1 = so2.f(0.25f, this.e, d);
            int i = ck7Var.a;
            if (i != 0) {
                this.K = i;
                this.L = yle.q1(0.45f, i);
            } else {
                this.K = ne8.H0(this.e);
                this.L = yle.q1(0.15f, ne8.H0(this.e));
            }
        } else {
            profileActivity.f1 = this.a;
            this.c = false;
            int i2 = yle.m8;
            if (nm.B(yle.u0(i2, profileActivity.D0)) > 0.8f) {
                this.K = -1;
                this.L = -1;
            } else {
                int i3 = (nm.B(yle.u0(i2, profileActivity.D0)) > 0.2f ? 1 : (nm.B(yle.u0(i2, profileActivity.D0)) == 0.2f ? 0 : -1));
                ule uleVar = profileActivity.D0;
                if (i3 < 0) {
                    this.K = yle.q1(0.5f, yle.a(0.02f, 0.25f, yle.u0(i2, uleVar)));
                    this.L = yle.q1(0.35f, yle.a(0.02f, 0.25f, yle.u0(i2, profileActivity.D0)));
                } else {
                    this.K = ne8.H0(yle.u0(i2, uleVar));
                    this.L = yle.q1(0.15f, ne8.H0(yle.u0(i2, profileActivity.D0)));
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
        e09 e09Var;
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
        d65 d65Var;
        boolean z2 = this.S;
        ProfileActivity profileActivity = this.U;
        if (!z2 && !this.T) {
            d65Var = ((e) profileActivity).glassEngine;
            d65Var.g();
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
            dz8 dz8Var = profileActivity.d0;
            if (dz8Var != null) {
                int i5 = this.L;
                boolean z4 = this.c;
                f2 = 1.0f;
                if (dz8Var.T == null || dz8Var.R != i5 || dz8Var.S != z4) {
                    dz8Var.R = i5;
                    dz8Var.S = z4;
                    dz8Var.g();
                }
            } else {
                f2 = 1.0f;
            }
            e59 e59Var = profileActivity.f0;
            if (e59Var != null) {
                e59Var.d(this.L, this.c);
            }
            u29 u29Var = profileActivity.a6;
            if (u29Var != null) {
                int i6 = this.L;
                boolean z5 = this.c;
                if (u29Var.j != i6 || u29Var.k != z5) {
                    u29Var.j = i6;
                    u29Var.k = z5;
                    u29Var.b();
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
                    float x = oq1.x(aVar5.getHeight(), f7, f6, profileActivity.s2() + f7);
                    int measuredWidth = getMeasuredWidth();
                    float Q1 = profileActivity.Q1();
                    tx5 tx5Var = profileActivity.b0;
                    float[][] fArr = s0b.a;
                    RectF rectF = nm.P;
                    rectF.set(tx5Var.getX(), tx5Var.getY(), (tx5Var.getScaleX() * tx5Var.getWidth()) + tx5Var.getX(), (tx5Var.getScaleY() * tx5Var.getHeight()) + tx5Var.getY());
                    canvas2 = canvas;
                    s0b.c(canvas2, anVar, measuredWidth, x, Q1, rectF, 1.0f);
                    canvas2.restore();
                }
            }
            p02 p02Var = profileActivity.v5;
            if (p02Var != null) {
                a actionBar = ((e) p02Var).getActionBar();
                r6 r6Var = actionBar.I;
                View view = (View) actionBar.getParent();
                if (r6Var != null && view != null) {
                    RectF rectF2 = this.R;
                    if (tjf.c(r6Var, view, rectF2)) {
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
            if (f11 < f8 && (e09Var = profileActivity.R) != null && e09Var.isAttachedToWindow()) {
                float y = (profileActivity.R.getY() + profileActivity.a.getY()) - profileActivity.m6;
                if (y > f11) {
                    int u0 = yle.u0(yle.U6, profileActivity.D0);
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
