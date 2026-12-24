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
public final class b39 extends FrameLayout {
    public static final int S = 0;
    public RadialGradient E;
    public final Matrix F;
    public final Paint G;
    public int H;
    public int I;
    public final om J;
    public final gn K;
    public boolean L;
    public boolean M;
    public final Paint N;
    public final RectF O;
    public boolean P;
    public boolean Q;
    public final ProfileActivity R;
    public int a;
    public final Paint b;
    public boolean c;
    public final gn d;
    public int e;
    public int f;
    public final fm h;
    public final fm n;
    public int r;
    public int s;
    public int w;
    public float x;
    public float y;

    public b39(ProfileActivity profileActivity, Context context) {
        super(context);
        this.R = profileActivity;
        this.b = new Paint();
        a73 a73Var = a73.h;
        this.d = new gn(350L, this, a73Var);
        this.h = new fm(this, 350L, a73Var);
        this.n = new fm(this, 350L, a73Var);
        this.F = new Matrix();
        this.G = new Paint(1);
        this.J = new om(bm.M(20.0f), 13, this, false);
        this.K = new gn(this, 0L, 440L, a73Var);
        new gn(this, 0L, 440L, a73Var);
        this.N = new Paint();
        this.O = new RectF();
        setWillNotDraw(false);
    }

