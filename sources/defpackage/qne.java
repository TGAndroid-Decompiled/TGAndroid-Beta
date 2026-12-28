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
public final class qne extends View {
    private final Path A0;
    public final hne A1;
    public final RectF B0;
    public final rse B1;
    private final Path C0;
    public float C1;
    public final Paint D0;
    public long D1;
    public final Paint E0;
    public int E1;
    public final Paint F0;
    public final float[] F1;
    public final Paint G0;
    public int G1;
    private final Path H;
    public final Paint H0;
    public int H1;
    public boolean I;
    public final TextPaint I0;
    public int I1;
    public String J;
    public final RectF J0;
    public int J1;
    public boolean K;
    private final Path K0;
    public int K1;
    public long L;
    public final Paint L0;
    public int L1;
    public long M;
    public final pne M0;
    public float N;
    public final Paint N0;
    public float O;
    public final Drawable O0;
    public float P;
    public final TextPaint P0;
    public one Q;
    public StaticLayout Q0;
    public boolean R;
    public float R0;
    public String S;
    public float S0;
    public boolean T;
    public final TextPaint T0;
    public long U;
    public StaticLayout U0;
    public long V;
    public float V0;
    public float W;
    public float W0;
    public final LinearGradient X0;
    public final Matrix Y0;
    public final Paint Z0;
    public jne a;
    public float a0;
    public final h3a a1;
    public Runnable b;
    public boolean b0;
    public boolean b1;
    public int c;
    public float c0;
    public final n4b c1;
    public Runnable d;
    public boolean d0;
    public long d1;
    public long e;
    public ine e0;
    public long e1;
    public long f;
    public int f0;
    public final sn f1;
    public final sn g0;
    public long g1;
    public kne h;
    public final sn h0;
    public vx9 h1;
    public final sn i0;
    public long i1;
    public final sn j0;
    public long j1;
    public final sn k0;
    public float k1;
    public final sn l0;
    public int l1;
    public final sn m0;
    public int m1;
    public int n;
    public boolean n0;
    public int n1;
    public final tn0 o0;
    public int o1;
    public final xn0 p0;
    public int p1;
    public final xn0 q0;
    public int q1;
    public final ArrayList r;
    public final xn0 r0;
    public boolean r1;
    public final ArrayList s;
    public final RectF s0;
    public boolean s1;
    private final Path t0;
    public float t1;
    public final qfe u0;
    public boolean u1;
    public final Drawable v0;
    public VelocityTracker v1;
    public kne w;
    public final pne w0;
    public boolean w1;
    public final Paint x;
    public final RectF x0;
    public boolean x1;
    private final Path y;
    public final Paint y0;
    public float y1;
    private final Path z0;
    public final fne z1;

