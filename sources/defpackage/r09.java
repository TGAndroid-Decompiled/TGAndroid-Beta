package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class r09 extends FrameLayout {
    public static final int R = 0;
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
    public final ProfileActivity Q;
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

    public r09(ProfileActivity profileActivity, Context context) {
        super(context);
        this.Q = profileActivity;
        this.b = new Paint();
        t63 t63Var = t63.h;
        this.d = new gn(350L, this, t63Var);
        this.h = new fm(this, 350L, t63Var);
        this.n = new fm(this, 350L, t63Var);
        this.F = new Matrix();
        this.G = new Paint(1);
        this.J = new om(bm.M(20.0f), 13, this, false);
        this.K = new gn(this, 0L, 440L, t63Var);
        new gn(this, 0L, 440L, t63Var);
        this.N = new Paint();
        this.O = new RectF();
        setWillNotDraw(false);
    }

    public final void a(ni7 ni7Var, boolean z) {
        boolean z2;
        View view;
        float f;
        r09 r09Var;
        ProfileActivity profileActivity = this.Q;
        if (ni7Var != null) {
            this.c = true;
            this.e = ni7Var.c(nwb.I.o());
            int d = ni7Var.d(nwb.I.o());
            this.f = d;
            profileActivity.c1 = vo2.f(0.25f, this.e, d);
            int i = ni7Var.a;
            if (i != 0) {
                this.H = i;
                this.I = nwb.r1(0.45f, i);
            } else {
                this.H = bc8.z0(this.e);
                this.I = nwb.r1(0.15f, bc8.z0(this.e));
            }
        } else {
            profileActivity.c1 = this.a;
            this.c = false;
            int i2 = nwb.s8;
            if (bm.B(nwb.w0(i2, profileActivity.A0)) > 0.8f) {
                this.H = -1;
                this.I = -1;
            } else {
                int i3 = (bm.B(nwb.w0(i2, profileActivity.A0)) > 0.2f ? 1 : (bm.B(nwb.w0(i2, profileActivity.A0)) == 0.2f ? 0 : -1));
                iwb iwbVar = profileActivity.A0;
                if (i3 < 0) {
                    this.H = nwb.r1(0.5f, nwb.a(0.02f, 0.25f, nwb.w0(i2, iwbVar)));
                    this.I = nwb.r1(0.35f, nwb.a(0.02f, 0.25f, nwb.w0(i2, profileActivity.A0)));
                } else {
                    this.H = bc8.z0(nwb.w0(i2, iwbVar));
                    this.I = nwb.r1(0.15f, bc8.z0(nwb.w0(i2, profileActivity.A0)));
                }
            }
        }
        if (!z) {
            this.h.a(this.e, true);
            this.n.a(this.f, true);
        }
        invalidate();
        RectF rectF = ProfileActivity.s7;
        if (profileActivity.H5 && (r09Var = profileActivity.d1) != null && r09Var.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            r09 r09Var2 = profileActivity.d1;
            if (bm.B(vo2.f(0.5f, r09Var2.e, r09Var2.f)) < 0.78f) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        float f2 = 0.0f;
        if (profileActivity.L5 == z2) {
            if (profileActivity.M5 == null) {
                float f3 = profileActivity.K5;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                if (f3 == f) {
                    return;
                }
            } else {
                return;
            }
        }
        profileActivity.L5 = z2;
        ValueAnimator valueAnimator = profileActivity.M5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            profileActivity.M5 = null;
        }
        if (z && (view = profileActivity.fragmentView) != null && view.isAttachedToWindow()) {
            float f4 = profileActivity.K5;
            if (z2) {
                f2 = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f2);
            profileActivity.M5 = ofFloat;
            ofFloat.addUpdateListener(new fx8(profileActivity, (byte) 3));
            profileActivity.M5.addListener(new ry8(profileActivity, (byte) 4));
            profileActivity.M5.setDuration(350L);
            profileActivity.M5.setInterpolator(t63.h);
            profileActivity.M5.start();
            return;
        }
        if (z2) {
            f2 = 1.0f;
        }
        profileActivity.K5 = f2;
        profileActivity.D1();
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
        boolean z2;
        boolean z3;
        float f;
        int i2;
        a aVar2;
        int i3;
        a aVar3;
        int i4;
        float f2;
        Canvas canvas2;
        by8 by8Var;
        int i5;
        float f3;
        boolean z4;
        hm hmVar;
        a aVar4;
        float f4;
        a aVar5;
        float f5;
        float f6;
        eqa[] eqaVarArr;
        View view;
        float[] fArr;
        float f7;
        float f8;
        int[] iArr;
        float max;
        float f9;
        y35 y35Var;
        ProfileActivity profileActivity = this.Q;
        s09 s09Var = profileActivity.G5;
        if (!this.P) {
            y35Var = ((e) profileActivity).glassEngine;
            y35Var.g();
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) profileActivity).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        float f10 = currentActionBarHeight + i + profileActivity.Q1 + profileActivity.U1;
        int i6 = (int) ((1.0f - profileActivity.n6) * f10);
        if (profileActivity.U5 > 0.0f && i6 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), i6, (int) ((1.0f - profileActivity.U5) * 255.0f));
        }
        int a = this.h.a(this.e, false);
        int a2 = this.n.a(this.f, false);
        bx8 bx8Var = profileActivity.a0;
        if (bx8Var != null) {
            int i7 = this.I;
            boolean z5 = this.c;
            if (bx8Var.Q == null || bx8Var.O != i7 || bx8Var.P != z5) {
                bx8Var.O = i7;
                bx8Var.P = z5;
                bx8Var.g();
            }
        }
        d39 d39Var = profileActivity.c0;
        if (d39Var != null) {
            d39Var.d(this.I, this.c);
        }
        a19 a19Var = profileActivity.f6;
        if (a19Var != null) {
            int i8 = this.I;
            boolean z6 = this.c;
            if (a19Var.j != i8 || a19Var.k != z6) {
                a19Var.j = i8;
                a19Var.k = z6;
                a19Var.b();
            }
        }
        if (profileActivity.H5 && (view = profileActivity.fragmentView) != null) {
            int width = view.getWidth();
            int height = profileActivity.fragmentView.getHeight();
            f = 2.0f;
            boolean o = nwb.I.o();
            z3 = true;
            Matrix matrix = s09Var.f;
            i2 = 2;
            float[] fArr2 = s09Var.i;
            int[] iArr2 = s09Var.j;
            Paint paint = s09Var.d;
            if (width > 0 && height > 0 && (s09Var.a == null || s09Var.k != width || s09Var.l != height || s09Var.m != a2 || s09Var.n != a || s09Var.o != o)) {
                s09Var.k = width;
                s09Var.l = height;
                s09Var.m = a2;
                s09Var.n = a;
                if (s09Var.o == o && paint.getColorFilter() != null) {
                    fArr = fArr2;
                    iArr = iArr2;
                    z2 = z;
                } else {
                    s09Var.o = o;
                    fArr = fArr2;
                    ColorMatrix colorMatrix = new ColorMatrix();
                    if (o) {
                        f7 = 1.25f;
                    } else {
                        f7 = 1.4f;
                    }
                    colorMatrix.setSaturation(f7);
                    ColorMatrix colorMatrix2 = new ColorMatrix();
                    if (o) {
                        f8 = 0.79f;
                    } else {
                        f8 = 0.75f;
                    }
                    iArr = iArr2;
                    z2 = z;
                    float f11 = f8;
                    colorMatrix2.setScale(f11, f11, f11, 1.0f);
                    colorMatrix.postConcat(colorMatrix2);
                    paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
                s09Var.p = Math.max(width, height) / 160.0f;
                float f12 = width;
                int ceil = ((int) Math.ceil(f12 / max)) + 1;
                float f13 = height;
                int ceil2 = ((int) Math.ceil(f13 / s09Var.p)) + 1;
                Bitmap bitmap = s09Var.a;
                if (bitmap == null || bitmap.getWidth() != ceil || s09Var.a.getHeight() != ceil2) {
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    s09Var.a = Bitmap.createBitmap(ceil, ceil2, config);
                    s09Var.b = Bitmap.createBitmap(ceil, ceil2, config);
                }
                float f14 = f12 / 2.0f;
                fArr[0] = 1.0f;
                fArr[1] = f14;
                fArr[2] = f13 * 0.2f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 1.0f / ((float) Math.hypot(f14, f13 - f9));
                fArr[6] = 0.5f;
                iArr[0] = a2;
                iArr[1] = vo2.f(0.5f, a2, a);
                iArr[2] = a;
                Utilities.generateQrBackdrop(s09Var.a, null, s09Var.p, 1, fArr, iArr, null);
                s09Var.b.eraseColor(0);
                new Canvas(s09Var.b).drawBitmap(s09Var.a, 0.0f, 0.0f, paint);
                s09Var.h.b(s09Var.b);
                float f15 = s09Var.p;
                matrix.setScale(f15, f15);
                float f16 = (-s09Var.p) / 2.0f;
                matrix.postTranslate(f16, f16);
                View view2 = profileActivity.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                }
                ProfileActivity.z2(profileActivity.a);
                by8 by8Var2 = profileActivity.O;
                if (by8Var2 != null && by8Var2.getParent() != profileActivity.a) {
                    ProfileActivity.z2(profileActivity.O);
                }
                a19 a19Var2 = profileActivity.f6;
                if (a19Var2 != null && a19Var2.l != null && a19Var2.k) {
                    a19Var2.b();
                }
            } else {
                z2 = z;
            }
        } else {
            z2 = z;
            z3 = true;
            f = 2.0f;
            i2 = 2;
        }
        int width2 = getWidth() / 2;
        RadialGradient radialGradient = this.E;
        Paint paint2 = this.G;
        if (radialGradient != null && this.r == a && this.s == a2 && this.w == width2) {
            i4 = i2;
        } else {
            this.x = bm.M(96.0f) << 1;
            aVar2 = ((e) profileActivity).actionBar;
            if (aVar2.getOccupyStatusBar()) {
                i3 = bm.m;
            } else {
                i3 = 0;
            }
            aVar3 = ((e) profileActivity).actionBar;
            this.y = aVar3.getTranslationY() + ((a.getCurrentActionBarHeight() + i3) - (bm.p * 21.0f));
            this.w = width2;
            float f17 = this.y;
            float f18 = this.x;
            this.s = a2;
            this.r = a;
            int[] iArr3 = {a2, a};
            i4 = i2;
            float[] fArr3 = new float[i4];
            
            fArr3[0] = 0.0f;
            fArr3[1] = 1.0f;
            RadialGradient radialGradient2 = new RadialGradient(width2, (f18 / f) + f17, f18, iArr3, fArr3, Shader.TileMode.CLAMP);
            this.E = radialGradient2;
            radialGradient2.setLocalMatrix(this.F);
            paint2.setShader(this.E);
        }
        float d = this.d.d(this.c);
        if (profileActivity.J1 == 0) {
            f2 = 1.0f;
        } else {
            f2 = profileActivity.T1;
        }
        float f19 = f2 * d;
        if (profileActivity.J5 != d) {
            by8 by8Var3 = profileActivity.O;
            if (by8Var3 != null) {
                for (eqa eqaVar : by8Var3.n0) {
                    if (eqaVar != null) {
                        eqaVar.invalidate();
                        yoa yoaVar = eqaVar.s;
                        if (yoaVar != null) {
                            yoaVar.invalidate();
                        }
                    }
                }
            }
            View view3 = profileActivity.fragmentView;
            if (view3 != null) {
                view3.invalidate();
            }
        }
        profileActivity.J5 = d;
        profileActivity.I5 = f19;
        if (i6 != 0) {
            int i9 = this.a;
            Paint paint3 = this.b;
            paint3.setColor(i9);
            if (f19 < 1.0f) {
                if (profileActivity.J1 == 0) {
                    f5 = 1.0f;
                } else {
                    f5 = profileActivity.T1;
                }
                if (f5 > 0.0f) {
                    f6 = f19 / f5;
                } else {
                    f6 = 0.0f;
                }
                float l = Utilities.l((1.0f - f6) / (1.0f - f19));
                if (l < 1.0f) {
                    paint3.setAlpha(Math.round(paint3.getAlpha() * l));
                }
                i5 = i4;
                f3 = f;
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), i6, paint3);
            } else {
                i5 = i4;
                f3 = f;
                canvas2 = canvas;
            }
            if (f19 > 0.0f) {
                if (s09Var.a != null) {
                    canvas2.save();
                    canvas2.clipRect(0, 0, getMeasuredWidth(), i6);
                    s09Var.a(canvas2, f19);
                    canvas2.restore();
                } else {
                    paint2.setAlpha((int) (f19 * 255.0f));
                    canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), i6, paint2);
                }
            }
            if (this.L && !this.P) {
                boolean z7 = this.M;
                om omVar = this.J;
                if (z7) {
                    z4 = z3;
                } else {
                    if (omVar != null) {
                        Drawable drawable = omVar.f[0];
                        if ((drawable instanceof qm) && (hmVar = ((qm) drawable).k) != null && hmVar.C()) {
                            z4 = z3;
                            this.M = z4;
                        }
                    }
                    z4 = false;
                }
                float d2 = this.K.d(z4);
                if ((!profileActivity.G1 || profileActivity.J1 != i5) && d2 > 0.0f && profileActivity.Y != null) {
                    canvas2.save();
                    canvas2.clipRect(0, 0, getMeasuredWidth(), i6);
                    aVar4 = ((e) profileActivity).actionBar;
                    if (aVar4.getOccupyStatusBar()) {
                        f4 = bm.m;
                    } else {
                        f4 = 0.0f;
                    }
                    aVar5 = ((e) profileActivity).actionBar;
                    float y = nq1.y(aVar5.getHeight(), f4, f3, profileActivity.o2() + f4);
                    int measuredWidth = getMeasuredWidth();
                    float I1 = profileActivity.I1();
                    i46 i46Var = profileActivity.Y;
                    float[][] fArr4 = hza.a;
                    RectF rectF = bm.P;
                    rectF.set(i46Var.getX(), i46Var.getY(), (i46Var.getScaleX() * i46Var.getWidth()) + i46Var.getX(), (i46Var.getScaleY() * i46Var.getHeight()) + i46Var.getY());
                    canvas2 = canvas;
                    hza.c(canvas2, omVar, measuredWidth, y, I1, rectF, 1.0f);
                    canvas2.restore();
                }
            }
            u02 u02Var = profileActivity.m5;
            if (u02Var != null) {
                a actionBar = ((e) u02Var).getActionBar();
                s6 s6Var = actionBar.F;
                View view4 = (View) actionBar.getParent();
                if (s6Var != null && view4 != null) {
                    RectF rectF2 = this.O;
                    if (prc.c(s6Var, view4, rectF2)) {
                        int save = canvas2.save();
                        canvas2.translate(rectF2.left, rectF2.top);
                        canvas2.saveLayerAlpha(0.0f, 0.0f, s6Var.getMeasuredWidth(), s6Var.getMeasuredHeight(), (int) ((1.0f - profileActivity.T1) * 255.0f), 31);
                        s6Var.draw(canvas2);
                        canvas2.restoreToCount(save);
                    }
                }
            }
        } else {
            canvas2 = canvas;
        }
        if (z2) {
            canvas2.restore();
        }
        if (profileActivity.n6 > 0.0f) {
            float f20 = i6;
            if (f20 < f10 && (by8Var = profileActivity.O) != null && by8Var.isAttachedToWindow()) {
                float y2 = (profileActivity.O.getY() + profileActivity.a.getY()) - profileActivity.r6;
                if (y2 > f20) {
                    float f22 = profileActivity.f2();
                    if (f22 < 1.0f) {
                        int w0 = nwb.w0(nwb.a7, profileActivity.A0);
                        Paint paint4 = this.N;
                        paint4.setColor(w0);
                        canvas2.drawRect(0.0f, f20, getMeasuredWidth(), Math.min(f10, y2), paint4);
                    }
                    if (f22 > 0.0f) {
                        canvas2.save();
                        canvas2.clipRect(0.0f, f20, getMeasuredWidth(), Math.min(f10, y2));
                        s09Var.a(canvas2, f22);
                        canvas2.restore();
                    }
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
                this.Q.c1 = this.a;
            }
        }
    }
}