    public final void a(fk7 fk7Var, boolean z) {
        ProfileActivity profileActivity = this.R;
        if (fk7Var != null) {
            this.c = true;
            this.e = fk7Var.c(p0c.I.o());
            int d = fk7Var.d(p0c.I.o());
            this.f = d;
            profileActivity.c1 = fp2.f(0.25f, this.e, d);
            int i = fk7Var.a;
            if (i != 0) {
                this.H = i;
                this.I = p0c.p1(0.45f, i);
            } else {
                this.H = oe8.A0(this.e);
                this.I = p0c.p1(0.15f, oe8.A0(this.e));
            }
        } else {
            profileActivity.c1 = this.a;
            this.c = false;
            int i2 = p0c.m8;
            if (bm.B(p0c.u0(i2, profileActivity.A0)) > 0.8f) {
                this.H = -1;
                this.I = -1;
            } else {
                int i3 = (bm.B(p0c.u0(i2, profileActivity.A0)) > 0.2f ? 1 : (bm.B(p0c.u0(i2, profileActivity.A0)) == 0.2f ? 0 : -1));
                k0c k0cVar = profileActivity.A0;
                if (i3 < 0) {
                    this.H = p0c.p1(0.5f, p0c.a(0.02f, 0.25f, p0c.u0(i2, k0cVar)));
                    this.I = p0c.p1(0.35f, p0c.a(0.02f, 0.25f, p0c.u0(i2, profileActivity.A0)));
                } else {
                    this.H = oe8.A0(p0c.u0(i2, k0cVar));
                    this.I = p0c.p1(0.15f, oe8.A0(p0c.u0(i2, profileActivity.A0)));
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
        om omVar = this.J;
        boolean z2 = true;
        omVar.j(j, true);
        omVar.k(Integer.valueOf(this.H));
        if (!this.L && (j == 0 || j == -1)) {
            z2 = false;
        }
        this.L = z2;
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J.b();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        int i;
        boolean z;
        Canvas canvas2;
        float f;
        o09 o09Var;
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
        hm hmVar;
        x45 x45Var;
        boolean z2 = this.P;
        ProfileActivity profileActivity = this.R;
        if (!z2 && !this.Q) {
            x45Var = ((e) profileActivity).glassEngine;
            x45Var.g();
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) profileActivity).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        float f8 = currentActionBarHeight + i + profileActivity.Q1 + profileActivity.U1;
        int i3 = (int) ((1.0f - profileActivity.a6) * f8);
        boolean z3 = true;
        if (profileActivity.J5 > 0.0f && i3 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), i3, (int) ((1.0f - profileActivity.J5) * 255.0f));
        }
        if (i3 != 0) {
            int i4 = this.a;
            Paint paint = this.b;
            paint.setColor(i4);
            int a = this.h.a(this.e, false);
            int a2 = this.n.a(this.f, false);
            nz8 nz8Var = profileActivity.a0;
            if (nz8Var != null) {
                int i5 = this.I;
                boolean z4 = this.c;
                f2 = 1.0f;
                if (nz8Var.Q == null || nz8Var.O != i5 || nz8Var.P != z4) {
                    nz8Var.O = i5;
                    nz8Var.P = z4;
                    nz8Var.g();
                }
            } else {
                f2 = 1.0f;
            }
            v59 v59Var = profileActivity.c0;
            if (v59Var != null) {
                v59Var.d(this.I, this.c);
            }
            j39 j39Var = profileActivity.S5;
            if (j39Var != null) {
                int i6 = this.I;
                boolean z5 = this.c;
                if (j39Var.j != i6 || j39Var.k != z5) {
                    j39Var.j = i6;
                    j39Var.k = z5;
                    j39Var.b();
                }
            }
            int width = getWidth() / 2;
            RadialGradient radialGradient = this.E;
            f = 0.0f;
            Paint paint2 = this.G;
            if (radialGradient != null && this.r == a && this.s == a2 && this.w == width) {
                f3 = 2.0f;
            } else {
                this.x = bm.M(96.0f) << 1;
                aVar2 = ((e) profileActivity).actionBar;
                if (aVar2.getOccupyStatusBar()) {
                    i2 = bm.m;
                } else {
                    i2 = 0;
                }
                aVar3 = ((e) profileActivity).actionBar;
                this.y = aVar3.getTranslationY() + ((a.getCurrentActionBarHeight() + i2) - (bm.p * 21.0f));
                this.w = width;
                float f9 = this.y;
                f3 = 2.0f;
                float f10 = this.x;
                this.s = a2;
                this.r = a;
                RadialGradient radialGradient2 = new RadialGradient(width, (f10 / 2.0f) + f9, f10, new int[]{a2, a}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.E = radialGradient2;
                radialGradient2.setLocalMatrix(this.F);
                paint2.setShader(this.E);
            }
            if (profileActivity.J1 == 0) {
                f4 = f2;
            } else {
                f4 = profileActivity.T1;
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
            if (this.L && !this.P) {
                boolean z6 = this.M;
                om omVar = this.J;
                if (!z6) {
                    if (omVar != null) {
                        Drawable drawable = omVar.f[0];
                        if ((drawable instanceof qm) && (hmVar = ((qm) drawable).k) != null && hmVar.B()) {
                            this.M = true;
                        }
                    }
                    z3 = false;
                }
                float e2 = this.K.e(z3);
                if ((!profileActivity.G1 || profileActivity.J1 != 2) && e2 > 0.0f && profileActivity.Y != null) {
                    canvas2.save();
                    canvas2.clipRect(0, 0, getMeasuredWidth(), i3);
                    aVar4 = ((e) profileActivity).actionBar;
                    if (aVar4.getOccupyStatusBar()) {
                        f7 = bm.m;
                    } else {
                        f7 = 0.0f;
                    }
                    aVar5 = ((e) profileActivity).actionBar;
                    float y = xr1.y(aVar5.getHeight(), f7, f6, profileActivity.k2() + f7);
                    int measuredWidth = getMeasuredWidth();
                    float I1 = profileActivity.I1();
                    bm6 bm6Var = profileActivity.Y;
                    float[][] fArr = l2b.a;
                    RectF rectF = bm.P;
                    rectF.set(bm6Var.getX(), bm6Var.getY(), (bm6Var.getScaleX() * bm6Var.getWidth()) + bm6Var.getX(), (bm6Var.getScaleY() * bm6Var.getHeight()) + bm6Var.getY());
                    canvas2 = canvas;
                    l2b.c(canvas2, omVar, measuredWidth, y, I1, rectF, 1.0f);
                    canvas2.restore();
                }
            }
            k02 k02Var = profileActivity.n5;
            if (k02Var != null) {
                a actionBar = ((e) k02Var).getActionBar();
                s6 s6Var = actionBar.F;
                View view = (View) actionBar.getParent();
                if (s6Var != null && view != null) {
                    RectF rectF2 = this.O;
                    if (rwc.c(s6Var, view, rectF2)) {
                        int save = canvas2.save();
                        canvas2.translate(rectF2.left, rectF2.top);
                        canvas2.saveLayerAlpha(0.0f, 0.0f, s6Var.getMeasuredWidth(), s6Var.getMeasuredHeight(), (int) ((f2 - profileActivity.T1) * f5), 31);
                        s6Var.draw(canvas2);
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
        if (profileActivity.a6 > f) {
            float f11 = i3;
            if (f11 < f8 && (o09Var = profileActivity.O) != null && o09Var.isAttachedToWindow()) {
                float y2 = (profileActivity.O.getY() + profileActivity.a.getY()) - profileActivity.e6;
                if (y2 > f11) {
                    int u0 = p0c.u0(p0c.U6, profileActivity.A0);
                    Paint paint3 = this.N;
                    paint3.setColor(u0);
                    canvas.drawRect(0.0f, f11, getMeasuredWidth(), Math.min(f8, y2), paint3);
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
                this.R.c1 = this.a;
            }
        }
    }
}