    public qne(Context context, ViewGroup viewGroup, kjb kjbVar, wie wieVar, tn0 tn0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.H = new Path();
        this.f0 = 1;
        h63 h63Var = h63.h;
        this.g0 = new sn(this, 0L, 360L, h63Var);
        this.h0 = new sn(360L, this, h63Var);
        this.i0 = new sn(this, 0L, 360L, h63Var);
        this.j0 = new sn(360L, this, h63Var);
        this.k0 = new sn(this, 0L, 360L, h63Var);
        this.l0 = new sn(this, 0L, 360L, h63Var);
        this.m0 = new sn(this, 0L, 320L, h63Var);
        this.n0 = true;
        this.s0 = new RectF();
        this.t0 = new Path();
        this.w0 = new pne();
        this.x0 = new RectF();
        this.y0 = new Paint(3);
        this.z0 = new Path();
        this.A0 = new Path();
        this.B0 = new RectF();
        this.C0 = new Path();
        Paint paint = new Paint(1);
        this.D0 = paint;
        Paint paint2 = new Paint(1);
        this.E0 = paint2;
        Paint paint3 = new Paint(1);
        this.F0 = paint3;
        Paint paint4 = new Paint(1);
        this.G0 = paint4;
        Paint paint5 = new Paint(1);
        this.H0 = paint5;
        TextPaint textPaint = new TextPaint(1);
        this.I0 = textPaint;
        this.J0 = new RectF();
        this.K0 = new Path();
        Paint paint6 = new Paint(1);
        this.L0 = paint6;
        this.M0 = new pne();
        Paint paint7 = new Paint(1);
        this.N0 = paint7;
        TextPaint textPaint2 = new TextPaint(1);
        this.P0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.T0 = textPaint3;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 16.0f, 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.X0 = linearGradient;
        this.Y0 = new Matrix();
        Paint paint8 = new Paint(1);
        this.Z0 = paint8;
        this.a1 = new h3a(getContext(), null);
        this.d1 = -1L;
        this.e1 = -1L;
        this.f1 = new sn(0.0f, this, 0L, 340L, h63Var);
        this.g1 = -1L;
        this.l1 = -1;
        this.m1 = -1;
        this.n1 = -1;
        this.o1 = -1;
        this.p1 = -1;
        this.q1 = -1;
        this.t1 = 1.0f;
        this.w1 = true;
        this.x1 = false;
        this.z1 = new fne(this, new uce(this, (byte) 5));
        this.A1 = new hne(this, (byte) 0);
        this.B1 = new rse(this);
        this.F1 = new float[8];
        paint7.setColor(Integer.MAX_VALUE);
        textPaint2.setTextSize(nm.M(12.0f));
        textPaint2.setTypeface(nm.o());
        textPaint2.setColor(-1);
        textPaint3.setTextSize(nm.M(12.0f));
        textPaint3.setColor(-1);
        paint6.setColor(1090519039);
        paint8.setShader(linearGradient);
        paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        paint.setShadowLayer(nm.M(1.0f), 0.0f, nm.M(1.0f), 436207616);
        textPaint.setTextSize(nm.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(nm.M(2.0f), 0.0f, nm.M(2.0f), 1073741824);
        textPaint.setTypeface(nm.o());
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-16777216);
        paint5.setColor(-1);
        paint4.setColor(637534208);
        this.u0 = new qfe(ki6.M0(2131743906, null), 12.0f, nm.o());
        Drawable mutate = getContext().getResources().getDrawable(2131232820).mutate();
        this.v0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231197).mutate();
        this.O0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0 = tn0Var;
        this.p0 = new xn0(tn0Var, this, 0, false);
        this.q0 = new xn0(tn0Var, this, 3, false);
        this.r0 = new xn0(tn0Var, this, 4, false);
        this.c1 = new n4b(this, viewGroup, wieVar, tn0Var, kjbVar, (byte) 9);
    }

    private float getAudioHeight() {
        return nm.Y1(this.j0.e(this.T), nm.M(28.0f), nm.M(38.0f));
    }

    public long getBaseDuration() {
        kne kneVar = this.h;
        if (kneVar != null) {
            return Math.max(1L, kneVar.e);
        }
        kne kneVar2 = this.w;
        if (kneVar2 != null) {
            return Math.max(1L, kneVar2.e);
        }
        if (this.I) {
            return Math.max(1L, this.L);
        }
        return Math.max(1L, this.V);
    }

    private float getCollageHeight() {
        ArrayList arrayList = this.s;
        if (arrayList.isEmpty()) {
            return 0.0f;
        }
        float f = 0.0f;
        for (int i = 0; i < arrayList.size(); i++) {
            if (f > 0.0f) {
                f += nm.M(4.0f);
            }
            f += nm.Y1(((kne) arrayList.get(i)).k.c, nm.M(28.0f), nm.M(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (!this.I) {
            return 0.0f;
        }
        return nm.Y1(this.h0.e(this.K), nm.M(28.0f), nm.M(38.0f));
    }

    private float getVideoHeight() {
        kne kneVar = this.h;
        if (kneVar == null) {
            return 0.0f;
        }
        return nm.Y1(kneVar.k.c, nm.M(28.0f), nm.M(38.0f));
    }

    public final void b(float r25, float r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qne.b(float, float, boolean):void");
    }

    public final void c() {
        long k;
        float max;
        kne kneVar;
        kne kneVar2;
        float f;
        float max2;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (this.s1) {
            float f2 = 1.0f / (1000.0f / nm.r);
            float f3 = this.t1;
            long M = (nm.M(32.0f) / this.G1) * ((float) min) * f2 * f3;
            if (this.b1) {
                this.t1 = (f2 * 0.25f) + f3;
            }
            int i = this.l1;
            int i2 = -1;
            if (i == 4 && (kneVar2 = this.h) != null) {
                float f4 = kneVar2.g;
                long j = this.f;
                long j2 = kneVar2.e;
                float f5 = (float) j2;
                if (f4 < ((float) j) / f5) {
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    if (kneVar2.h > ((float) (j + min)) / f5) {
                        i2 = 1;
                    } else {
                        this.t1 = 1.0f;
                        i2 = 0;
                    }
                }
                long j3 = i2 * M;
                long k2 = Utilities.k(j + j3, j2 - min, 0L);
                this.f = k2;
                this.e += j3;
                kne kneVar3 = this.h;
                float f6 = ((float) (k2 - j)) / ((float) kneVar3.e);
                if (f6 > f) {
                    max2 = Math.min(1.0f - kneVar3.h, f6);
                } else {
                    max2 = Math.max(f - kneVar3.g, f6);
                }
                kne kneVar4 = this.h;
                kneVar4.g = Utilities.i(kneVar4.g + max2, 1.0f, f);
                kne kneVar5 = this.h;
                kneVar5.h = Utilities.i(kneVar5.h + max2, 1.0f, f);
                jne jneVar = this.a;
                if (jneVar != null) {
                    jneVar.z(false, this.h.g);
                    this.a.f0(this.h.h);
                }
                invalidate();
                return;
            } else if (i == 8) {
                float f7 = this.W;
                long j4 = this.U;
                long j5 = -j4;
                long j6 = this.V;
                float f8 = (float) j6;
                if (f7 >= ((float) (j5 + 100)) / f8) {
                    if (this.a0 >= ((float) ((j5 + min) - 100)) / f8) {
                        i2 = 1;
                    } else {
                        this.t1 = 1.0f;
                        i2 = 0;
                    }
                }
                if (i2 != 0) {
                    if (this.T && (kneVar = this.h) != null) {
                        float f9 = kneVar.h;
                        float f10 = (float) kneVar.e;
                        k = Utilities.k(j4 - (i2 * M), (f9 * f10) - (f7 * f8), (kneVar.g * f10) - (this.a0 * f8));
                        this.U = k;
                    } else if (this.K && this.I) {
                        float f11 = this.O;
                        float f12 = (float) this.L;
                        k = Utilities.k(j4 - (i2 * M), (f11 * f12) - (f7 * f8), (this.N * f12) - (this.a0 * f8));
                        this.U = k;
                    } else {
                        k = Utilities.k(j4 - (i2 * M), 0L, -(j6 - Math.min(getBaseDuration(), getMaxScrollDuration())));
                        this.U = k;
                    }
                    float f13 = ((float) (-(k - j4))) / ((float) this.V);
                    if (f13 > 0.0f) {
                        max = Math.min(1.0f - this.a0, f13);
                    } else {
                        max = Math.max(0.0f - this.W, f13);
                    }
                    if (this.h == null) {
                        float f14 = (float) this.V;
                        this.e = Utilities.i((max * f14) + ((float) this.e), f14, 0.0f);
                    }
                    this.W = Utilities.i(this.W + max, 1.0f, 0.0f);
                    this.a0 = Utilities.i(this.a0 + max, 1.0f, 0.0f);
                    jne jneVar2 = this.a;
                    if (jneVar2 != null) {
                        jneVar2.c0(this.W);
                        this.a.Z(this.a0);
                        this.a.r(this.e, false);
                    }
                    invalidate();
                    return;
                }
                this.t1 = 1.0f;
                return;
            } else {
                this.t1 = 1.0f;
                return;
            }
        }
        this.t1 = 1.0f;
    }

    @Override
    public final void computeScroll() {
        h3a h3aVar = this.a1;
        if (h3aVar.b()) {
            int i = h3aVar.j;
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            if (this.w1) {
                this.f = Math.max(0.0f, (((i - this.K1) - this.J1) / this.G1) * ((float) min));
            } else if (!this.T) {
                h3aVar.a();
                return;
            } else {
                int i2 = this.K1;
                int i3 = this.J1;
                float f = this.G1;
                float f2 = (float) min;
                n(((((i - i2) - i3) / f) * f2) - ((((this.E1 - i2) - i3) / f) * f2));
            }
            invalidate();
            this.E1 = i;
        } else if (this.x1) {
            this.x1 = false;
            jne jneVar = this.a;
            if (jneVar != null) {
                jneVar.H(false);
            }
        }
    }

    public final int d(android.view.MotionEvent r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qne.d(android.view.MotionEvent, boolean):int");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qne.dispatchDraw(android.graphics.Canvas):void");
    }

    public final void e(float f, float f2, float f3, long j, Canvas canvas) {
        long j2;
        float f4;
        if (this.b1) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = (float) Utilities.k(j, getBaseDuration(), 0L);
        kne kneVar = this.w;
        if (kneVar != null) {
            f4 = (kneVar.g * ((float) kneVar.e)) + ((float) kneVar.f);
        } else {
            if (this.h == null) {
                j2 = this.U;
            } else {
                j2 = 0;
            }
            f4 = (float) j2;
        }
        float f5 = ((k + f4) - ((float) this.f)) / ((float) min);
        float f6 = this.G1;
        fne fneVar = this.z1;
        float g = mq1.g(fneVar.f, fneVar.c.c, fneVar.a() * f5, f6, this.K1 + this.J1);
        float f7 = (1.0f - f3) * (((f2 - f) / 2.0f) / 2.0f);
        float f8 = f + f7;
        float f9 = f2 - f7;
        Paint paint = this.G0;
        paint.setAlpha((int) (38.0f * f3));
        Paint paint2 = this.H0;
        paint2.setAlpha((int) (f3 * 255.0f));
        RectF rectF = nm.P;
        rectF.set(g - nm.O(1.5f), f8, nm.O(1.5f) + g, f9);
        rectF.inset(-nm.O(0.66f), -nm.O(0.66f));
        canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint);
        rectF.set(g - nm.O(1.5f), f8, nm.O(1.5f) + g, f9);
        canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint2);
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
        RectF rectF = nm.P;
        float f10 = 10.0f;
        rectF.set(f3 - nm.M(10.0f), f, nm.M(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.H1, this.I1, 255, 31);
        int i = (int) (255.0f * f5);
        Paint paint3 = this.D0;
        paint3.setAlpha(i);
        canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint3);
        if (this.b1) {
            f6 = 2.5f;
        } else {
            f6 = 10.0f;
        }
        rectF.inset(nm.M(f6), nm.M(2.0f));
        boolean z = this.b1;
        Paint paint4 = this.E0;
        if (z) {
            canvas.drawRoundRect(rectF, nm.M(3.0f), nm.M(3.0f), paint4);
        } else {
            canvas.drawRect(rectF, paint4);
        }
        float M = nm.M(2.0f);
        float M2 = nm.M(10.0f);
        Paint paint5 = this.F0;
        if (paint != null) {
            paint2 = paint;
        } else {
            paint2 = paint5;
        }
        paint5.setAlpha(255);
        paint2.setAlpha(i);
        if (this.b1) {
            f7 = 2.0f;
        } else {
            f7 = 10.0f;
        }
        float y = rh4.y(nm.M(f7), M, 2.0f, f3);
        float f11 = f + f2;
        float f12 = (f11 - M2) / 2.0f;
        if (this.b1) {
            f8 = 2.0f;
        } else {
            f8 = 10.0f;
        }
        float f13 = (f11 + M2) / 2.0f;
        rectF.set(y, f12, du2.B(nm.M(f8), M, 2.0f, f3), f13);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), paint2);
            if (paint != null && !this.b1) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), paint5);
            }
        }
        if (this.b1) {
            f9 = 2.5f;
        } else {
            f9 = 10.0f;
        }
        float x = mq1.x(nm.M(f9), M, 2.0f, f4);
        if (this.b1) {
            f10 = 2.5f;
        }
        rectF.set(x, f12, rh4.x(nm.M(f10), M, 2.0f, f4), f13);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), paint2);
            if (paint != null) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), paint5);
            }
        }
        canvas.restore();
    }

    public final void g(Canvas canvas, one oneVar, int i, int i2, float f, int i3, float f2, Paint paint) {
        ene eneVar;
        int i4;
        ene eneVar2;
        float f3;
        float f4;
        float f5;
        boolean z;
        float f6;
        int i5;
        float d;
        float f7;
        Bitmap bitmap;
        one oneVar2 = oneVar;
        int i6 = oneVar2.f;
        if (i6 != 0) {
            float a = this.z1.a();
            float f8 = i6;
            float f9 = f8 * a;
            int min = Math.min(oneVar2.d.size(), i2);
            if (a > 1.0f) {
                if (oneVar2.k == null && !oneVar2.l && oneVar2.i != null && oneVar2.f > 0 && oneVar2.b > 0) {
                    oneVar2.k = new ene(oneVar2.q, oneVar2.i, 0L, oneVar2.f, oneVar2.g, oneVar2.h);
                }
                eneVar = oneVar2.k;
            } else {
                eneVar = null;
            }
            int i7 = (int) this.z1.e;
            if (eneVar != null) {
                long j = oneVar2.j;
                if (j == -1) {
                    j = 0;
                }
                float f10 = ((float) oneVar2.b) / i7;
                i4 = i7;
                if (eneVar.l != j || eneVar.m != f10) {
                    eneVar.a();
                    eneVar.l = j;
                    eneVar.m = f10;
                }
            } else {
                i4 = i7;
                if (a <= 1.0f && (eneVar2 = oneVar2.k) != null) {
                    eneVar2.g();
                    oneVar2.k = null;
                }
            }
            int i8 = -1;
            float f11 = Float.MAX_VALUE;
            int i9 = 0;
            int i10 = i;
            float f12 = f;
            while (i10 < min) {
                nne nneVar = (nne) oneVar2.d.get(i10);
                if (nneVar.a != null && f12 < this.H1) {
                    float f13 = f12 + f9;
                    if (f13 > 0.0f) {
                        f3 = f8;
                        paint.setAlpha((int) (nneVar.b.f(false, 1.0f) * 255.0f));
                        float height = i3 - ((int) ((nneVar.a.getHeight() - f2) / 2.0f));
                        if (a <= 1.0f) {
                            canvas.drawBitmap(nneVar.a, f12, height, paint);
                            f5 = a;
                            f4 = f9;
                            i10++;
                            f12 += f4;
                            oneVar2 = oneVar;
                            f8 = f3;
                            a = f5;
                            f9 = f4;
                            min = min;
                        } else {
                            int alpha = paint.getAlpha();
                            float min2 = Math.min(f13, this.H1);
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
                                    canvas.clipRect(max, 0.0f, f13, this.I1);
                                } else {
                                    f6 = f14;
                                    i5 = min;
                                }
                                int min3 = Math.min(i4 - 1, (int) ((Math.round((max - f12) / f3) * i4) / f5)) + (i10 * i4);
                                i9++;
                                if (eneVar == null) {
                                    d = 0.0f;
                                } else {
                                    d = eneVar.d(min3);
                                }
                                if (d < 1.0f) {
                                    paint.setAlpha(alpha);
                                    f7 = d;
                                    canvas.drawBitmap(nneVar.a, max, height, paint);
                                } else {
                                    f7 = d;
                                }
                                if (f7 > 0.0f) {
                                    paint.setAlpha((int) (alpha * f7));
                                    dne dneVar = (dne) eneVar.g.get(min3);
                                    if (dneVar == null) {
                                        bitmap = null;
                                    } else {
                                        bitmap = dneVar.a;
                                    }
                                    canvas.drawBitmap(bitmap, max, height, paint);
                                } else if (eneVar != null && this.z1.d && eneVar.h(min3)) {
                                    float abs = Math.abs(((f3 / 2.0f) + max) - this.k1);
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
                            oneVar2 = oneVar;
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
                oneVar2 = oneVar;
                f8 = f3;
                a = f5;
                f9 = f4;
                min = min;
            }
            if (eneVar != null) {
                eneVar.i = Math.max(eneVar.i, (i9 / 2) + i9);
                if (i8 >= 0) {
                    eneVar.f(i8);
                }
            }
        }
    }

    public int getContentHeight() {
        float f;
        float collageHeight;
        float f2;
        float f3 = this.L1;
        float f4 = 0.0f;
        if (this.h != null) {
            f = getVideoHeight() + nm.M(4.0f);
        } else {
            f = 0.0f;
        }
        float f5 = f3 + f;
        if (this.s.isEmpty()) {
            collageHeight = 0.0f;
        } else {
            collageHeight = getCollageHeight() + nm.M(4.0f);
        }
        float f6 = f5 + collageHeight;
        if (this.I) {
            f2 = getRoundHeight() + nm.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        float f7 = f6 + f2;
        if (this.R) {
            f4 = nm.M(4.0f) + getAudioHeight();
        }
        return (int) (f7 + f4 + this.L1);
    }

    public int getMaxCount() {
        return this.f0;
    }

    public long getMaxScrollDuration() {
        if (this.s.isEmpty()) {
            return Math.max(120000L, ((float) l()) * 1.5f);
        }
        return 70000L;
    }

    public int getTimelineHeight() {
        return nm.Y1(this.m0.c, nm.M(28.0f) + this.L1 + this.L1, getContentHeight());
    }

    public final float h(int i) {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float f = this.G1;
        float f2 = (this.C1 - ((float) this.f)) / ((float) min);
        fne fneVar = this.z1;
        float g = mq1.g(fneVar.f, fneVar.c.c, fneVar.a() * f2, f, this.K1 + this.J1);
        if (i != 2) {
            if (i != 3) {
                if (i != 6) {
                    if (i != 7) {
                        if (i != 10) {
                            if (i != 11) {
                                if (i != 13) {
                                    if (i != 14) {
                                        return g;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return nm.O(5.0f) + g;
        }
        return g - nm.O(5.0f);
    }

    public final boolean i(int i) {
        if (!this.b1 && this.n0) {
            if (i == 2 || i == 3 || i == 6 || i == 7 || i == 10 || i == 11 || i == 13 || i == 14) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j() {
        int i;
        fne fneVar = this.z1;
        if (fneVar.d) {
            if (this.r1) {
                i = 0;
            } else {
                i = this.l1;
            }
            if (q(i)) {
                fneVar.b((this.C1 - ((float) this.f)) / ((float) Math.min(getBaseDuration(), getMaxScrollDuration())));
            }
        }
    }

    public final void k(ViewGroup viewGroup, wie wieVar, tn0 tn0Var, kjb kjbVar) {
        int i;
        int i2 = this.p1;
        try {
            if (i2 == 2 && this.R) {
                hva hvaVar = new hva(getContext(), 0);
                hvaVar.b = 0.0f;
                hvaVar.c = 1.5f;
                hvaVar.c(this.c0);
                hvaVar.h = new d8f(this) {
                    public final qne b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        qne qneVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                qneVar.h.i = f.floatValue();
                                jne jneVar = qneVar.a;
                                if (jneVar != null) {
                                    jneVar.O(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                qneVar.getClass();
                                qneVar.c0 = f.floatValue();
                                jne jneVar2 = qneVar.a;
                                if (jneVar2 != null) {
                                    jneVar2.n(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                qneVar.getClass();
                                qneVar.P = f.floatValue();
                                jne jneVar3 = qneVar.a;
                                if (jneVar3 != null) {
                                    jneVar3.g(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                long min = Math.min(getBaseDuration(), getMaxScrollDuration());
                int i3 = this.H1;
                int i4 = this.K1;
                int i5 = this.J1;
                float min2 = Math.min((i3 - i4) - i5, ((((nm.V1(this.a0, 1.0f, this.j0.c) * ((float) this.V)) + ((float) (this.U - this.f))) / ((float) min)) * this.G1) + i4 + i5);
                g16 I = g16.I(viewGroup, wieVar, this);
                I.q(hvaVar);
                I.o(true);
                I.b(2131232123, ki6.M0(2131744173, null), new hne(this, (byte) 2), false);
                I.Y(5);
                I.l0 = true;
                I.d0((-(this.H1 - min2)) + nm.M(18.0f), this.J0.top);
                I.c0();
                I.U(tn0Var, -kjbVar.getX(), -kjbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 1 && this.I) {
                hva hvaVar2 = new hva(getContext(), 0);
                hvaVar2.b = 0.0f;
                hvaVar2.c = 1.5f;
                hvaVar2.c(this.P);
                hvaVar2.h = new d8f(this) {
                    public final qne b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        qne qneVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                qneVar.h.i = f.floatValue();
                                jne jneVar = qneVar.a;
                                if (jneVar != null) {
                                    jneVar.O(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                qneVar.getClass();
                                qneVar.c0 = f.floatValue();
                                jne jneVar2 = qneVar.a;
                                if (jneVar2 != null) {
                                    jneVar2.n(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                qneVar.getClass();
                                qneVar.P = f.floatValue();
                                jne jneVar3 = qneVar.a;
                                if (jneVar3 != null) {
                                    jneVar3.g(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                long min3 = Math.min(getBaseDuration(), getMaxScrollDuration());
                int i6 = this.H1;
                int i7 = this.K1;
                int i8 = this.J1;
                float min4 = Math.min((i6 - i7) - i8, ((((nm.V1(this.O, 1.0f, this.h0.c) * ((float) this.L)) + ((float) (this.M - this.f))) / ((float) min3)) * this.G1) + i7 + i8);
                g16 I2 = g16.I(viewGroup, wieVar, this);
                I2.q(hvaVar2);
                I2.o(true);
                I2.b(2131232123, ki6.M0(2131743937, null), new hne(this, (byte) 3), false);
                I2.Y(5);
                I2.l0 = true;
                I2.d0((-(this.H1 - min4)) + nm.M(18.0f), this.B0.top);
                I2.c0();
                I2.U(tn0Var, -kjbVar.getX(), -kjbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 0 && this.h != null) {
                hva hvaVar3 = new hva(getContext(), 0);
                hvaVar3.b = 0.0f;
                hvaVar3.c = 1.5f;
                hvaVar3.c(this.h.i);
                hvaVar3.h = new d8f(this) {
                    public final qne b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        qne qneVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                qneVar.h.i = f.floatValue();
                                jne jneVar = qneVar.a;
                                if (jneVar != null) {
                                    jneVar.O(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                qneVar.getClass();
                                qneVar.c0 = f.floatValue();
                                jne jneVar2 = qneVar.a;
                                if (jneVar2 != null) {
                                    jneVar2.n(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                qneVar.getClass();
                                qneVar.P = f.floatValue();
                                jne jneVar3 = qneVar.a;
                                if (jneVar3 != null) {
                                    jneVar3.g(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                g16 I3 = g16.I(viewGroup, wieVar, this);
                I3.q(hvaVar3);
                I3.Y(5);
                I3.l0 = true;
                I3.d0(nm.M(18.0f), this.x0.top);
                I3.c0();
                I3.U(tn0Var, -kjbVar.getX(), -kjbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 3 && (i = this.q1) >= 0) {
                ArrayList arrayList = this.s;
                if (i < arrayList.size()) {
                    kne kneVar = (kne) arrayList.get(this.q1);
                    hva hvaVar4 = new hva(getContext(), 0);
                    hvaVar4.b = 0.0f;
                    hvaVar4.c = 1.5f;
                    hvaVar4.c(kneVar.i);
                    hvaVar4.h = new jl9(this, kneVar, (byte) 27);
                    g16 I4 = g16.I(viewGroup, wieVar, this);
                    I4.q(hvaVar4);
                    I4.Y(5);
                    I4.l0 = true;
                    I4.d0(nm.M(18.0f), kneVar.j.top);
                    I4.c0();
                    I4.U(tn0Var, -kjbVar.getX(), -kjbVar.getY());
                    performHapticFeedback(0, 1);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final long l() {
        return this.f0 * 59000;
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
        kne kneVar = this.h;
        if (kneVar == null && !this.I) {
            long j7 = this.U;
            long k3 = Utilities.k(j7 + f, 0L, -(this.V - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.U = k3;
            float f5 = (float) (k3 - j7);
            this.W = Utilities.i(this.W - (f5 / ((float) this.V)), 1.0f, 0.0f);
            this.a0 = Utilities.i(this.a0 - (f5 / ((float) this.V)), 1.0f, 0.0f);
            jne jneVar = this.a;
            if (jneVar != null) {
                jneVar.c0(this.W);
                this.a.Z(this.a0);
            }
        } else if (this.T) {
            if (kneVar != null) {
                float f6 = kneVar.g;
                long j8 = kneVar.e;
                f2 = ((float) j8) * f6;
                float f7 = kneVar.h;
                f3 = ((float) j8) * f7;
                f4 = (f7 - f6) * ((float) j8);
            } else {
                float f8 = this.N;
                long j9 = this.L;
                f2 = f8 * ((float) j9);
                float f9 = this.O;
                f3 = ((float) j9) * f9;
                f4 = ((float) j9) * (f9 - f8);
            }
            float f10 = this.a0;
            float f11 = (float) this.V;
            long j10 = f3 - (f10 * f11);
            float f12 = this.W;
            long j11 = f2 - (f12 * f11);
            float min = Math.min(f10 - f12, f4 / f11);
            long j12 = this.U;
            long j13 = f;
            long j14 = j12 + j13;
            if (j14 > j10) {
                float i = Utilities.i(((f3 - ((float) j12)) - ((float) j13)) / ((float) this.V), 1.0f, min);
                this.a0 = i;
                float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                this.W = i2;
                float f13 = this.a0;
                float f14 = (float) this.V;
                long j15 = f3 - (f13 * f14);
                long j16 = f2 - (i2 * f14);
                if (j15 < j16) {
                    j4 = j16;
                    j3 = j15;
                } else {
                    j3 = j16;
                    j4 = j15;
                }
                this.U = Utilities.k(this.U + j13, j4, j3);
                jne jneVar2 = this.a;
                if (jneVar2 != null) {
                    jneVar2.c0(this.W);
                    this.a.Z(this.a0);
                }
            } else if (j14 < j11) {
                float i3 = Utilities.i(((f2 - ((float) j12)) - ((float) j13)) / ((float) this.V), 1.0f - min, 0.0f);
                this.W = i3;
                float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                this.a0 = i4;
                float f15 = (float) this.V;
                long j17 = f3 - (i4 * f15);
                long j18 = f2 - (this.W * f15);
                if (j17 < j18) {
                    j2 = j18;
                    j = j17;
                } else {
                    j = j18;
                    j2 = j17;
                }
                this.U = Utilities.k(this.U + j13, j2, j);
                jne jneVar3 = this.a;
                if (jneVar3 != null) {
                    jneVar3.c0(this.W);
                    this.a.Z(this.a0);
                }
            } else {
                this.U = j14;
            }
        } else {
            long j19 = this.U + f;
            float f16 = (float) this.V;
            this.U = Utilities.k(j19, ((float) getBaseDuration()) - (this.a0 * f16), (-this.W) * f16);
        }
        invalidate();
        jne jneVar4 = this.a;
        if (jneVar4 != null) {
            jneVar4.s0(this.U + (this.W * ((float) this.V)));
        }
        if (!this.s1) {
            jne jneVar5 = this.a;
            if (jneVar5 != null) {
                jneVar5.H(true);
                kne kneVar2 = this.h;
                if (kneVar2 != null) {
                    long j20 = this.U + (this.W * ((float) this.V));
                    float f17 = kneVar2.h;
                    float f18 = (float) kneVar2.e;
                    k2 = Utilities.k(j20, f17 * f18, kneVar2.g * f18);
                } else if (this.I) {
                    long j21 = this.U + (this.W * ((float) this.V));
                    float f19 = this.O;
                    float f20 = (float) this.L;
                    k2 = Utilities.k(j21, f19 * f20, this.N * f20);
                } else {
                    float f21 = this.W;
                    k2 = Utilities.k(f21 * ((float) j6), this.V, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.g1 = this.e;
                    this.f1.f(true, 1.0f);
                }
                jne jneVar6 = this.a;
                this.e = k2;
                jneVar6.r(k2, false);
                return;
            } else if (!this.x1) {
                return;
            }
        }
        kne kneVar3 = this.h;
        if (kneVar3 != null) {
            long j22 = this.U + (this.W * ((float) this.V));
            float f22 = kneVar3.h;
            float f23 = (float) kneVar3.e;
            k = Utilities.k(j22, f22 * f23, kneVar3.g * f23);
            this.e = k;
        } else if (this.I && kneVar3 != null) {
            long j23 = this.U + (this.W * ((float) this.V));
            float f24 = this.O;
            float f25 = (float) kneVar3.e;
            k = Utilities.k(j23, f24 * f25, this.N * f25);
            this.e = k;
        } else {
            float f26 = this.W;
            k = Utilities.k(f26 * ((float) j5), this.V, 0L);
            this.e = k;
        }
        jne jneVar7 = this.a;
        if (jneVar7 != null) {
            jneVar7.r(k, false);
        }
    }

    public final void o(kne kneVar, float f) {
        long j;
        long k;
        long j2;
        long k2;
        long j3;
        long j4;
        long j5;
        long j6;
        if (kneVar != null) {
            kne kneVar2 = this.w;
            if (kneVar2 != kneVar && kneVar2 != null) {
                if (this.n == this.s.indexOf(kneVar)) {
                    kne kneVar3 = this.w;
                    float f2 = (float) kneVar3.e;
                    float f3 = kneVar.h;
                    float f4 = (float) kneVar.e;
                    float f5 = kneVar.g;
                    long j7 = (f2 * 0.0f) - (f5 * f4);
                    float min = Math.min(f3 - f5, ((kneVar3.h - kneVar3.g) * f2) / f4);
                    long j8 = kneVar.f;
                    long j9 = f;
                    long j10 = j8 + j9;
                    if (j10 > (f2 * 1.0f) - (f3 * f4)) {
                        kne kneVar4 = this.w;
                        float i = Utilities.i((((kneVar4.h * ((float) kneVar4.e)) - ((float) j8)) - ((float) j9)) / ((float) kneVar.e), 1.0f, min);
                        kneVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        kneVar.g = i2;
                        kne kneVar5 = this.w;
                        float f6 = kneVar5.h;
                        float f7 = (float) kneVar5.e;
                        float f8 = kneVar.h;
                        float f9 = (float) kneVar.e;
                        long j11 = (f6 * f7) - (f8 * f9);
                        long j12 = (kneVar5.g * f7) - (i2 * f9);
                        if (j11 < j12) {
                            j6 = j12;
                            j5 = j11;
                        } else {
                            j5 = j12;
                            j6 = j11;
                        }
                        kneVar.f = Utilities.k(kneVar.f + j9, j6, j5);
                        jne jneVar = this.a;
                        if (jneVar != null) {
                            jneVar.Y(kneVar.g, kneVar.a);
                            this.a.d0(kneVar.h, kneVar.a);
                        }
                    } else if (j10 < j7) {
                        kne kneVar6 = this.w;
                        float i3 = Utilities.i((((kneVar6.g * ((float) kneVar6.e)) - ((float) j8)) - ((float) j9)) / ((float) kneVar.e), 1.0f - min, 0.0f);
                        kneVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        kneVar.h = i4;
                        kne kneVar7 = this.w;
                        float f10 = kneVar7.h;
                        float f11 = (float) kneVar7.e;
                        float f12 = (float) kneVar.e;
                        long j13 = (f10 * f11) - (i4 * f12);
                        long j14 = (kneVar7.g * f11) - (kneVar.g * f12);
                        if (j13 < j14) {
                            j4 = j14;
                            j3 = j13;
                        } else {
                            j3 = j14;
                            j4 = j13;
                        }
                        kneVar.f = Utilities.k(kneVar.f + j9, j4, j3);
                        jne jneVar2 = this.a;
                        if (jneVar2 != null) {
                            jneVar2.Y(kneVar.g, kneVar.a);
                            this.a.d0(kneVar.h, kneVar.a);
                        }
                    } else {
                        kneVar.f = j10;
                    }
                } else {
                    long j15 = kneVar.f + f;
                    float f13 = (float) kneVar.e;
                    kneVar.f = Utilities.k(j15, ((float) getBaseDuration()) - (kneVar.h * f13), (-kneVar.g) * f13);
                }
            }
            invalidate();
            jne jneVar3 = this.a;
            if (jneVar3 != null) {
                jneVar3.m0(kneVar.a, kneVar.f);
            }
            if (!this.s1) {
                jne jneVar4 = this.a;
                if (jneVar4 != null) {
                    jneVar4.H(true);
                    kne kneVar8 = this.w;
                    if (kneVar8 != kneVar && kneVar8 != null) {
                        long j16 = kneVar.f + (kneVar.g * ((float) kneVar.e));
                        float f14 = kneVar8.h;
                        float f15 = (float) kneVar8.e;
                        k2 = Utilities.k(j16, f14 * f15, kneVar8.g * f15);
                    } else {
                        float f16 = kneVar.g;
                        k2 = Utilities.k(f16 * ((float) j2), kneVar.e, 0L);
                    }
                    kne kneVar9 = this.w;
                    if (kneVar9 != kneVar && kneVar9 != null && Math.abs(this.e - k2) > 400) {
                        this.g1 = this.e;
                        this.f1.f(true, 1.0f);
                    }
                    jne jneVar5 = this.a;
                    this.e = k2;
                    jneVar5.r(k2, false);
                    return;
                } else if (!this.x1) {
                    return;
                }
            }
            kne kneVar10 = this.w;
            if (kneVar10 != kneVar && kneVar10 != null) {
                long j17 = kneVar.f + (kneVar.g * ((float) kneVar.e));
                float f17 = kneVar10.h;
                float f18 = (float) kneVar10.e;
                k = Utilities.k(j17, f17 * f18, kneVar10.g * f18);
                this.e = k;
            } else {
                float f19 = kneVar.g;
                k = Utilities.k(f19 * ((float) j), kneVar.e, 0L);
                this.e = k;
            }
            jne jneVar6 = this.a;
            if (jneVar6 != null) {
                jneVar6.r(k, false);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.P0.setTextSize(nm.M(12.0f));
        this.T0.setTextSize(nm.M(12.0f));
        int M = nm.M(12.0f);
        this.K1 = M;
        int M2 = nm.M(5.0f);
        this.L1 = M2;
        setPadding(M, M2, nm.M(12.0f), nm.M(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.H1 = size;
        int M3 = nm.M(388.0f);
        this.I1 = M3;
        setMeasuredDimension(size, M3);
        int M4 = nm.M(10.0f);
        this.J1 = M4;
        this.G1 = (this.H1 - (M4 << 1)) - (this.K1 << 1);
        kne kneVar = this.h;
        if (kneVar != null && kneVar.d != null && kneVar.c == null) {
            kneVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                kne kneVar2 = (kne) obj;
                if (kneVar2.d != null && kneVar2.c == null) {
                    kneVar2.a(false);
                    kneVar2.b();
                }
            }
        }
        if (this.S != null && this.e0 == null) {
            v();
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qne.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        kne kneVar = this.h;
        long j = kneVar.e;
        this.f = Utilities.k((((kneVar.h + kneVar.g) / 2.0f) * ((float) j)) - (((float) min) / 2.0f), j - min, 0L);
        invalidate();
    }

    public final boolean q(int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qne.q(int):boolean");
    }

    public final void r(boolean z) {
        boolean z2 = true;
        if (z && this.I) {
            this.K = true;
            this.T = false;
        } else {
            this.K = false;
            if (!this.R || this.h != null) {
                z2 = false;
            }
            this.T = z2;
        }
        invalidate();
    }

    public final boolean s(boolean z, float f) {
        long j;
        kne kneVar;
        kne kneVar2 = this.h;
        ArrayList arrayList = this.s;
        if (kneVar2 != null || this.R || !arrayList.isEmpty()) {
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            fne fneVar = this.z1;
            float a = ((((f - this.K1) - this.J1) / this.G1) - (fneVar.f * fneVar.c.c)) / fneVar.a();
            kne kneVar3 = this.w;
            if (kneVar3 != null) {
                j = (kneVar3.g * ((float) kneVar3.e)) + ((float) kneVar3.f);
            } else {
                j = 0;
            }
            float f2 = a * ((float) min);
            if (kneVar3 == null) {
                if (this.h == null) {
                    j = this.U;
                } else {
                    j = 0;
                }
            }
            long i = Utilities.i((f2 - ((float) j)) + ((float) this.f), (float) getBaseDuration(), 0.0f);
            kne kneVar4 = this.h;
            if (kneVar4 != null) {
                float f3 = ((float) i) / ((float) kneVar4.e);
                if (f3 < kneVar4.g || f3 > kneVar4.h) {
                    return false;
                }
            }
            if (this.w == null || (i >= 0 && i < (kneVar.h - kneVar.g) * ((float) kneVar.e))) {
                if (this.R && kneVar4 == null && arrayList.isEmpty()) {
                    float f4 = ((float) i) / ((float) this.V);
                    if (f4 < this.W || f4 > this.a0) {
                        return false;
                    }
                }
                this.e = i;
                invalidate();
                jne jneVar = this.a;
                if (jneVar != null) {
                    jneVar.r(i, z);
                }
                vx9 vx9Var = this.h1;
                if (vx9Var != null) {
                    nm.r(vx9Var);
                    this.h1 = null;
                }
                if (z) {
                    vx9 vx9Var2 = new vx9(this, i, (byte) 10);
                    this.h1 = vx9Var2;
                    nm.i3(vx9Var2, 150L);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public void setCollage(ArrayList<kgb> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        one oneVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            kne kneVar = (kne) arrayList2.get(i);
            if (kneVar != null && (oneVar = kneVar.c) != null) {
                oneVar.a();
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
            ine ineVar = (ine) arrayList3.get(i2);
            if (ineVar != null) {
                ineVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.l0.f(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                kgb kgbVar = arrayList.get(i3);
                if (kgbVar.K) {
                    kne kneVar2 = new kne(this);
                    kneVar2.a = i3;
                    kneVar2.b = false;
                    kneVar2.d = kgbVar.L.getAbsolutePath();
                    kneVar2.e = kgbVar.h0;
                    kneVar2.f = kgbVar.X;
                    kneVar2.i = kgbVar.P;
                    kneVar2.g = kgbVar.V;
                    kneVar2.h = kgbVar.W;
                    kneVar2.a(false);
                    kneVar2.b();
                    arrayList2.add(kneVar2);
                }
            }
        }
        w();
        this.n = 0;
    }

    public void setDelegate(jne jneVar) {
        this.a = jneVar;
    }

    public void setMaxCount(int i) {
        this.f0 = i;
    }

    public void setOnHeightChange(Runnable runnable) {
        this.d = runnable;
    }

    public void setOnTimelineClick(Runnable runnable) {
        this.b = runnable;
    }

    public void setProgress(long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qne.setProgress(long):void");
    }

    public void setRoundNull(boolean z) {
        t(null, 0L, 0L, 0.0f, 0.0f, 0.0f, z);
    }

    public void setTimeHintContainer(ViewGroup viewGroup) {
        this.B1.h(viewGroup);
    }

    public void setVideoLeft(float f) {
        kne kneVar = this.h;
        if (kneVar == null) {
            return;
        }
        kneVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        kne kneVar = this.h;
        if (kneVar == null) {
            return;
        }
        kneVar.h = f;
        invalidate();
    }

    public final void t(String str, long j, long j2, float f, float f2, float f3, boolean z) {
        boolean z2;
        long j3;
        boolean z3;
        boolean z4;
        kne kneVar;
        long maxScrollDuration;
        if (TextUtils.equals(this.J, str)) {
            return;
        }
        one oneVar = this.Q;
        Long l = null;
        if (oneVar != null) {
            oneVar.a();
            this.Q = null;
        }
        long j4 = this.L;
        if (str != null) {
            this.J = str;
            this.L = j;
            this.M = j2 - (((float) j) * f);
            this.N = f;
            this.O = f2;
            this.P = f3;
            if (getMeasuredWidth() > 0 && this.Q == null && ((kneVar = this.h) == null || kneVar.e >= 1)) {
                String str2 = this.J;
                int i = this.H1;
                int i2 = this.K1;
                int i3 = (i - i2) - i2;
                int M = nm.M(38.0f);
                long j5 = this.L;
                if (j5 > 2) {
                    l = Long.valueOf(j5);
                }
                kne kneVar2 = this.h;
                if (kneVar2 != null) {
                    maxScrollDuration = kneVar2.e;
                } else {
                    maxScrollDuration = getMaxScrollDuration();
                }
                j3 = j4;
                z2 = false;
                z3 = true;
                this.Q = new one(this, false, str2, i3, M, l, maxScrollDuration, -1L, -1L, new hne(this, (byte) 1));
            } else {
                z2 = false;
                j3 = j4;
                z3 = true;
            }
            if (this.h == null) {
                this.T = z2;
                this.K = z3;
            }
        } else {
            z2 = false;
            j3 = j4;
            z3 = true;
            this.J = null;
            this.L = 1L;
            this.K = false;
        }
        if (this.J != null) {
            z4 = z3;
        } else {
            z4 = z2;
        }
        this.I = z4;
        if (j3 != j && this.h == null && this.e0 != null) {
            this.d0 = z3;
            v();
        }
        if (this.R && this.I && this.h == null) {
            this.W = 0.0f;
            this.a0 = Utilities.i(((float) j) / ((float) this.V), 1.0f, 0.0f);
        }
        if (!z) {
            this.h0.g(this.K, z3);
            this.j0.g(this.T, z3);
            this.g0.g(this.I, z3);
        }
        invalidate();
    }

    public final void u(boolean z, String str, long j, float f) {
        String str2;
        kne kneVar = this.h;
        if (kneVar == null) {
            str2 = null;
        } else {
            str2 = kneVar.d;
        }
        if (TextUtils.equals(str2, str)) {
            return;
        }
        kne kneVar2 = this.h;
        if (kneVar2 != null) {
            one oneVar = kneVar2.c;
            if (oneVar != null) {
                oneVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            kne kneVar3 = new kne(this);
            this.h = kneVar3;
            kneVar3.b = z;
            kneVar3.d = str;
            kneVar3.e = j;
            kneVar3.i = f;
            kneVar3.a(false);
        } else {
            this.h = null;
            this.f = 0L;
        }
        if (!this.I) {
            this.K = false;
        }
        this.e = 0L;
        invalidate();
    }

    public final void v() {
        if (getMeasuredWidth() > 0) {
            if (this.e0 == null || this.d0) {
                this.e0 = new ine(this, this.S, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.b0 = false;
                this.k0.f(true, 1.0f);
            }
        }
    }

    public final void w() {
        kne kneVar;
        v5a v5aVar = new v5a((byte) 20);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, v5aVar);
        if (arrayList.isEmpty()) {
            kneVar = null;
        } else {
            kneVar = (kne) arrayList.get(0);
        }
        this.w = kneVar;
        if (kneVar != null) {
            long j = kneVar.f;
        }
    }

    public final void x() {
        int i = this.l1;
        if (i == 0) {
            if (i(this.m1)) {
                i = this.m1;
                this.l1 = i;
                this.o1 = this.n1;
                this.r1 = false;
            } else {
                return;
            }
        }
        if (i(i) && q(this.l1)) {
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            this.B1.c();
            float f = (float) min;
            fne fneVar = this.z1;
            fneVar.g((this.C1 - ((float) this.f)) / f, Math.round(Utilities.i(f / 2500.0f, 12.0f, 2.0f)));
            fneVar.f(this.k1, this.K1 + this.J1, this.G1);
            fneVar.d(this.D1, false);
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
        if (this.r1) {
            i = 0;
        } else {
            i = this.l1;
        }
        fne fneVar = this.z1;
        if ((!fneVar.d && !this.s1) || !q(i)) {
            this.B1.b();
            return;
        }
        float h = h(i);
        float contentHeight = ((this.I1 - getContentHeight()) + this.L1) - nm.O(4.0f);
        long j3 = this.D1;
        long j4 = -1;
        if (fneVar.d) {
            if (i != 2 && i != 3) {
                if (i != 6 && i != 7) {
                    if (i != 10 && i != 11) {
                        if ((i == 13 || i == 14) && (i2 = this.o1) >= 0) {
                            ArrayList arrayList = this.s;
                            if (i2 < arrayList.size()) {
                                kne kneVar = (kne) arrayList.get(this.o1);
                                f = kneVar.h - kneVar.g;
                                j = kneVar.e;
                                j4 = f * ((float) j);
                            }
                        }
                    } else {
                        f2 = this.O - this.N;
                        j2 = this.L;
                    }
                } else {
                    f2 = this.a0 - this.W;
                    j2 = this.V;
                }
                j4 = f2 * ((float) j2);
            } else {
                kne kneVar2 = this.h;
                if (kneVar2 != null) {
                    f = kneVar2.h - kneVar2.g;
                    j = kneVar2.e;
                    j4 = f * ((float) j);
                }
            }
        }
        this.B1.i(h, contentHeight, j3, j4);
    }
}
