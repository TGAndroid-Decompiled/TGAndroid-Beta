package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
public final class m5c extends View {
    public final Paint A0;
    public long A1;
    public final Paint B0;
    public int B1;
    public final Paint C0;
    public final float[] C1;
    public final Paint D0;
    public int D1;
    private final Path E;
    public final Paint E0;
    public int E1;
    public boolean F;
    public final TextPaint F0;
    public int F1;
    public String G;
    public final RectF G0;
    public int G1;
    public boolean H;
    private final Path H0;
    public int H1;
    public long I;
    public final Paint I0;
    public int I1;
    public long J;
    public final l5c J0;
    public float K;
    public final Paint K0;
    public float L;
    public final Drawable L0;
    public float M;
    public final TextPaint M0;
    public k5c N;
    public StaticLayout N0;
    public boolean O;
    public float O0;
    public String P;
    public float P0;
    public boolean Q;
    public final TextPaint Q0;
    public long R;
    public StaticLayout R0;
    public long S;
    public float S0;
    public float T;
    public float T0;
    public float U;
    public final LinearGradient U0;
    public boolean V;
    public final Matrix V0;
    public float W;
    public final Paint W0;
    public final x5a X0;
    public boolean Y0;
    public final y7b Z0;
    public f5c a;
    public boolean a0;
    public long a1;
    public Runnable b;
    public e5c b0;
    public long b1;
    public int c;
    public int c0;
    public final gn c1;
    public Runnable d;
    public final gn d0;
    public long d1;
    public long e;
    public final gn e0;
    public fr9 e1;
    public long f;
    public final gn f0;
    public long f1;
    public final gn g0;
    public long g1;
    public g5c h;
    public final gn h0;
    public float h1;
    public final gn i0;
    public int i1;
    public final gn j0;
    public int j1;
    public boolean k0;
    public int k1;
    public final an0 l0;
    public int l1;
    public final en0 m0;
    public int m1;
    public int n;
    public final en0 n0;
    public int n1;
    public final en0 o0;
    public boolean o1;
    public final RectF p0;
    public boolean p1;
    private final Path q0;
    public float q1;
    public final ArrayList r;
    public final dxb r0;
    public boolean r1;
    public final ArrayList s;
    public final Drawable s0;
    public VelocityTracker s1;
    public final l5c t0;
    public boolean t1;
    public final RectF u0;
    public boolean u1;
    public final Paint v0;
    public float v1;
    public g5c w;
    private final Path w0;
    public final b5c w1;
    public final Paint x;
    private final Path x0;
    public final d5c x1;
    private final Path y;
    public final RectF y0;
    public final qac y1;
    private final Path z0;
    public float z1;

