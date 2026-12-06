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
public final class jz8 extends FrameLayout {
    public static final int R = 0;
    public RadialGradient E;
    public final Matrix F;
    public final Paint G;
    public int H;
    public int I;
    public final hm J;
    public final zm K;
    public boolean L;
    public boolean M;
    public final Paint N;
    public final RectF O;
    public boolean P;
    public final ProfileActivity Q;
    public int a;
    public final Paint b;
    public boolean c;
    public final zm d;
    public int e;
    public int f;
    public final yl h;
    public final yl n;
    public int r;
    public int s;
    public int w;
    public float x;
    public float y;

    public jz8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.Q = profileActivity;
        this.b = new Paint();
        n63 n63Var = n63.h;
        this.d = new zm(350L, this, n63Var);
        this.h = new yl(this, 350L, n63Var);
        this.n = new yl(this, 350L, n63Var);
        this.F = new Matrix();
        this.G = new Paint(1);
        this.J = new hm(ul.M(20.0f), 13, this, false);
        this.K = new zm(this, 0L, 440L, n63Var);
        new zm(this, 0L, 440L, n63Var);
        this.N = new Paint();
        this.O = new RectF();
        setWillNotDraw(false);
    }

    public final void a(gh7 gh7Var, boolean z) {
        boolean z2;
        View view;
        float f;
        jz8 jz8Var;
        ProfileActivity profileActivity = this.Q;
        if (gh7Var != null) {
            this.c = true;
            this.e = gh7Var.c(svb.I.o());
            int d = gh7Var.d(svb.I.o());
            this.f = d;
            profileActivity.c1 = qo2.f(0.25f, this.e, d);
            int i = gh7Var.a;
            if (i != 0) {
                this.H = i;
                this.I = svb.r1(0.45f, i);
            } else {
                this.H = wa8.z0(this.e);
                this.I = svb.r1(0.15f, wa8.z0(this.e));
            }
        } else {
            profileActivity.c1 = this.a;
            this.c = false;
            int i2 = svb.s8;
            if (ul.B(svb.w0(i2, profileActivity.A0)) > 0.8f) {
                this.H = -1;
                this.I = -1;
            } else {
                int i3 = (ul.B(svb.w0(i2, profileActivity.A0)) > 0.2f ? 1 : (ul.B(svb.w0(i2, profileActivity.A0)) == 0.2f ? 0 : -1));
                nvb nvbVar = profileActivity.A0;
                if (i3 < 0) {
                    this.H = svb.r1(0.5f, svb.a(0.02f, 0.25f, svb.w0(i2, nvbVar)));
                    this.I = svb.r1(0.35f, svb.a(0.02f, 0.25f, svb.w0(i2, profileActivity.A0)));
                } else {
                    this.H = wa8.z0(svb.w0(i2, nvbVar));
                    this.I = svb.r1(0.15f, wa8.z0(svb.w0(i2, profileActivity.A0)));
                }
            }
        }
        if (!z) {
            this.h.a(this.e, true);
            this.n.a(this.f, true);
        }
        invalidate();
        RectF rectF = ProfileActivity.s7;
        if (profileActivity.H5 && (jz8Var = profileActivity.d1) != null && jz8Var.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            jz8 jz8Var2 = profileActivity.d1;
            if (ul.B(qo2.f(0.5f, jz8Var2.e, jz8Var2.f)) < 0.78f) {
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
            ofFloat.addUpdateListener(new aw8(profileActivity, (byte) 3));
            profileActivity.M5.addListener(new lx8(profileActivity, (byte) 4));
            profileActivity.M5.setDuration(350L);
            profileActivity.M5.setInterpolator(n63.h);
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
        hm hmVar = this.J;
        boolean z2 = true;
        hmVar.j(j, true);
        hmVar.k(Integer.valueOf(this.H));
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
        vw8 vw8Var;
        int i5;
        float f3;
        boolean z4;
        am amVar;
        a aVar4;
        float f4;
        a aVar5;
        float f5;
        float f6;
        jpa[] jpaVarArr;
        View view;
        float[] fArr;
        float f7;
        float f8;
        int[] iArr;
        float max;
        float f9;
        t25 t25Var;
        ProfileActivity profileActivity = this.Q;
        kz8 kz8Var = profileActivity.G5;
        if (!this.P) {
            t25Var = ((e) profileActivity).glassEngine;
            t25Var.g();
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) profileActivity).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i = ul.m;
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
        wv8 wv8Var = profileActivity.a0;
        if (wv8Var != null) {
            int i7 = this.I;
            boolean z5 = this.c;
            if (wv8Var.Q == null || wv8Var.O != i7 || wv8Var.P != z5) {
                wv8Var.O = i7;
                wv8Var.P = z5;
                wv8Var.g();
            }
        }
        u19 u19Var = profileActivity.c0;
        if (u19Var != null) {
            u19Var.d(this.I, this.c);
        }
        sz8 sz8Var = profileActivity.f6;
        if (sz8Var != null) {
            int i8 = this.I;
            boolean z6 = this.c;
            if (sz8Var.j != i8 || sz8Var.k != z6) {
                sz8Var.j = i8;
                sz8Var.k = z6;
                sz8Var.b();
            }
        }
        if (profileActivity.H5 && (view = profileActivity.fragmentView) != null) {
            int width = view.getWidth();
            int height = profileActivity.fragmentView.getHeight();
            f = 2.0f;
            boolean o = svb.I.o();
            z3 = true;
            Matrix matrix = kz8Var.f;
            i2 = 2;
            float[] fArr2 = kz8Var.i;
            int[] iArr2 = kz8Var.j;
            Paint paint = kz8Var.d;
            if (width > 0 && height > 0 && (kz8Var.a == null || kz8Var.k != width || kz8Var.l != height || kz8Var.m != a2 || kz8Var.n != a || kz8Var.o != o)) {
                kz8Var.k = width;
                kz8Var.l = height;
                kz8Var.m = a2;
                kz8Var.n = a;
                if (kz8Var.o == o && paint.getColorFilter() != null) {
                    fArr = fArr2;
                    iArr = iArr2;
                    z2 = z;
                } else {
                    kz8Var.o = o;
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
                kz8Var.p = Math.max(width, height) / 160.0f;
                float f12 = width;
                int ceil = ((int) Math.ceil(f12 / max)) + 1;
                float f13 = height;
                int ceil2 = ((int) Math.ceil(f13 / kz8Var.p)) + 1;
                Bitmap bitmap = kz8Var.a;
                if (bitmap == null || bitmap.getWidth() != ceil || kz8Var.a.getHeight() != ceil2) {
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    kz8Var.a = Bitmap.createBitmap(ceil, ceil2, config);
                    kz8Var.b = Bitmap.createBitmap(ceil, ceil2, config);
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
                iArr[1] = qo2.f(0.5f, a2, a);
                iArr[2] = a;
                Utilities.generateQrBackdrop(kz8Var.a, null, kz8Var.p, 1, fArr, iArr, null);
                kz8Var.b.eraseColor(0);
                new Canvas(kz8Var.b).drawBitmap(kz8Var.a, 0.0f, 0.0f, paint);
                kz8Var.h.b(kz8Var.b);
                float f15 = kz8Var.p;
                matrix.setScale(f15, f15);
                float f16 = (-kz8Var.p) / 2.0f;
                matrix.postTranslate(f16, f16);
                View view2 = profileActivity.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                }
                ProfileActivity.z2(profileActivity.a);
                vw8 vw8Var2 = profileActivity.O;
                if (vw8Var2 != null && vw8Var2.getParent() != profileActivity.a) {
                    ProfileActivity.z2(profileActivity.O);
                }
                sz8 sz8Var2 = profileActivity.f6;
                if (sz8Var2 != null && sz8Var2.l != null && sz8Var2.k) {
                    sz8Var2.b();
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
            this.x = ul.M(96.0f) << 1;
            aVar2 = ((e) profileActivity).actionBar;
            if (aVar2.getOccupyStatusBar()) {
                i3 = ul.m;
            } else {
                i3 = 0;
            }
            aVar3 = ((e) profileActivity).actionBar;
            this.y = aVar3.getTranslationY() + ((a.getCurrentActionBarHeight() + i3) - (ul.p * 21.0f));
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
            vw8 vw8Var3 = profileActivity.O;
            if (vw8Var3 != null) {
                for (jpa jpaVar : vw8Var3.n0) {
                    if (jpaVar != null) {
                        jpaVar.invalidate();
                        doa doaVar = jpaVar.s;
                        if (doaVar != null) {
                            doaVar.invalidate();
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
                if (kz8Var.a != null) {
                    canvas2.save();
                    canvas2.clipRect(0, 0, getMeasuredWidth(), i6);
                    kz8Var.a(canvas2, f19);
                    canvas2.restore();
                } else {
                    paint2.setAlpha((int) (f19 * 255.0f));
                    canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), i6, paint2);
                }
            }
            if (this.L && !this.P) {
                boolean z7 = this.M;
                hm hmVar = this.J;
                if (z7) {
                    z4 = z3;
                } else {
                    if (hmVar != null) {
                        Drawable drawable = hmVar.f[0];
                        if ((drawable instanceof jm) && (amVar = ((jm) drawable).k) != null && amVar.C()) {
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
                        f4 = ul.m;
                    } else {
                        f4 = 0.0f;
                    }
                    aVar5 = ((e) profileActivity).actionBar;
                    float y = iq1.y(aVar5.getHeight(), f4, f3, profileActivity.o2() + f4);
                    int measuredWidth = getMeasuredWidth();
                    float I1 = profileActivity.I1();
                    p66 p66Var = profileActivity.Y;
                    float[][] fArr4 = lya.a;
                    RectF rectF = ul.P;
                    rectF.set(p66Var.getX(), p66Var.getY(), (p66Var.getScaleX() * p66Var.getWidth()) + p66Var.getX(), (p66Var.getScaleY() * p66Var.getHeight()) + p66Var.getY());
                    canvas2 = canvas;
                    lya.c(canvas2, hmVar, measuredWidth, y, I1, rectF, 1.0f);
                    canvas2.restore();
                }
            }
            q02 q02Var = profileActivity.m5;
            if (q02Var != null) {
                a actionBar = ((e) q02Var).getActionBar();
                s6 s6Var = actionBar.F;
                View view4 = (View) actionBar.getParent();
                if (s6Var != null && view4 != null) {
                    RectF rectF2 = this.O;
                    if (wqc.c(s6Var, view4, rectF2)) {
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
            if (f20 < f10 && (vw8Var = profileActivity.O) != null && vw8Var.isAttachedToWindow()) {
                float y2 = (profileActivity.O.getY() + profileActivity.a.getY()) - profileActivity.r6;
                if (y2 > f20) {
                    float f22 = profileActivity.f2();
                    if (f22 < 1.0f) {
                        int w0 = svb.w0(svb.a7, profileActivity.A0);
                        Paint paint4 = this.N;
                        paint4.setColor(w0);
                        canvas2.drawRect(0.0f, f20, getMeasuredWidth(), Math.min(f10, y2), paint4);
                    }
                    if (f22 > 0.0f) {
                        canvas2.save();
                        canvas2.clipRect(0.0f, f20, getMeasuredWidth(), Math.min(f10, y2));
                        kz8Var.a(canvas2, f22);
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