    public m5c(Context context, ViewGroup viewGroup, knb knbVar, k0c k0cVar, an0 an0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.E = new Path();
        this.c0 = 1;
        a73 a73Var = a73.h;
        this.d0 = new gn(this, 0L, 360L, a73Var);
        this.e0 = new gn(360L, this, a73Var);
        this.f0 = new gn(this, 0L, 360L, a73Var);
        this.g0 = new gn(360L, this, a73Var);
        this.h0 = new gn(this, 0L, 360L, a73Var);
        this.i0 = new gn(this, 0L, 360L, a73Var);
        this.j0 = new gn(this, 0L, 320L, a73Var);
        this.k0 = true;
        this.p0 = new RectF();
        this.q0 = new Path();
        this.t0 = new l5c();
        this.u0 = new RectF();
        this.v0 = new Paint(3);
        this.w0 = new Path();
        this.x0 = new Path();
        this.y0 = new RectF();
        this.z0 = new Path();
        Paint paint = new Paint(1);
        this.A0 = paint;
        Paint paint2 = new Paint(1);
        this.B0 = paint2;
        Paint paint3 = new Paint(1);
        this.C0 = paint3;
        Paint paint4 = new Paint(1);
        this.D0 = paint4;
        Paint paint5 = new Paint(1);
        this.E0 = paint5;
        TextPaint textPaint = new TextPaint(1);
        this.F0 = textPaint;
        this.G0 = new RectF();
        this.H0 = new Path();
        Paint paint6 = new Paint(1);
        this.I0 = paint6;
        this.J0 = new l5c();
        Paint paint7 = new Paint(1);
        this.K0 = paint7;
        TextPaint textPaint2 = new TextPaint(1);
        this.M0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.Q0 = textPaint3;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 16.0f, 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.U0 = linearGradient;
        this.V0 = new Matrix();
        Paint paint8 = new Paint(1);
        this.W0 = paint8;
        this.X0 = new x5a(getContext(), null);
        this.a1 = -1L;
        this.b1 = -1L;
        this.c1 = new gn(0.0f, this, 0L, 340L, a73Var);
        this.d1 = -1L;
        this.i1 = -1;
        this.j1 = -1;
        this.k1 = -1;
        this.l1 = -1;
        this.m1 = -1;
        this.n1 = -1;
        this.q1 = 1.0f;
        this.t1 = true;
        this.u1 = false;
        this.w1 = new b5c(this, new ztb(this, (byte) 4));
        this.x1 = new d5c(this, (byte) 0);
        this.y1 = new qac(this);
        this.C1 = new float[8];
        paint7.setColor(Integer.MAX_VALUE);
        textPaint2.setTextSize(bm.M(12.0f));
        textPaint2.setTypeface(bm.o());
        textPaint2.setColor(-1);
        textPaint3.setTextSize(bm.M(12.0f));
        textPaint3.setColor(-1);
        paint6.setColor(1090519039);
        paint8.setShader(linearGradient);
        paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        paint.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(1.0f), 436207616);
        textPaint.setTextSize(bm.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(bm.M(2.0f), 0.0f, bm.M(2.0f), 1073741824);
        textPaint.setTypeface(bm.o());
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-16777216);
        paint5.setColor(-1);
        paint4.setColor(637534208);
        this.r0 = new dxb(wi6.M0(2131743934, null), 12.0f, bm.o());
        Drawable mutate = getContext().getResources().getDrawable(2131232819).mutate();
        this.s0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231196).mutate();
        this.L0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.l0 = an0Var;
        this.m0 = new en0(an0Var, this, 0, false);
        this.n0 = new en0(an0Var, this, 3, false);
        this.o0 = new en0(an0Var, this, 4, false);
        this.Z0 = new y7b(this, viewGroup, k0cVar, an0Var, knbVar, (byte) 9);
    }

    private float getAudioHeight() {
        return bm.Y1(this.g0.e(this.Q), bm.M(28.0f), bm.M(38.0f));
    }

    public long getBaseDuration() {
        g5c g5cVar = this.h;
        if (g5cVar != null) {
            return Math.max(1L, g5cVar.e);
        }
        g5c g5cVar2 = this.w;
        if (g5cVar2 != null) {
            return Math.max(1L, g5cVar2.e);
        }
        if (this.F) {
            return Math.max(1L, this.I);
        }
        return Math.max(1L, this.S);
    }

    private float getCollageHeight() {
        ArrayList arrayList = this.s;
        if (arrayList.isEmpty()) {
            return 0.0f;
        }
        float f = 0.0f;
        for (int i = 0; i < arrayList.size(); i++) {
            if (f > 0.0f) {
                f += bm.M(4.0f);
            }
            f += bm.Y1(((g5c) arrayList.get(i)).k.c, bm.M(28.0f), bm.M(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (!this.F) {
            return 0.0f;
        }
        return bm.Y1(this.e0.e(this.H), bm.M(28.0f), bm.M(38.0f));
    }

    private float getVideoHeight() {
        g5c g5cVar = this.h;
        if (g5cVar == null) {
            return 0.0f;
        }
        return bm.Y1(g5cVar.k.c, bm.M(28.0f), bm.M(38.0f));
    }

    public final void b(float r25, float r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m5c.b(float, float, boolean):void");
    }

    public final void c() {
        long k;
        float max;
        g5c g5cVar;
        g5c g5cVar2;
        float f;
        float max2;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (this.p1) {
            float f2 = 1.0f / (1000.0f / bm.r);
            float f3 = this.q1;
            long M = (bm.M(32.0f) / this.D1) * ((float) min) * f2 * f3;
            if (this.Y0) {
                this.q1 = (f2 * 0.25f) + f3;
            }
            int i = this.i1;
            int i2 = -1;
            if (i == 4 && (g5cVar2 = this.h) != null) {
                float f4 = g5cVar2.g;
                long j = this.f;
                long j2 = g5cVar2.e;
                float f5 = (float) j2;
                if (f4 < ((float) j) / f5) {
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    if (g5cVar2.h > ((float) (j + min)) / f5) {
                        i2 = 1;
                    } else {
                        this.q1 = 1.0f;
                        i2 = 0;
                    }
                }
                long j3 = i2 * M;
                long k2 = Utilities.k(j + j3, j2 - min, 0L);
                this.f = k2;
                this.e += j3;
                g5c g5cVar3 = this.h;
                float f6 = ((float) (k2 - j)) / ((float) g5cVar3.e);
                if (f6 > f) {
                    max2 = Math.min(1.0f - g5cVar3.h, f6);
                } else {
                    max2 = Math.max(f - g5cVar3.g, f6);
                }
                g5c g5cVar4 = this.h;
                g5cVar4.g = Utilities.i(g5cVar4.g + max2, 1.0f, f);
                g5c g5cVar5 = this.h;
                g5cVar5.h = Utilities.i(g5cVar5.h + max2, 1.0f, f);
                f5c f5cVar = this.a;
                if (f5cVar != null) {
                    f5cVar.v(false, this.h.g);
                    this.a.b0(this.h.h);
                }
                invalidate();
                return;
            } else if (i == 8) {
                float f7 = this.T;
                long j4 = this.R;
                long j5 = -j4;
                long j6 = this.S;
                float f8 = (float) j6;
                if (f7 >= ((float) (j5 + 100)) / f8) {
                    if (this.U >= ((float) ((j5 + min) - 100)) / f8) {
                        i2 = 1;
                    } else {
                        this.q1 = 1.0f;
                        i2 = 0;
                    }
                }
                if (i2 != 0) {
                    if (this.Q && (g5cVar = this.h) != null) {
                        float f9 = g5cVar.h;
                        float f10 = (float) g5cVar.e;
                        k = Utilities.k(j4 - (i2 * M), (f9 * f10) - (f7 * f8), (g5cVar.g * f10) - (this.U * f8));
                        this.R = k;
                    } else if (this.H && this.F) {
                        float f11 = this.L;
                        float f12 = (float) this.I;
                        k = Utilities.k(j4 - (i2 * M), (f11 * f12) - (f7 * f8), (this.K * f12) - (this.U * f8));
                        this.R = k;
                    } else {
                        k = Utilities.k(j4 - (i2 * M), 0L, -(j6 - Math.min(getBaseDuration(), getMaxScrollDuration())));
                        this.R = k;
                    }
                    float f13 = ((float) (-(k - j4))) / ((float) this.S);
                    if (f13 > 0.0f) {
                        max = Math.min(1.0f - this.U, f13);
                    } else {
                        max = Math.max(0.0f - this.T, f13);
                    }
                    if (this.h == null) {
                        float f14 = (float) this.S;
                        this.e = Utilities.i((max * f14) + ((float) this.e), f14, 0.0f);
                    }
                    this.T = Utilities.i(this.T + max, 1.0f, 0.0f);
                    this.U = Utilities.i(this.U + max, 1.0f, 0.0f);
                    f5c f5cVar2 = this.a;
                    if (f5cVar2 != null) {
                        f5cVar2.Y(this.T);
                        this.a.V(this.U);
                        this.a.p(this.e, false);
                    }
                    invalidate();
                    return;
                }
                this.q1 = 1.0f;
                return;
            } else {
                this.q1 = 1.0f;
                return;
            }
        }
        this.q1 = 1.0f;
    }

    @Override
    public final void computeScroll() {
        x5a x5aVar = this.X0;
        if (x5aVar.b()) {
            int i = x5aVar.j;
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            if (this.t1) {
                this.f = Math.max(0.0f, (((i - this.H1) - this.G1) / this.D1) * ((float) min));
            } else if (!this.Q) {
                x5aVar.a();
                return;
            } else {
                int i2 = this.H1;
                int i3 = this.G1;
                float f = this.D1;
                float f2 = (float) min;
                n(((((i - i2) - i3) / f) * f2) - ((((this.B1 - i2) - i3) / f) * f2));
            }
            invalidate();
            this.B1 = i;
        } else if (this.u1) {
            this.u1 = false;
            f5c f5cVar = this.a;
            if (f5cVar != null) {
                f5cVar.E(false);
            }
        }
    }

    public final int d(android.view.MotionEvent r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m5c.d(android.view.MotionEvent, boolean):int");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m5c.dispatchDraw(android.graphics.Canvas):void");
    }

    public final void e(float f, float f2, float f3, long j, Canvas canvas) {
        long j2;
        float f4;
        if (this.Y0) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = (float) Utilities.k(j, getBaseDuration(), 0L);
        g5c g5cVar = this.w;
        if (g5cVar != null) {
            f4 = (g5cVar.g * ((float) g5cVar.e)) + ((float) g5cVar.f);
        } else {
            if (this.h == null) {
                j2 = this.R;
            } else {
                j2 = 0;
            }
            f4 = (float) j2;
        }
        float f5 = ((k + f4) - ((float) this.f)) / ((float) min);
        float f6 = this.D1;
        b5c b5cVar = this.w1;
        float j3 = xr1.j(b5cVar.f, b5cVar.c.c, b5cVar.a() * f5, f6, this.H1 + this.G1);
        float f7 = (1.0f - f3) * (((f2 - f) / 2.0f) / 2.0f);
        float f8 = f + f7;
        float f9 = f2 - f7;
        Paint paint = this.D0;
        paint.setAlpha((int) (38.0f * f3));
        Paint paint2 = this.E0;
        paint2.setAlpha((int) (f3 * 255.0f));
        RectF rectF = bm.P;
        rectF.set(j3 - bm.O(1.5f), f8, bm.O(1.5f) + j3, f9);
        rectF.inset(-bm.O(0.66f), -bm.O(0.66f));
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
        rectF.set(j3 - bm.O(1.5f), f8, bm.O(1.5f) + j3, f9);
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint2);
    }

    public final void f(Canvas canvas, Paint paint, float f, float f2, float f3, float f4, float f5) {
        float f6;
        Paint paint2;
        float f7;
        float f8;
        float f9;
        if (f5 <= 0.0f) {
            return;
        }
        RectF rectF = bm.P;
        float f10 = 10.0f;
        rectF.set(f3 - bm.M(10.0f), f, bm.M(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.E1, this.F1, 255, 31);
        int i = (int) (255.0f * f5);
        Paint paint3 = this.A0;
        paint3.setAlpha(i);
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint3);
        if (this.Y0) {
            f6 = 2.5f;
        } else {
            f6 = 10.0f;
        }
        rectF.inset(bm.M(f6), bm.M(2.0f));
        boolean z = this.Y0;
        Paint paint4 = this.B0;
        if (z) {
            canvas.drawRoundRect(rectF, bm.M(3.0f), bm.M(3.0f), paint4);
        } else {
            canvas.drawRect(rectF, paint4);
        }
        float M = bm.M(2.0f);
        float M2 = bm.M(10.0f);
        Paint paint5 = this.C0;
        if (paint != null) {
            paint2 = paint;
        } else {
            paint2 = paint5;
        }
        paint5.setAlpha(255);
        paint2.setAlpha(i);
        if (this.Y0) {
            f7 = 2.0f;
        } else {
            f7 = 10.0f;
        }
        float y = ho4.y(bm.M(f7), M, 2.0f, f3);
        float f11 = f + f2;
        float f12 = (f11 - M2) / 2.0f;
        if (this.Y0) {
            f8 = 2.0f;
        } else {
            f8 = 10.0f;
        }
        float f13 = (f11 + M2) / 2.0f;
        rectF.set(y, f12, xu2.A(bm.M(f8), M, 2.0f, f3), f13);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, bm.M(1.0f), bm.M(1.0f), paint2);
            if (paint != null && !this.Y0) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, bm.M(1.0f), bm.M(1.0f), paint5);
            }
        }
        if (this.Y0) {
            f9 = 2.5f;
        } else {
            f9 = 10.0f;
        }
        float y2 = xr1.y(bm.M(f9), M, 2.0f, f4);
        if (this.Y0) {
            f10 = 2.5f;
        }
        rectF.set(y2, f12, ho4.w(bm.M(f10), M, 2.0f, f4), f13);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, bm.M(1.0f), bm.M(1.0f), paint2);
            if (paint != null) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, bm.M(1.0f), bm.M(1.0f), paint5);
            }
        }
        canvas.restore();
    }

    public final void g(Canvas canvas, k5c k5cVar, int i, int i2, float f, int i3, float f2, Paint paint) {
        a5c a5cVar;
        int i4;
        a5c a5cVar2;
        float f3;
        float f4;
        float f5;
        boolean z;
        float f6;
        int i5;
        float d;
        float f7;
        Bitmap bitmap;
        k5c k5cVar2 = k5cVar;
        int i6 = k5cVar2.f;
        if (i6 != 0) {
            float a = this.w1.a();
            float f8 = i6;
            float f9 = f8 * a;
            int min = Math.min(k5cVar2.d.size(), i2);
            if (a > 1.0f) {
                if (k5cVar2.k == null && !k5cVar2.l && k5cVar2.i != null && k5cVar2.f > 0 && k5cVar2.b > 0) {
                    k5cVar2.k = new a5c(k5cVar2.q, k5cVar2.i, 0L, k5cVar2.f, k5cVar2.g, k5cVar2.h);
                }
                a5cVar = k5cVar2.k;
            } else {
                a5cVar = null;
            }
            int i7 = (int) this.w1.e;
            if (a5cVar != null) {
                long j = k5cVar2.j;
                if (j == -1) {
                    j = 0;
                }
                float f10 = ((float) k5cVar2.b) / i7;
                i4 = i7;
                if (a5cVar.l != j || a5cVar.m != f10) {
                    a5cVar.a();
                    a5cVar.l = j;
                    a5cVar.m = f10;
                }
            } else {
                i4 = i7;
                if (a <= 1.0f && (a5cVar2 = k5cVar2.k) != null) {
                    a5cVar2.g();
                    k5cVar2.k = null;
                }
            }
            int i8 = -1;
            float f11 = Float.MAX_VALUE;
            int i9 = 0;
            int i10 = i;
            float f12 = f;
            while (i10 < min) {
                j5c j5cVar = (j5c) k5cVar2.d.get(i10);
                if (j5cVar.a != null && f12 < this.E1) {
                    float f13 = f12 + f9;
                    if (f13 > 0.0f) {
                        f3 = f8;
                        paint.setAlpha((int) (j5cVar.b.f(false, 1.0f) * 255.0f));
                        float height = i3 - ((int) ((j5cVar.a.getHeight() - f2) / 2.0f));
                        if (a <= 1.0f) {
                            canvas.drawBitmap(j5cVar.a, f12, height, paint);
                            f5 = a;
                            f4 = f9;
                            i10++;
                            f12 += f4;
                            k5cVar2 = k5cVar;
                            f8 = f3;
                            a = f5;
                            f9 = f4;
                            min = min;
                        } else {
                            int alpha = paint.getAlpha();
                            float min2 = Math.min(f13, this.E1);
                            f5 = a;
                            f4 = f9;
                            float max = Math.max(f12, (((float) Math.floor((-f12) / f3)) * f3) + f12);
                            while (max < min2) {
                                float f14 = max + f3;
                                if (f14 > f13) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    canvas.save();
                                    f6 = f14;
                                    i5 = min;
                                    canvas.clipRect(max, 0.0f, f13, this.F1);
                                } else {
                                    f6 = f14;
                                    i5 = min;
                                }
                                int min3 = Math.min(i4 - 1, (int) ((Math.round((max - f12) / f3) * i4) / f5)) + (i10 * i4);
                                i9++;
                                if (a5cVar == null) {
                                    d = 0.0f;
                                } else {
                                    d = a5cVar.d(min3);
                                }
                                if (d < 1.0f) {
                                    paint.setAlpha(alpha);
                                    f7 = d;
                                    canvas.drawBitmap(j5cVar.a, max, height, paint);
                                } else {
                                    f7 = d;
                                }
                                if (f7 > 0.0f) {
                                    paint.setAlpha((int) (alpha * f7));
                                    z4c z4cVar = (z4c) a5cVar.g.get(min3);
                                    if (z4cVar == null) {
                                        bitmap = null;
                                    } else {
                                        bitmap = z4cVar.a;
                                    }
                                    canvas.drawBitmap(bitmap, max, height, paint);
                                } else if (a5cVar != null && this.w1.d && a5cVar.h(min3)) {
                                    float abs = Math.abs(((f3 / 2.0f) + max) - this.h1);
                                    if (abs < f11) {
                                        f11 = abs;
                                        i8 = min3;
                                    }
                                }
                                if (z) {
                                    canvas.restore();
                                }
                                max = f6;
                                min = i5;
                            }
                            i10++;
                            f12 += f4;
                            k5cVar2 = k5cVar;
                            f8 = f3;
                            a = f5;
                            f9 = f4;
                            min = min;
                        }
                    }
                }
                f3 = f8;
                f5 = a;
                f4 = f9;
                i10++;
                f12 += f4;
                k5cVar2 = k5cVar;
                f8 = f3;
                a = f5;
                f9 = f4;
                min = min;
            }
            if (a5cVar != null) {
                a5cVar.i = Math.max(a5cVar.i, (i9 / 2) + i9);
                if (i8 >= 0) {
                    a5cVar.f(i8);
                }
            }
        }
    }

    public int getContentHeight() {
        float f;
        float collageHeight;
        float f2;
        float f3 = this.I1;
        float f4 = 0.0f;
        if (this.h != null) {
            f = getVideoHeight() + bm.M(4.0f);
        } else {
            f = 0.0f;
        }
        float f5 = f3 + f;
        if (this.s.isEmpty()) {
            collageHeight = 0.0f;
        } else {
            collageHeight = getCollageHeight() + bm.M(4.0f);
        }
        float f6 = f5 + collageHeight;
        if (this.F) {
            f2 = getRoundHeight() + bm.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        float f7 = f6 + f2;
        if (this.O) {
            f4 = bm.M(4.0f) + getAudioHeight();
        }
        return (int) (f7 + f4 + this.I1);
    }

    public int getMaxCount() {
        return this.c0;
    }

    public long getMaxScrollDuration() {
        if (this.s.isEmpty()) {
            return Math.max(120000L, ((float) l()) * 1.5f);
        }
        return 70000L;
    }

    public int getTimelineHeight() {
        return bm.Y1(this.j0.c, bm.M(28.0f) + this.I1 + this.I1, getContentHeight());
    }

    public final float h(int i) {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float f = this.D1;
        float f2 = (this.z1 - ((float) this.f)) / ((float) min);
        b5c b5cVar = this.w1;
        float j = xr1.j(b5cVar.f, b5cVar.c.c, b5cVar.a() * f2, f, this.H1 + this.G1);
        if (i != 2) {
            if (i != 3) {
                if (i != 6) {
                    if (i != 7) {
                        if (i != 10) {
                            if (i != 11) {
                                if (i != 13) {
                                    if (i != 14) {
                                        return j;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return bm.O(5.0f) + j;
        }
        return j - bm.O(5.0f);
    }

    public final boolean i(int i) {
        if (!this.Y0 && this.k0) {
            if (i == 2 || i == 3 || i == 6 || i == 7 || i == 10 || i == 11 || i == 13 || i == 14) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j() {
        int i;
        b5c b5cVar = this.w1;
        if (b5cVar.d) {
            if (this.o1) {
                i = 0;
            } else {
                i = this.i1;
            }
            if (q(i)) {
                b5cVar.b((this.z1 - ((float) this.f)) / ((float) Math.min(getBaseDuration(), getMaxScrollDuration())));
            }
        }
    }

    public final void k(ViewGroup viewGroup, k0c k0cVar, an0 an0Var, knb knbVar) {
        int i;
        int i2 = this.m1;
        try {
            if (i2 == 2 && this.O) {
                wya wyaVar = new wya(getContext(), 0);
                wyaVar.b = 0.0f;
                wyaVar.c = 1.5f;
                wyaVar.c(this.W);
                wyaVar.h = new cqc(this) {
                    public final m5c b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        m5c m5cVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                m5cVar.h.i = f.floatValue();
                                f5c f5cVar = m5cVar.a;
                                if (f5cVar != null) {
                                    f5cVar.I(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                m5cVar.getClass();
                                m5cVar.W = f.floatValue();
                                f5c f5cVar2 = m5cVar.a;
                                if (f5cVar2 != null) {
                                    f5cVar2.k(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                m5cVar.getClass();
                                m5cVar.M = f.floatValue();
                                f5c f5cVar3 = m5cVar.a;
                                if (f5cVar3 != null) {
                                    f5cVar3.f(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                long min = Math.min(getBaseDuration(), getMaxScrollDuration());
                int i3 = this.E1;
                int i4 = this.H1;
                int i5 = this.G1;
                float min2 = Math.min((i3 - i4) - i5, ((((bm.V1(this.U, 1.0f, this.g0.c) * ((float) this.S)) + ((float) (this.R - this.f))) / ((float) min)) * this.D1) + i4 + i5);
                g16 I = g16.I(viewGroup, k0cVar, this);
                I.q(wyaVar);
                I.o(true);
                I.b(2131232122, wi6.M0(2131744201, null), new d5c(this, (byte) 2), false);
                I.Y(5);
                I.l0 = true;
                I.d0((-(this.E1 - min2)) + bm.M(18.0f), this.G0.top);
                I.c0();
                I.U(an0Var, -knbVar.getX(), -knbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 1 && this.F) {
                wya wyaVar2 = new wya(getContext(), 0);
                wyaVar2.b = 0.0f;
                wyaVar2.c = 1.5f;
                wyaVar2.c(this.M);
                wyaVar2.h = new cqc(this) {
                    public final m5c b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        m5c m5cVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                m5cVar.h.i = f.floatValue();
                                f5c f5cVar = m5cVar.a;
                                if (f5cVar != null) {
                                    f5cVar.I(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                m5cVar.getClass();
                                m5cVar.W = f.floatValue();
                                f5c f5cVar2 = m5cVar.a;
                                if (f5cVar2 != null) {
                                    f5cVar2.k(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                m5cVar.getClass();
                                m5cVar.M = f.floatValue();
                                f5c f5cVar3 = m5cVar.a;
                                if (f5cVar3 != null) {
                                    f5cVar3.f(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                long min3 = Math.min(getBaseDuration(), getMaxScrollDuration());
                int i6 = this.E1;
                int i7 = this.H1;
                int i8 = this.G1;
                float min4 = Math.min((i6 - i7) - i8, ((((bm.V1(this.L, 1.0f, this.e0.c) * ((float) this.I)) + ((float) (this.J - this.f))) / ((float) min3)) * this.D1) + i7 + i8);
                g16 I2 = g16.I(viewGroup, k0cVar, this);
                I2.q(wyaVar2);
                I2.o(true);
                I2.b(2131232122, wi6.M0(2131743965, null), new d5c(this, (byte) 3), false);
                I2.Y(5);
                I2.l0 = true;
                I2.d0((-(this.E1 - min4)) + bm.M(18.0f), this.y0.top);
                I2.c0();
                I2.U(an0Var, -knbVar.getX(), -knbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 0 && this.h != null) {
                wya wyaVar3 = new wya(getContext(), 0);
                wyaVar3.b = 0.0f;
                wyaVar3.c = 1.5f;
                wyaVar3.c(this.h.i);
                wyaVar3.h = new cqc(this) {
                    public final m5c b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        m5c m5cVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                m5cVar.h.i = f.floatValue();
                                f5c f5cVar = m5cVar.a;
                                if (f5cVar != null) {
                                    f5cVar.I(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                m5cVar.getClass();
                                m5cVar.W = f.floatValue();
                                f5c f5cVar2 = m5cVar.a;
                                if (f5cVar2 != null) {
                                    f5cVar2.k(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                m5cVar.getClass();
                                m5cVar.M = f.floatValue();
                                f5c f5cVar3 = m5cVar.a;
                                if (f5cVar3 != null) {
                                    f5cVar3.f(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                g16 I3 = g16.I(viewGroup, k0cVar, this);
                I3.q(wyaVar3);
                I3.Y(5);
                I3.l0 = true;
                I3.d0(bm.M(18.0f), this.u0.top);
                I3.c0();
                I3.U(an0Var, -knbVar.getX(), -knbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 3 && (i = this.n1) >= 0) {
                ArrayList arrayList = this.s;
                if (i < arrayList.size()) {
                    g5c g5cVar = (g5c) arrayList.get(this.n1);
                    wya wyaVar4 = new wya(getContext(), 0);
                    wyaVar4.b = 0.0f;
                    wyaVar4.c = 1.5f;
                    wyaVar4.c(g5cVar.i);
                    wyaVar4.h = new co9(this, g5cVar, (byte) 27);
                    g16 I4 = g16.I(viewGroup, k0cVar, this);
                    I4.q(wyaVar4);
                    I4.Y(5);
                    I4.l0 = true;
                    I4.d0(bm.M(18.0f), g5cVar.j.top);
                    I4.c0();
                    I4.U(an0Var, -knbVar.getX(), -knbVar.getY());
                    performHapticFeedback(0, 1);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final long l() {
        return this.c0 * 59000;
    }

    public final long m() {
        return Math.max(1000.0f, ((float) Math.min(getBaseDuration(), 59000L)) * 0.15f);
    }

    public final void n(float f) {
        float f2;
        float f3;
        float f4;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long k;
        long j6;
        long k2;
        g5c g5cVar = this.h;
        if (g5cVar == null && !this.F) {
            long j7 = this.R;
            long k3 = Utilities.k(j7 + f, 0L, -(this.S - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.R = k3;
            float f5 = (float) (k3 - j7);
            this.T = Utilities.i(this.T - (f5 / ((float) this.S)), 1.0f, 0.0f);
            this.U = Utilities.i(this.U - (f5 / ((float) this.S)), 1.0f, 0.0f);
            f5c f5cVar = this.a;
            if (f5cVar != null) {
                f5cVar.Y(this.T);
                this.a.V(this.U);
            }
        } else if (this.Q) {
            if (g5cVar != null) {
                float f6 = g5cVar.g;
                long j8 = g5cVar.e;
                f2 = ((float) j8) * f6;
                float f7 = g5cVar.h;
                f3 = ((float) j8) * f7;
                f4 = (f7 - f6) * ((float) j8);
            } else {
                float f8 = this.K;
                long j9 = this.I;
                f2 = f8 * ((float) j9);
                float f9 = this.L;
                f3 = ((float) j9) * f9;
                f4 = ((float) j9) * (f9 - f8);
            }
            float f10 = this.U;
            float f11 = (float) this.S;
            long j10 = f3 - (f10 * f11);
            float f12 = this.T;
            long j11 = f2 - (f12 * f11);
            float min = Math.min(f10 - f12, f4 / f11);
            long j12 = this.R;
            long j13 = f;
            long j14 = j12 + j13;
            if (j14 > j10) {
                float i = Utilities.i(((f3 - ((float) j12)) - ((float) j13)) / ((float) this.S), 1.0f, min);
                this.U = i;
                float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                this.T = i2;
                float f13 = this.U;
                float f14 = (float) this.S;
                long j15 = f3 - (f13 * f14);
                long j16 = f2 - (i2 * f14);
                if (j15 < j16) {
                    j4 = j16;
                    j3 = j15;
                } else {
                    j3 = j16;
                    j4 = j15;
                }
                this.R = Utilities.k(this.R + j13, j4, j3);
                f5c f5cVar2 = this.a;
                if (f5cVar2 != null) {
                    f5cVar2.Y(this.T);
                    this.a.V(this.U);
                }
            } else if (j14 < j11) {
                float i3 = Utilities.i(((f2 - ((float) j12)) - ((float) j13)) / ((float) this.S), 1.0f - min, 0.0f);
                this.T = i3;
                float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                this.U = i4;
                float f15 = (float) this.S;
                long j17 = f3 - (i4 * f15);
                long j18 = f2 - (this.T * f15);
                if (j17 < j18) {
                    j2 = j18;
                    j = j17;
                } else {
                    j = j18;
                    j2 = j17;
                }
                this.R = Utilities.k(this.R + j13, j2, j);
                f5c f5cVar3 = this.a;
                if (f5cVar3 != null) {
                    f5cVar3.Y(this.T);
                    this.a.V(this.U);
                }
            } else {
                this.R = j14;
            }
        } else {
            long j19 = this.R + f;
            float f16 = (float) this.S;
            this.R = Utilities.k(j19, ((float) getBaseDuration()) - (this.U * f16), (-this.T) * f16);
        }
        invalidate();
        f5c f5cVar4 = this.a;
        if (f5cVar4 != null) {
            f5cVar4.i0(this.R + (this.T * ((float) this.S)));
        }
        if (!this.p1) {
            f5c f5cVar5 = this.a;
            if (f5cVar5 != null) {
                f5cVar5.E(true);
                g5c g5cVar2 = this.h;
                if (g5cVar2 != null) {
                    long j20 = this.R + (this.T * ((float) this.S));
                    float f17 = g5cVar2.h;
                    float f18 = (float) g5cVar2.e;
                    k2 = Utilities.k(j20, f17 * f18, g5cVar2.g * f18);
                } else if (this.F) {
                    long j21 = this.R + (this.T * ((float) this.S));
                    float f19 = this.L;
                    float f20 = (float) this.I;
                    k2 = Utilities.k(j21, f19 * f20, this.K * f20);
                } else {
                    float f21 = this.T;
                    k2 = Utilities.k(f21 * ((float) j6), this.S, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.d1 = this.e;
                    this.c1.f(true, 1.0f);
                }
                f5c f5cVar6 = this.a;
                this.e = k2;
                f5cVar6.p(k2, false);
                return;
            } else if (!this.u1) {
                return;
            }
        }
        g5c g5cVar3 = this.h;
        if (g5cVar3 != null) {
            long j22 = this.R + (this.T * ((float) this.S));
            float f22 = g5cVar3.h;
            float f23 = (float) g5cVar3.e;
            k = Utilities.k(j22, f22 * f23, g5cVar3.g * f23);
            this.e = k;
        } else if (this.F && g5cVar3 != null) {
            long j23 = this.R + (this.T * ((float) this.S));
            float f24 = this.L;
            float f25 = (float) g5cVar3.e;
            k = Utilities.k(j23, f24 * f25, this.K * f25);
            this.e = k;
        } else {
            float f26 = this.T;
            k = Utilities.k(f26 * ((float) j5), this.S, 0L);
            this.e = k;
        }
        f5c f5cVar7 = this.a;
        if (f5cVar7 != null) {
            f5cVar7.p(k, false);
        }
    }

    public final void o(g5c g5cVar, float f) {
        long j;
        long k;
        long j2;
        long k2;
        long j3;
        long j4;
        long j5;
        long j6;
        if (g5cVar != null) {
            g5c g5cVar2 = this.w;
            if (g5cVar2 != g5cVar && g5cVar2 != null) {
                if (this.n == this.s.indexOf(g5cVar)) {
                    g5c g5cVar3 = this.w;
                    float f2 = (float) g5cVar3.e;
                    float f3 = g5cVar.h;
                    float f4 = (float) g5cVar.e;
                    float f5 = g5cVar.g;
                    long j7 = (f2 * 0.0f) - (f5 * f4);
                    float min = Math.min(f3 - f5, ((g5cVar3.h - g5cVar3.g) * f2) / f4);
                    long j8 = g5cVar.f;
                    long j9 = f;
                    long j10 = j8 + j9;
                    if (j10 > (f2 * 1.0f) - (f3 * f4)) {
                        g5c g5cVar4 = this.w;
                        float i = Utilities.i((((g5cVar4.h * ((float) g5cVar4.e)) - ((float) j8)) - ((float) j9)) / ((float) g5cVar.e), 1.0f, min);
                        g5cVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        g5cVar.g = i2;
                        g5c g5cVar5 = this.w;
                        float f6 = g5cVar5.h;
                        float f7 = (float) g5cVar5.e;
                        float f8 = g5cVar.h;
                        float f9 = (float) g5cVar.e;
                        long j11 = (f6 * f7) - (f8 * f9);
                        long j12 = (g5cVar5.g * f7) - (i2 * f9);
                        if (j11 < j12) {
                            j6 = j12;
                            j5 = j11;
                        } else {
                            j5 = j12;
                            j6 = j11;
                        }
                        g5cVar.f = Utilities.k(g5cVar.f + j9, j6, j5);
                        f5c f5cVar = this.a;
                        if (f5cVar != null) {
                            f5cVar.T(g5cVar.g, g5cVar.a);
                            this.a.a0(g5cVar.h, g5cVar.a);
                        }
                    } else if (j10 < j7) {
                        g5c g5cVar6 = this.w;
                        float i3 = Utilities.i((((g5cVar6.g * ((float) g5cVar6.e)) - ((float) j8)) - ((float) j9)) / ((float) g5cVar.e), 1.0f - min, 0.0f);
                        g5cVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        g5cVar.h = i4;
                        g5c g5cVar7 = this.w;
                        float f10 = g5cVar7.h;
                        float f11 = (float) g5cVar7.e;
                        float f12 = (float) g5cVar.e;
                        long j13 = (f10 * f11) - (i4 * f12);
                        long j14 = (g5cVar7.g * f11) - (g5cVar.g * f12);
                        if (j13 < j14) {
                            j4 = j14;
                            j3 = j13;
                        } else {
                            j3 = j14;
                            j4 = j13;
                        }
                        g5cVar.f = Utilities.k(g5cVar.f + j9, j4, j3);
                        f5c f5cVar2 = this.a;
                        if (f5cVar2 != null) {
                            f5cVar2.T(g5cVar.g, g5cVar.a);
                            this.a.a0(g5cVar.h, g5cVar.a);
                        }
                    } else {
                        g5cVar.f = j10;
                    }
                } else {
                    long j15 = g5cVar.f + f;
                    float f13 = (float) g5cVar.e;
                    g5cVar.f = Utilities.k(j15, ((float) getBaseDuration()) - (g5cVar.h * f13), (-g5cVar.g) * f13);
                }
            }
            invalidate();
            f5c f5cVar3 = this.a;
            if (f5cVar3 != null) {
                f5cVar3.h0(g5cVar.a, g5cVar.f);
            }
            if (!this.p1) {
                f5c f5cVar4 = this.a;
                if (f5cVar4 != null) {
                    f5cVar4.E(true);
                    g5c g5cVar8 = this.w;
                    if (g5cVar8 != g5cVar && g5cVar8 != null) {
                        long j16 = g5cVar.f + (g5cVar.g * ((float) g5cVar.e));
                        float f14 = g5cVar8.h;
                        float f15 = (float) g5cVar8.e;
                        k2 = Utilities.k(j16, f14 * f15, g5cVar8.g * f15);
                    } else {
                        float f16 = g5cVar.g;
                        k2 = Utilities.k(f16 * ((float) j2), g5cVar.e, 0L);
                    }
                    g5c g5cVar9 = this.w;
                    if (g5cVar9 != g5cVar && g5cVar9 != null && Math.abs(this.e - k2) > 400) {
                        this.d1 = this.e;
                        this.c1.f(true, 1.0f);
                    }
                    f5c f5cVar5 = this.a;
                    this.e = k2;
                    f5cVar5.p(k2, false);
                    return;
                } else if (!this.u1) {
                    return;
                }
            }
            g5c g5cVar10 = this.w;
            if (g5cVar10 != g5cVar && g5cVar10 != null) {
                long j17 = g5cVar.f + (g5cVar.g * ((float) g5cVar.e));
                float f17 = g5cVar10.h;
                float f18 = (float) g5cVar10.e;
                k = Utilities.k(j17, f17 * f18, g5cVar10.g * f18);
                this.e = k;
            } else {
                float f19 = g5cVar.g;
                k = Utilities.k(f19 * ((float) j), g5cVar.e, 0L);
                this.e = k;
            }
            f5c f5cVar6 = this.a;
            if (f5cVar6 != null) {
                f5cVar6.p(k, false);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.M0.setTextSize(bm.M(12.0f));
        this.Q0.setTextSize(bm.M(12.0f));
        int M = bm.M(12.0f);
        this.H1 = M;
        int M2 = bm.M(5.0f);
        this.I1 = M2;
        setPadding(M, M2, bm.M(12.0f), bm.M(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.E1 = size;
        int M3 = bm.M(388.0f);
        this.F1 = M3;
        setMeasuredDimension(size, M3);
        int M4 = bm.M(10.0f);
        this.G1 = M4;
        this.D1 = (this.E1 - (M4 << 1)) - (this.H1 << 1);
        g5c g5cVar = this.h;
        if (g5cVar != null && g5cVar.d != null && g5cVar.c == null) {
            g5cVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                g5c g5cVar2 = (g5c) obj;
                if (g5cVar2.d != null && g5cVar2.c == null) {
                    g5cVar2.a(false);
                    g5cVar2.b();
                }
            }
        }
        if (this.P != null && this.b0 == null) {
            v();
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m5c.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        g5c g5cVar = this.h;
        long j = g5cVar.e;
        this.f = Utilities.k((((g5cVar.h + g5cVar.g) / 2.0f) * ((float) j)) - (((float) min) / 2.0f), j - min, 0L);
        invalidate();
    }

    public final boolean q(int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m5c.q(int):boolean");
    }

    public final void r(boolean z) {
        boolean z2 = true;
        if (z && this.F) {
            this.H = true;
            this.Q = false;
        } else {
            this.H = false;
            if (!this.O || this.h != null) {
                z2 = false;
            }
            this.Q = z2;
        }
        invalidate();
    }

    public final boolean s(boolean z, float f) {
        long j;
        g5c g5cVar;
        g5c g5cVar2 = this.h;
        ArrayList arrayList = this.s;
        if (g5cVar2 != null || this.O || !arrayList.isEmpty()) {
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            b5c b5cVar = this.w1;
            float a = ((((f - this.H1) - this.G1) / this.D1) - (b5cVar.f * b5cVar.c.c)) / b5cVar.a();
            g5c g5cVar3 = this.w;
            if (g5cVar3 != null) {
                j = (g5cVar3.g * ((float) g5cVar3.e)) + ((float) g5cVar3.f);
            } else {
                j = 0;
            }
            float f2 = a * ((float) min);
            if (g5cVar3 == null) {
                if (this.h == null) {
                    j = this.R;
                } else {
                    j = 0;
                }
            }
            long i = Utilities.i((f2 - ((float) j)) + ((float) this.f), (float) getBaseDuration(), 0.0f);
            g5c g5cVar4 = this.h;
            if (g5cVar4 != null) {
                float f3 = ((float) i) / ((float) g5cVar4.e);
                if (f3 < g5cVar4.g || f3 > g5cVar4.h) {
                    return false;
                }
            }
            if (this.w == null || (i >= 0 && i < (g5cVar.h - g5cVar.g) * ((float) g5cVar.e))) {
                if (this.O && g5cVar4 == null && arrayList.isEmpty()) {
                    float f4 = ((float) i) / ((float) this.S);
                    if (f4 < this.T || f4 > this.U) {
                        return false;
                    }
                }
                this.e = i;
                invalidate();
                f5c f5cVar = this.a;
                if (f5cVar != null) {
                    f5cVar.p(i, z);
                }
                fr9 fr9Var = this.e1;
                if (fr9Var != null) {
                    bm.r(fr9Var);
                    this.e1 = null;
                }
                if (z) {
                    fr9 fr9Var2 = new fr9(this, i, (byte) 9);
                    this.e1 = fr9Var2;
                    bm.h3(fr9Var2, 150L);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public void setCollage(ArrayList<hkb> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        k5c k5cVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            g5c g5cVar = (g5c) arrayList2.get(i);
            if (g5cVar != null && (k5cVar = g5cVar.c) != null) {
                k5cVar.a();
            }
            i++;
        }
        arrayList2.clear();
        int i2 = 0;
        while (true) {
            arrayList3 = this.r;
            if (i2 >= arrayList3.size()) {
                break;
            }
            e5c e5cVar = (e5c) arrayList3.get(i2);
            if (e5cVar != null) {
                e5cVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.i0.f(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                hkb hkbVar = arrayList.get(i3);
                if (hkbVar.K) {
                    g5c g5cVar2 = new g5c(this);
                    g5cVar2.a = i3;
                    g5cVar2.b = false;
                    g5cVar2.d = hkbVar.L.getAbsolutePath();
                    g5cVar2.e = hkbVar.h0;
                    g5cVar2.f = hkbVar.X;
                    g5cVar2.i = hkbVar.P;
                    g5cVar2.g = hkbVar.V;
                    g5cVar2.h = hkbVar.W;
                    g5cVar2.a(false);
                    g5cVar2.b();
                    arrayList2.add(g5cVar2);
                }
            }
        }
        w();
        this.n = 0;
    }

    public void setDelegate(f5c f5cVar) {
        this.a = f5cVar;
    }

    public void setMaxCount(int i) {
        this.c0 = i;
    }

    public void setOnHeightChange(Runnable runnable) {
        this.d = runnable;
    }

    public void setOnTimelineClick(Runnable runnable) {
        this.b = runnable;
    }

    public void setProgress(long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m5c.setProgress(long):void");
    }

    public void setRoundNull(boolean z) {
        t(null, 0L, 0L, 0.0f, 0.0f, 0.0f, z);
    }

    public void setTimeHintContainer(ViewGroup viewGroup) {
        this.y1.h(viewGroup);
    }

    public void setVideoLeft(float f) {
        g5c g5cVar = this.h;
        if (g5cVar == null) {
            return;
        }
        g5cVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        g5c g5cVar = this.h;
        if (g5cVar == null) {
            return;
        }
        g5cVar.h = f;
        invalidate();
    }

    public final void t(String str, long j, long j2, float f, float f2, float f3, boolean z) {
        boolean z2;
        long j3;
        boolean z3;
        boolean z4;
        g5c g5cVar;
        long maxScrollDuration;
        if (TextUtils.equals(this.G, str)) {
            return;
        }
        k5c k5cVar = this.N;
        Long l = null;
        if (k5cVar != null) {
            k5cVar.a();
            this.N = null;
        }
        long j4 = this.I;
        if (str != null) {
            this.G = str;
            this.I = j;
            this.J = j2 - (((float) j) * f);
            this.K = f;
            this.L = f2;
            this.M = f3;
            if (getMeasuredWidth() > 0 && this.N == null && ((g5cVar = this.h) == null || g5cVar.e >= 1)) {
                String str2 = this.G;
                int i = this.E1;
                int i2 = this.H1;
                int i3 = (i - i2) - i2;
                int M = bm.M(38.0f);
                long j5 = this.I;
                if (j5 > 2) {
                    l = Long.valueOf(j5);
                }
                g5c g5cVar2 = this.h;
                if (g5cVar2 != null) {
                    maxScrollDuration = g5cVar2.e;
                } else {
                    maxScrollDuration = getMaxScrollDuration();
                }
                j3 = j4;
                z2 = false;
                z3 = true;
                this.N = new k5c(this, false, str2, i3, M, l, maxScrollDuration, -1L, -1L, new d5c(this, (byte) 1));
            } else {
                z2 = false;
                j3 = j4;
                z3 = true;
            }
            if (this.h == null) {
                this.Q = z2;
                this.H = z3;
            }
        } else {
            z2 = false;
            j3 = j4;
            z3 = true;
            this.G = null;
            this.I = 1L;
            this.H = false;
        }
        if (this.G != null) {
            z4 = z3;
        } else {
            z4 = z2;
        }
        this.F = z4;
        if (j3 != j && this.h == null && this.b0 != null) {
            this.a0 = z3;
            v();
        }
        if (this.O && this.F && this.h == null) {
            this.T = 0.0f;
            this.U = Utilities.i(((float) j) / ((float) this.S), 1.0f, 0.0f);
        }
        if (!z) {
            this.e0.g(this.H, z3);
            this.g0.g(this.Q, z3);
            this.d0.g(this.F, z3);
        }
        invalidate();
    }

    public final void u(boolean z, String str, long j, float f) {
        String str2;
        g5c g5cVar = this.h;
        if (g5cVar == null) {
            str2 = null;
        } else {
            str2 = g5cVar.d;
        }
        if (TextUtils.equals(str2, str)) {
            return;
        }
        g5c g5cVar2 = this.h;
        if (g5cVar2 != null) {
            k5c k5cVar = g5cVar2.c;
            if (k5cVar != null) {
                k5cVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            g5c g5cVar3 = new g5c(this);
            this.h = g5cVar3;
            g5cVar3.b = z;
            g5cVar3.d = str;
            g5cVar3.e = j;
            g5cVar3.i = f;
            g5cVar3.a(false);
        } else {
            this.h = null;
            this.f = 0L;
        }
        if (!this.F) {
            this.H = false;
        }
        this.e = 0L;
        invalidate();
    }

    public final void v() {
        if (getMeasuredWidth() > 0) {
            if (this.b0 == null || this.a0) {
                this.b0 = new e5c(this, this.P, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.V = false;
                this.h0.f(true, 1.0f);
            }
        }
    }

    public final void w() {
        g5c g5cVar;
        jla jlaVar = new jla((byte) 17);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, jlaVar);
        if (arrayList.isEmpty()) {
            g5cVar = null;
        } else {
            g5cVar = (g5c) arrayList.get(0);
        }
        this.w = g5cVar;
        if (g5cVar != null) {
            long j = g5cVar.f;
        }
    }

    public final void x() {
        int i = this.i1;
        if (i == 0) {
            if (i(this.j1)) {
                i = this.j1;
                this.i1 = i;
                this.l1 = this.k1;
                this.o1 = false;
            } else {
                return;
            }
        }
        if (i(i) && q(this.i1)) {
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            this.y1.c();
            float f = (float) min;
            b5c b5cVar = this.w1;
            b5cVar.g((this.z1 - ((float) this.f)) / f, Math.round(Utilities.i(f / 2500.0f, 12.0f, 2.0f)));
            b5cVar.f(this.h1, this.H1 + this.G1, this.D1);
            b5cVar.d(this.A1, false);
            y();
        }
    }

    public final void y() {
        int i;
        float f;
        long j;
        float f2;
        long j2;
        int i2;
        if (this.o1) {
            i = 0;
        } else {
            i = this.i1;
        }
        b5c b5cVar = this.w1;
        if ((!b5cVar.d && !this.p1) || !q(i)) {
            this.y1.b();
            return;
        }
        float h = h(i);
        float contentHeight = ((this.F1 - getContentHeight()) + this.I1) - bm.O(4.0f);
        long j3 = this.A1;
        long j4 = -1;
        if (b5cVar.d) {
            if (i != 2 && i != 3) {
                if (i != 6 && i != 7) {
                    if (i != 10 && i != 11) {
                        if ((i == 13 || i == 14) && (i2 = this.l1) >= 0) {
                            ArrayList arrayList = this.s;
                            if (i2 < arrayList.size()) {
                                g5c g5cVar = (g5c) arrayList.get(this.l1);
                                f = g5cVar.h - g5cVar.g;
                                j = g5cVar.e;
                                j4 = f * ((float) j);
                            }
                        }
                    } else {
                        f2 = this.L - this.K;
                        j2 = this.I;
                    }
                } else {
                    f2 = this.U - this.T;
                    j2 = this.S;
                }
                j4 = f2 * ((float) j2);
            } else {
                g5c g5cVar2 = this.h;
                if (g5cVar2 != null) {
                    f = g5cVar2.h - g5cVar2.g;
                    j = g5cVar2.e;
                    j4 = f * ((float) j);
                }
            }
        }
        this.y1.i(h, contentHeight, j3, j4);
    }
}
