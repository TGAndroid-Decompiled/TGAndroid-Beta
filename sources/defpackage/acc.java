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
public final class acc extends View {
    private final Path A0;
    public final qbc A1;
    public final RectF B0;
    public final ehc B1;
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
    public final zbc M0;
    public float N;
    public final Paint N0;
    public float O;
    public final Drawable O0;
    public float P;
    public final TextPaint P0;
    public ybc Q;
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
    public sbc a;
    public float a0;
    public final hca a1;
    public Runnable b;
    public boolean b0;
    public boolean b1;
    public int c;
    public float c0;
    public final web c1;
    public Runnable d;
    public boolean d0;
    public long d1;
    public long e;
    public rbc e0;
    public long e1;
    public long f;
    public int f0;
    public final io f1;
    public final io g0;
    public long g1;
    public tbc h;
    public final io h0;
    public t5a h1;
    public final io i0;
    public long i1;
    public final io j0;
    public long j1;
    public final io k0;
    public float k1;
    public final io l0;
    public int l1;
    public final io m0;
    public int m1;
    public int n;
    public boolean n0;
    public int n1;
    public final so0 o0;
    public int o1;
    public final wo0 p0;
    public int p1;
    public final wo0 q0;
    public int q1;
    public final ArrayList r;
    public final wo0 r0;
    public boolean r1;
    public final ArrayList s;
    public final RectF s0;
    public boolean s1;
    private final Path t0;
    public float t1;
    public final t3c u0;
    public boolean u1;
    public final Drawable v0;
    public VelocityTracker v1;
    public tbc w;
    public final zbc w0;
    public boolean w1;
    public final Paint x;
    public final RectF x0;
    public boolean x1;
    private final Path y;
    public final Paint y0;
    public float y1;
    private final Path z0;
    public final obc z1;

    public acc(Context context, ViewGroup viewGroup, hub hubVar, z6c z6cVar, so0 so0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.H = new Path();
        this.f0 = 1;
        k93 k93Var = k93.h;
        this.g0 = new io(this, 0L, 360L, k93Var);
        this.h0 = new io(360L, this, k93Var);
        this.i0 = new io(this, 0L, 360L, k93Var);
        this.j0 = new io(360L, this, k93Var);
        this.k0 = new io(this, 0L, 360L, k93Var);
        this.l0 = new io(this, 0L, 360L, k93Var);
        this.m0 = new io(this, 0L, 320L, k93Var);
        this.n0 = true;
        this.s0 = new RectF();
        this.t0 = new Path();
        this.w0 = new zbc();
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
        this.M0 = new zbc();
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
        this.a1 = new hca(getContext(), null);
        this.d1 = -1L;
        this.e1 = -1L;
        this.f1 = new io(0.0f, this, 0L, 340L, k93Var);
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
        this.z1 = new obc(this, new p0c(this, (byte) 5));
        this.A1 = new qbc(this, (byte) 0);
        this.B1 = new ehc(this);
        this.F1 = new float[8];
        paint7.setColor(Integer.MAX_VALUE);
        textPaint2.setTextSize(cn.M(12.0f));
        textPaint2.setTypeface(cn.o());
        textPaint2.setColor(-1);
        textPaint3.setTextSize(cn.M(12.0f));
        textPaint3.setColor(-1);
        paint6.setColor(1090519039);
        paint8.setShader(linearGradient);
        paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        paint.setShadowLayer(cn.M(1.0f), 0.0f, cn.M(1.0f), 436207616);
        textPaint.setTextSize(cn.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(cn.M(2.0f), 0.0f, cn.M(2.0f), 1073741824);
        textPaint.setTypeface(cn.o());
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-16777216);
        paint5.setColor(-1);
        paint4.setColor(637534208);
        this.u0 = new t3c(uo6.M0(2131743906, null), 12.0f, cn.o());
        Drawable mutate = getContext().getResources().getDrawable(2131232820).mutate();
        this.v0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231197).mutate();
        this.O0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0 = so0Var;
        this.p0 = new wo0(so0Var, this, 0, false);
        this.q0 = new wo0(so0Var, this, 3, false);
        this.r0 = new wo0(so0Var, this, 4, false);
        this.c1 = new web(this, viewGroup, z6cVar, so0Var, hubVar, (byte) 9);
    }

    private float getAudioHeight() {
        return cn.Y1(this.j0.e(this.T), cn.M(28.0f), cn.M(38.0f));
    }

    public long getBaseDuration() {
        tbc tbcVar = this.h;
        if (tbcVar != null) {
            return Math.max(1L, tbcVar.e);
        }
        tbc tbcVar2 = this.w;
        if (tbcVar2 != null) {
            return Math.max(1L, tbcVar2.e);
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
                f += cn.M(4.0f);
            }
            f += cn.Y1(((tbc) arrayList.get(i)).k.c, cn.M(28.0f), cn.M(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (!this.I) {
            return 0.0f;
        }
        return cn.Y1(this.h0.e(this.K), cn.M(28.0f), cn.M(38.0f));
    }

    private float getVideoHeight() {
        tbc tbcVar = this.h;
        if (tbcVar == null) {
            return 0.0f;
        }
        return cn.Y1(tbcVar.k.c, cn.M(28.0f), cn.M(38.0f));
    }

    public final void b(float r25, float r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.acc.b(float, float, boolean):void");
    }

    public final void c() {
        long k;
        float max;
        tbc tbcVar;
        tbc tbcVar2;
        float f;
        float max2;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (this.s1) {
            float f2 = 1.0f / (1000.0f / cn.r);
            float f3 = this.t1;
            long M = (cn.M(32.0f) / this.G1) * ((float) min) * f2 * f3;
            if (this.b1) {
                this.t1 = (f2 * 0.25f) + f3;
            }
            int i = this.l1;
            int i2 = -1;
            if (i == 4 && (tbcVar2 = this.h) != null) {
                float f4 = tbcVar2.g;
                long j = this.f;
                long j2 = tbcVar2.e;
                float f5 = (float) j2;
                if (f4 < ((float) j) / f5) {
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    if (tbcVar2.h > ((float) (j + min)) / f5) {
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
                tbc tbcVar3 = this.h;
                float f6 = ((float) (k2 - j)) / ((float) tbcVar3.e);
                if (f6 > f) {
                    max2 = Math.min(1.0f - tbcVar3.h, f6);
                } else {
                    max2 = Math.max(f - tbcVar3.g, f6);
                }
                tbc tbcVar4 = this.h;
                tbcVar4.g = Utilities.i(tbcVar4.g + max2, 1.0f, f);
                tbc tbcVar5 = this.h;
                tbcVar5.h = Utilities.i(tbcVar5.h + max2, 1.0f, f);
                sbc sbcVar = this.a;
                if (sbcVar != null) {
                    sbcVar.H(false, this.h.g);
                    this.a.q0(this.h.h);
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
                    if (this.T && (tbcVar = this.h) != null) {
                        float f9 = tbcVar.h;
                        float f10 = (float) tbcVar.e;
                        k = Utilities.k(j4 - (i2 * M), (f9 * f10) - (f7 * f8), (tbcVar.g * f10) - (this.a0 * f8));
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
                    sbc sbcVar2 = this.a;
                    if (sbcVar2 != null) {
                        sbcVar2.i0(this.W);
                        this.a.f0(this.a0);
                        this.a.y(this.e, false);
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
        hca hcaVar = this.a1;
        if (hcaVar.b()) {
            int i = hcaVar.j;
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            if (this.w1) {
                this.f = Math.max(0.0f, (((i - this.K1) - this.J1) / this.G1) * ((float) min));
            } else if (!this.T) {
                hcaVar.a();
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
            sbc sbcVar = this.a;
            if (sbcVar != null) {
                sbcVar.O(false);
            }
        }
    }

    public final int d(android.view.MotionEvent r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.acc.d(android.view.MotionEvent, boolean):int");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.acc.dispatchDraw(android.graphics.Canvas):void");
    }

    public final void e(float f, float f2, float f3, long j, Canvas canvas) {
        long j2;
        float f4;
        if (this.b1) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = (float) Utilities.k(j, getBaseDuration(), 0L);
        tbc tbcVar = this.w;
        if (tbcVar != null) {
            f4 = (tbcVar.g * ((float) tbcVar.e)) + ((float) tbcVar.f);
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
        obc obcVar = this.z1;
        float g = bs1.g(obcVar.f, obcVar.c.c, obcVar.a() * f5, f6, this.K1 + this.J1);
        float f7 = (1.0f - f3) * (((f2 - f) / 2.0f) / 2.0f);
        float f8 = f + f7;
        float f9 = f2 - f7;
        Paint paint = this.G0;
        paint.setAlpha((int) (38.0f * f3));
        Paint paint2 = this.H0;
        paint2.setAlpha((int) (f3 * 255.0f));
        RectF rectF = cn.P;
        rectF.set(g - cn.O(1.5f), f8, cn.O(1.5f) + g, f9);
        rectF.inset(-cn.O(0.66f), -cn.O(0.66f));
        canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint);
        rectF.set(g - cn.O(1.5f), f8, cn.O(1.5f) + g, f9);
        canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint2);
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
        RectF rectF = cn.P;
        float f10 = 10.0f;
        rectF.set(f3 - cn.M(10.0f), f, cn.M(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.H1, this.I1, 255, 31);
        int i = (int) (255.0f * f5);
        Paint paint3 = this.D0;
        paint3.setAlpha(i);
        canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint3);
        if (this.b1) {
            f6 = 2.5f;
        } else {
            f6 = 10.0f;
        }
        rectF.inset(cn.M(f6), cn.M(2.0f));
        boolean z = this.b1;
        Paint paint4 = this.E0;
        if (z) {
            canvas.drawRoundRect(rectF, cn.M(3.0f), cn.M(3.0f), paint4);
        } else {
            canvas.drawRect(rectF, paint4);
        }
        float M = cn.M(2.0f);
        float M2 = cn.M(10.0f);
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
        float y = pl4.y(cn.M(f7), M, 2.0f, f3);
        float f11 = f + f2;
        float f12 = (f11 - M2) / 2.0f;
        if (this.b1) {
            f8 = 2.0f;
        } else {
            f8 = 10.0f;
        }
        float f13 = (f11 + M2) / 2.0f;
        rectF.set(y, f12, yw2.B(cn.M(f8), M, 2.0f, f3), f13);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, cn.M(1.0f), cn.M(1.0f), paint2);
            if (paint != null && !this.b1) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, cn.M(1.0f), cn.M(1.0f), paint5);
            }
        }
        if (this.b1) {
            f9 = 2.5f;
        } else {
            f9 = 10.0f;
        }
        float x = bs1.x(cn.M(f9), M, 2.0f, f4);
        if (this.b1) {
            f10 = 2.5f;
        }
        rectF.set(x, f12, pl4.x(cn.M(f10), M, 2.0f, f4), f13);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, cn.M(1.0f), cn.M(1.0f), paint2);
            if (paint != null) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, cn.M(1.0f), cn.M(1.0f), paint5);
            }
        }
        canvas.restore();
    }

    public final void g(Canvas canvas, ybc ybcVar, int i, int i2, float f, int i3, float f2, Paint paint) {
        nbc nbcVar;
        int i4;
        nbc nbcVar2;
        float f3;
        float f4;
        float f5;
        boolean z;
        float f6;
        int i5;
        float d;
        float f7;
        Bitmap bitmap;
        ybc ybcVar2 = ybcVar;
        int i6 = ybcVar2.f;
        if (i6 != 0) {
            float a = this.z1.a();
            float f8 = i6;
            float f9 = f8 * a;
            int min = Math.min(ybcVar2.d.size(), i2);
            if (a > 1.0f) {
                if (ybcVar2.k == null && !ybcVar2.l && ybcVar2.i != null && ybcVar2.f > 0 && ybcVar2.b > 0) {
                    ybcVar2.k = new nbc(ybcVar2.q, ybcVar2.i, 0L, ybcVar2.f, ybcVar2.g, ybcVar2.h);
                }
                nbcVar = ybcVar2.k;
            } else {
                nbcVar = null;
            }
            int i7 = (int) this.z1.e;
            if (nbcVar != null) {
                long j = ybcVar2.j;
                if (j == -1) {
                    j = 0;
                }
                float f10 = ((float) ybcVar2.b) / i7;
                i4 = i7;
                if (nbcVar.l != j || nbcVar.m != f10) {
                    nbcVar.a();
                    nbcVar.l = j;
                    nbcVar.m = f10;
                }
            } else {
                i4 = i7;
                if (a <= 1.0f && (nbcVar2 = ybcVar2.k) != null) {
                    nbcVar2.g();
                    ybcVar2.k = null;
                }
            }
            int i8 = -1;
            float f11 = Float.MAX_VALUE;
            int i9 = 0;
            int i10 = i;
            float f12 = f;
            while (i10 < min) {
                xbc xbcVar = (xbc) ybcVar2.d.get(i10);
                if (xbcVar.a != null && f12 < this.H1) {
                    float f13 = f12 + f9;
                    if (f13 > 0.0f) {
                        f3 = f8;
                        paint.setAlpha((int) (xbcVar.b.f(false, 1.0f) * 255.0f));
                        float height = i3 - ((int) ((xbcVar.a.getHeight() - f2) / 2.0f));
                        if (a <= 1.0f) {
                            canvas.drawBitmap(xbcVar.a, f12, height, paint);
                            f5 = a;
                            f4 = f9;
                            i10++;
                            f12 += f4;
                            ybcVar2 = ybcVar;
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
                                if (nbcVar == null) {
                                    d = 0.0f;
                                } else {
                                    d = nbcVar.d(min3);
                                }
                                if (d < 1.0f) {
                                    paint.setAlpha(alpha);
                                    f7 = d;
                                    canvas.drawBitmap(xbcVar.a, max, height, paint);
                                } else {
                                    f7 = d;
                                }
                                if (f7 > 0.0f) {
                                    paint.setAlpha((int) (alpha * f7));
                                    mbc mbcVar = (mbc) nbcVar.g.get(min3);
                                    if (mbcVar == null) {
                                        bitmap = null;
                                    } else {
                                        bitmap = mbcVar.a;
                                    }
                                    canvas.drawBitmap(bitmap, max, height, paint);
                                } else if (nbcVar != null && this.z1.d && nbcVar.h(min3)) {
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
                            ybcVar2 = ybcVar;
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
                ybcVar2 = ybcVar;
                f8 = f3;
                a = f5;
                f9 = f4;
                min = min;
            }
            if (nbcVar != null) {
                nbcVar.i = Math.max(nbcVar.i, (i9 / 2) + i9);
                if (i8 >= 0) {
                    nbcVar.f(i8);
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
            f = getVideoHeight() + cn.M(4.0f);
        } else {
            f = 0.0f;
        }
        float f5 = f3 + f;
        if (this.s.isEmpty()) {
            collageHeight = 0.0f;
        } else {
            collageHeight = getCollageHeight() + cn.M(4.0f);
        }
        float f6 = f5 + collageHeight;
        if (this.I) {
            f2 = getRoundHeight() + cn.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        float f7 = f6 + f2;
        if (this.R) {
            f4 = cn.M(4.0f) + getAudioHeight();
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
        return cn.Y1(this.m0.c, cn.M(28.0f) + this.L1 + this.L1, getContentHeight());
    }

    public final float h(int i) {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float f = this.G1;
        float f2 = (this.C1 - ((float) this.f)) / ((float) min);
        obc obcVar = this.z1;
        float g = bs1.g(obcVar.f, obcVar.c.c, obcVar.a() * f2, f, this.K1 + this.J1);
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
            return cn.O(5.0f) + g;
        }
        return g - cn.O(5.0f);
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
        obc obcVar = this.z1;
        if (obcVar.d) {
            if (this.r1) {
                i = 0;
            } else {
                i = this.l1;
            }
            if (q(i)) {
                obcVar.b((this.C1 - ((float) this.f)) / ((float) Math.min(getBaseDuration(), getMaxScrollDuration())));
            }
        }
    }

    public final void k(ViewGroup viewGroup, z6c z6cVar, so0 so0Var, hub hubVar) {
        int i;
        int i2 = this.p1;
        try {
            if (i2 == 2 && this.R) {
                r5b r5bVar = new r5b(getContext(), 0);
                r5bVar.b = 0.0f;
                r5bVar.c = 1.5f;
                r5bVar.c(this.c0);
                r5bVar.h = new cxc(this) {
                    public final acc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        acc accVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                accVar.h.i = f.floatValue();
                                sbc sbcVar = accVar.a;
                                if (sbcVar != null) {
                                    sbcVar.S(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                accVar.getClass();
                                accVar.c0 = f.floatValue();
                                sbc sbcVar2 = accVar.a;
                                if (sbcVar2 != null) {
                                    sbcVar2.v(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                accVar.getClass();
                                accVar.P = f.floatValue();
                                sbc sbcVar3 = accVar.a;
                                if (sbcVar3 != null) {
                                    sbcVar3.p(f.floatValue());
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
                float min2 = Math.min((i3 - i4) - i5, ((((cn.V1(this.a0, 1.0f, this.j0.c) * ((float) this.V)) + ((float) (this.U - this.f))) / ((float) min)) * this.G1) + i4 + i5);
                d76 I = d76.I(viewGroup, z6cVar, this);
                I.q(r5bVar);
                I.o(true);
                I.b(2131232123, uo6.M0(2131744173, null), new qbc(this, (byte) 2), false);
                I.Y(5);
                I.l0 = true;
                I.d0((-(this.H1 - min2)) + cn.M(18.0f), this.J0.top);
                I.c0();
                I.U(so0Var, -hubVar.getX(), -hubVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 1 && this.I) {
                r5b r5bVar2 = new r5b(getContext(), 0);
                r5bVar2.b = 0.0f;
                r5bVar2.c = 1.5f;
                r5bVar2.c(this.P);
                r5bVar2.h = new cxc(this) {
                    public final acc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        acc accVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                accVar.h.i = f.floatValue();
                                sbc sbcVar = accVar.a;
                                if (sbcVar != null) {
                                    sbcVar.S(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                accVar.getClass();
                                accVar.c0 = f.floatValue();
                                sbc sbcVar2 = accVar.a;
                                if (sbcVar2 != null) {
                                    sbcVar2.v(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                accVar.getClass();
                                accVar.P = f.floatValue();
                                sbc sbcVar3 = accVar.a;
                                if (sbcVar3 != null) {
                                    sbcVar3.p(f.floatValue());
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
                float min4 = Math.min((i6 - i7) - i8, ((((cn.V1(this.O, 1.0f, this.h0.c) * ((float) this.L)) + ((float) (this.M - this.f))) / ((float) min3)) * this.G1) + i7 + i8);
                d76 I2 = d76.I(viewGroup, z6cVar, this);
                I2.q(r5bVar2);
                I2.o(true);
                I2.b(2131232123, uo6.M0(2131743937, null), new qbc(this, (byte) 3), false);
                I2.Y(5);
                I2.l0 = true;
                I2.d0((-(this.H1 - min4)) + cn.M(18.0f), this.B0.top);
                I2.c0();
                I2.U(so0Var, -hubVar.getX(), -hubVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 0 && this.h != null) {
                r5b r5bVar3 = new r5b(getContext(), 0);
                r5bVar3.b = 0.0f;
                r5bVar3.c = 1.5f;
                r5bVar3.c(this.h.i);
                r5bVar3.h = new cxc(this) {
                    public final acc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        acc accVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                accVar.h.i = f.floatValue();
                                sbc sbcVar = accVar.a;
                                if (sbcVar != null) {
                                    sbcVar.S(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                accVar.getClass();
                                accVar.c0 = f.floatValue();
                                sbc sbcVar2 = accVar.a;
                                if (sbcVar2 != null) {
                                    sbcVar2.v(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                accVar.getClass();
                                accVar.P = f.floatValue();
                                sbc sbcVar3 = accVar.a;
                                if (sbcVar3 != null) {
                                    sbcVar3.p(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                d76 I3 = d76.I(viewGroup, z6cVar, this);
                I3.q(r5bVar3);
                I3.Y(5);
                I3.l0 = true;
                I3.d0(cn.M(18.0f), this.x0.top);
                I3.c0();
                I3.U(so0Var, -hubVar.getX(), -hubVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 3 && (i = this.q1) >= 0) {
                ArrayList arrayList = this.s;
                if (i < arrayList.size()) {
                    tbc tbcVar = (tbc) arrayList.get(this.q1);
                    r5b r5bVar4 = new r5b(getContext(), 0);
                    r5bVar4.b = 0.0f;
                    r5bVar4.c = 1.5f;
                    r5bVar4.c(tbcVar.i);
                    r5bVar4.h = new ut9(this, tbcVar, (byte) 27);
                    d76 I4 = d76.I(viewGroup, z6cVar, this);
                    I4.q(r5bVar4);
                    I4.Y(5);
                    I4.l0 = true;
                    I4.d0(cn.M(18.0f), tbcVar.j.top);
                    I4.c0();
                    I4.U(so0Var, -hubVar.getX(), -hubVar.getY());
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
        tbc tbcVar = this.h;
        if (tbcVar == null && !this.I) {
            long j7 = this.U;
            long k3 = Utilities.k(j7 + f, 0L, -(this.V - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.U = k3;
            float f5 = (float) (k3 - j7);
            this.W = Utilities.i(this.W - (f5 / ((float) this.V)), 1.0f, 0.0f);
            this.a0 = Utilities.i(this.a0 - (f5 / ((float) this.V)), 1.0f, 0.0f);
            sbc sbcVar = this.a;
            if (sbcVar != null) {
                sbcVar.i0(this.W);
                this.a.f0(this.a0);
            }
        } else if (this.T) {
            if (tbcVar != null) {
                float f6 = tbcVar.g;
                long j8 = tbcVar.e;
                f2 = ((float) j8) * f6;
                float f7 = tbcVar.h;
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
                sbc sbcVar2 = this.a;
                if (sbcVar2 != null) {
                    sbcVar2.i0(this.W);
                    this.a.f0(this.a0);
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
                sbc sbcVar3 = this.a;
                if (sbcVar3 != null) {
                    sbcVar3.i0(this.W);
                    this.a.f0(this.a0);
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
        sbc sbcVar4 = this.a;
        if (sbcVar4 != null) {
            sbcVar4.D0(this.U + (this.W * ((float) this.V)));
        }
        if (!this.s1) {
            sbc sbcVar5 = this.a;
            if (sbcVar5 != null) {
                sbcVar5.O(true);
                tbc tbcVar2 = this.h;
                if (tbcVar2 != null) {
                    long j20 = this.U + (this.W * ((float) this.V));
                    float f17 = tbcVar2.h;
                    float f18 = (float) tbcVar2.e;
                    k2 = Utilities.k(j20, f17 * f18, tbcVar2.g * f18);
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
                sbc sbcVar6 = this.a;
                this.e = k2;
                sbcVar6.y(k2, false);
                return;
            } else if (!this.x1) {
                return;
            }
        }
        tbc tbcVar3 = this.h;
        if (tbcVar3 != null) {
            long j22 = this.U + (this.W * ((float) this.V));
            float f22 = tbcVar3.h;
            float f23 = (float) tbcVar3.e;
            k = Utilities.k(j22, f22 * f23, tbcVar3.g * f23);
            this.e = k;
        } else if (this.I && tbcVar3 != null) {
            long j23 = this.U + (this.W * ((float) this.V));
            float f24 = this.O;
            float f25 = (float) tbcVar3.e;
            k = Utilities.k(j23, f24 * f25, this.N * f25);
            this.e = k;
        } else {
            float f26 = this.W;
            k = Utilities.k(f26 * ((float) j5), this.V, 0L);
            this.e = k;
        }
        sbc sbcVar7 = this.a;
        if (sbcVar7 != null) {
            sbcVar7.y(k, false);
        }
    }

    public final void o(tbc tbcVar, float f) {
        long j;
        long k;
        long j2;
        long k2;
        long j3;
        long j4;
        long j5;
        long j6;
        if (tbcVar != null) {
            tbc tbcVar2 = this.w;
            if (tbcVar2 != tbcVar && tbcVar2 != null) {
                if (this.n == this.s.indexOf(tbcVar)) {
                    tbc tbcVar3 = this.w;
                    float f2 = (float) tbcVar3.e;
                    float f3 = tbcVar.h;
                    float f4 = (float) tbcVar.e;
                    float f5 = tbcVar.g;
                    long j7 = (f2 * 0.0f) - (f5 * f4);
                    float min = Math.min(f3 - f5, ((tbcVar3.h - tbcVar3.g) * f2) / f4);
                    long j8 = tbcVar.f;
                    long j9 = f;
                    long j10 = j8 + j9;
                    if (j10 > (f2 * 1.0f) - (f3 * f4)) {
                        tbc tbcVar4 = this.w;
                        float i = Utilities.i((((tbcVar4.h * ((float) tbcVar4.e)) - ((float) j8)) - ((float) j9)) / ((float) tbcVar.e), 1.0f, min);
                        tbcVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        tbcVar.g = i2;
                        tbc tbcVar5 = this.w;
                        float f6 = tbcVar5.h;
                        float f7 = (float) tbcVar5.e;
                        float f8 = tbcVar.h;
                        float f9 = (float) tbcVar.e;
                        long j11 = (f6 * f7) - (f8 * f9);
                        long j12 = (tbcVar5.g * f7) - (i2 * f9);
                        if (j11 < j12) {
                            j6 = j12;
                            j5 = j11;
                        } else {
                            j5 = j12;
                            j6 = j11;
                        }
                        tbcVar.f = Utilities.k(tbcVar.f + j9, j6, j5);
                        sbc sbcVar = this.a;
                        if (sbcVar != null) {
                            sbcVar.c0(tbcVar.g, tbcVar.a);
                            this.a.p0(tbcVar.h, tbcVar.a);
                        }
                    } else if (j10 < j7) {
                        tbc tbcVar6 = this.w;
                        float i3 = Utilities.i((((tbcVar6.g * ((float) tbcVar6.e)) - ((float) j8)) - ((float) j9)) / ((float) tbcVar.e), 1.0f - min, 0.0f);
                        tbcVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        tbcVar.h = i4;
                        tbc tbcVar7 = this.w;
                        float f10 = tbcVar7.h;
                        float f11 = (float) tbcVar7.e;
                        float f12 = (float) tbcVar.e;
                        long j13 = (f10 * f11) - (i4 * f12);
                        long j14 = (tbcVar7.g * f11) - (tbcVar.g * f12);
                        if (j13 < j14) {
                            j4 = j14;
                            j3 = j13;
                        } else {
                            j3 = j14;
                            j4 = j13;
                        }
                        tbcVar.f = Utilities.k(tbcVar.f + j9, j4, j3);
                        sbc sbcVar2 = this.a;
                        if (sbcVar2 != null) {
                            sbcVar2.c0(tbcVar.g, tbcVar.a);
                            this.a.p0(tbcVar.h, tbcVar.a);
                        }
                    } else {
                        tbcVar.f = j10;
                    }
                } else {
                    long j15 = tbcVar.f + f;
                    float f13 = (float) tbcVar.e;
                    tbcVar.f = Utilities.k(j15, ((float) getBaseDuration()) - (tbcVar.h * f13), (-tbcVar.g) * f13);
                }
            }
            invalidate();
            sbc sbcVar3 = this.a;
            if (sbcVar3 != null) {
                sbcVar3.z0(tbcVar.a, tbcVar.f);
            }
            if (!this.s1) {
                sbc sbcVar4 = this.a;
                if (sbcVar4 != null) {
                    sbcVar4.O(true);
                    tbc tbcVar8 = this.w;
                    if (tbcVar8 != tbcVar && tbcVar8 != null) {
                        long j16 = tbcVar.f + (tbcVar.g * ((float) tbcVar.e));
                        float f14 = tbcVar8.h;
                        float f15 = (float) tbcVar8.e;
                        k2 = Utilities.k(j16, f14 * f15, tbcVar8.g * f15);
                    } else {
                        float f16 = tbcVar.g;
                        k2 = Utilities.k(f16 * ((float) j2), tbcVar.e, 0L);
                    }
                    tbc tbcVar9 = this.w;
                    if (tbcVar9 != tbcVar && tbcVar9 != null && Math.abs(this.e - k2) > 400) {
                        this.g1 = this.e;
                        this.f1.f(true, 1.0f);
                    }
                    sbc sbcVar5 = this.a;
                    this.e = k2;
                    sbcVar5.y(k2, false);
                    return;
                } else if (!this.x1) {
                    return;
                }
            }
            tbc tbcVar10 = this.w;
            if (tbcVar10 != tbcVar && tbcVar10 != null) {
                long j17 = tbcVar.f + (tbcVar.g * ((float) tbcVar.e));
                float f17 = tbcVar10.h;
                float f18 = (float) tbcVar10.e;
                k = Utilities.k(j17, f17 * f18, tbcVar10.g * f18);
                this.e = k;
            } else {
                float f19 = tbcVar.g;
                k = Utilities.k(f19 * ((float) j), tbcVar.e, 0L);
                this.e = k;
            }
            sbc sbcVar6 = this.a;
            if (sbcVar6 != null) {
                sbcVar6.y(k, false);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.P0.setTextSize(cn.M(12.0f));
        this.T0.setTextSize(cn.M(12.0f));
        int M = cn.M(12.0f);
        this.K1 = M;
        int M2 = cn.M(5.0f);
        this.L1 = M2;
        setPadding(M, M2, cn.M(12.0f), cn.M(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.H1 = size;
        int M3 = cn.M(388.0f);
        this.I1 = M3;
        setMeasuredDimension(size, M3);
        int M4 = cn.M(10.0f);
        this.J1 = M4;
        this.G1 = (this.H1 - (M4 << 1)) - (this.K1 << 1);
        tbc tbcVar = this.h;
        if (tbcVar != null && tbcVar.d != null && tbcVar.c == null) {
            tbcVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                tbc tbcVar2 = (tbc) obj;
                if (tbcVar2.d != null && tbcVar2.c == null) {
                    tbcVar2.a(false);
                    tbcVar2.b();
                }
            }
        }
        if (this.S != null && this.e0 == null) {
            v();
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.acc.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        tbc tbcVar = this.h;
        long j = tbcVar.e;
        this.f = Utilities.k((((tbcVar.h + tbcVar.g) / 2.0f) * ((float) j)) - (((float) min) / 2.0f), j - min, 0L);
        invalidate();
    }

    public final boolean q(int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.acc.q(int):boolean");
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
        tbc tbcVar;
        tbc tbcVar2 = this.h;
        ArrayList arrayList = this.s;
        if (tbcVar2 != null || this.R || !arrayList.isEmpty()) {
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            obc obcVar = this.z1;
            float a = ((((f - this.K1) - this.J1) / this.G1) - (obcVar.f * obcVar.c.c)) / obcVar.a();
            tbc tbcVar3 = this.w;
            if (tbcVar3 != null) {
                j = (tbcVar3.g * ((float) tbcVar3.e)) + ((float) tbcVar3.f);
            } else {
                j = 0;
            }
            float f2 = a * ((float) min);
            if (tbcVar3 == null) {
                if (this.h == null) {
                    j = this.U;
                } else {
                    j = 0;
                }
            }
            long i = Utilities.i((f2 - ((float) j)) + ((float) this.f), (float) getBaseDuration(), 0.0f);
            tbc tbcVar4 = this.h;
            if (tbcVar4 != null) {
                float f3 = ((float) i) / ((float) tbcVar4.e);
                if (f3 < tbcVar4.g || f3 > tbcVar4.h) {
                    return false;
                }
            }
            if (this.w == null || (i >= 0 && i < (tbcVar.h - tbcVar.g) * ((float) tbcVar.e))) {
                if (this.R && tbcVar4 == null && arrayList.isEmpty()) {
                    float f4 = ((float) i) / ((float) this.V);
                    if (f4 < this.W || f4 > this.a0) {
                        return false;
                    }
                }
                this.e = i;
                invalidate();
                sbc sbcVar = this.a;
                if (sbcVar != null) {
                    sbcVar.y(i, z);
                }
                t5a t5aVar = this.h1;
                if (t5aVar != null) {
                    cn.r(t5aVar);
                    this.h1 = null;
                }
                if (z) {
                    t5a t5aVar2 = new t5a(this, i, (byte) 11);
                    this.h1 = t5aVar2;
                    cn.h3(t5aVar2, 150L);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public void setCollage(ArrayList<crb> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        ybc ybcVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            tbc tbcVar = (tbc) arrayList2.get(i);
            if (tbcVar != null && (ybcVar = tbcVar.c) != null) {
                ybcVar.a();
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
            rbc rbcVar = (rbc) arrayList3.get(i2);
            if (rbcVar != null) {
                rbcVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.l0.f(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                crb crbVar = arrayList.get(i3);
                if (crbVar.K) {
                    tbc tbcVar2 = new tbc(this);
                    tbcVar2.a = i3;
                    tbcVar2.b = false;
                    tbcVar2.d = crbVar.L.getAbsolutePath();
                    tbcVar2.e = crbVar.h0;
                    tbcVar2.f = crbVar.X;
                    tbcVar2.i = crbVar.P;
                    tbcVar2.g = crbVar.V;
                    tbcVar2.h = crbVar.W;
                    tbcVar2.a(false);
                    tbcVar2.b();
                    arrayList2.add(tbcVar2);
                }
            }
        }
        w();
        this.n = 0;
    }

    public void setDelegate(sbc sbcVar) {
        this.a = sbcVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.acc.setProgress(long):void");
    }

    public void setRoundNull(boolean z) {
        t(null, 0L, 0L, 0.0f, 0.0f, 0.0f, z);
    }

    public void setTimeHintContainer(ViewGroup viewGroup) {
        this.B1.h(viewGroup);
    }

    public void setVideoLeft(float f) {
        tbc tbcVar = this.h;
        if (tbcVar == null) {
            return;
        }
        tbcVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        tbc tbcVar = this.h;
        if (tbcVar == null) {
            return;
        }
        tbcVar.h = f;
        invalidate();
    }

    public final void t(String str, long j, long j2, float f, float f2, float f3, boolean z) {
        boolean z2;
        long j3;
        boolean z3;
        boolean z4;
        tbc tbcVar;
        long maxScrollDuration;
        if (TextUtils.equals(this.J, str)) {
            return;
        }
        ybc ybcVar = this.Q;
        Long l = null;
        if (ybcVar != null) {
            ybcVar.a();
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
            if (getMeasuredWidth() > 0 && this.Q == null && ((tbcVar = this.h) == null || tbcVar.e >= 1)) {
                String str2 = this.J;
                int i = this.H1;
                int i2 = this.K1;
                int i3 = (i - i2) - i2;
                int M = cn.M(38.0f);
                long j5 = this.L;
                if (j5 > 2) {
                    l = Long.valueOf(j5);
                }
                tbc tbcVar2 = this.h;
                if (tbcVar2 != null) {
                    maxScrollDuration = tbcVar2.e;
                } else {
                    maxScrollDuration = getMaxScrollDuration();
                }
                j3 = j4;
                z2 = false;
                z3 = true;
                this.Q = new ybc(this, false, str2, i3, M, l, maxScrollDuration, -1L, -1L, new qbc(this, (byte) 1));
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
        tbc tbcVar = this.h;
        if (tbcVar == null) {
            str2 = null;
        } else {
            str2 = tbcVar.d;
        }
        if (TextUtils.equals(str2, str)) {
            return;
        }
        tbc tbcVar2 = this.h;
        if (tbcVar2 != null) {
            ybc ybcVar = tbcVar2.c;
            if (ybcVar != null) {
                ybcVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            tbc tbcVar3 = new tbc(this);
            this.h = tbcVar3;
            tbcVar3.b = z;
            tbcVar3.d = str;
            tbcVar3.e = j;
            tbcVar3.i = f;
            tbcVar3.a(false);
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
                this.e0 = new rbc(this, this.S, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.b0 = false;
                this.k0.f(true, 1.0f);
            }
        }
    }

    public final void w() {
        tbc tbcVar;
        zea zeaVar = new zea((byte) 19);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, zeaVar);
        if (arrayList.isEmpty()) {
            tbcVar = null;
        } else {
            tbcVar = (tbc) arrayList.get(0);
        }
        this.w = tbcVar;
        if (tbcVar != null) {
            long j = tbcVar.f;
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
            obc obcVar = this.z1;
            obcVar.g((this.C1 - ((float) this.f)) / f, Math.round(Utilities.i(f / 2500.0f, 12.0f, 2.0f)));
            obcVar.f(this.k1, this.K1 + this.J1, this.G1);
            obcVar.d(this.D1, false);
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
        obc obcVar = this.z1;
        if ((!obcVar.d && !this.s1) || !q(i)) {
            this.B1.b();
            return;
        }
        float h = h(i);
        float contentHeight = ((this.I1 - getContentHeight()) + this.L1) - cn.O(4.0f);
        long j3 = this.D1;
        long j4 = -1;
        if (obcVar.d) {
            if (i != 2 && i != 3) {
                if (i != 6 && i != 7) {
                    if (i != 10 && i != 11) {
                        if ((i == 13 || i == 14) && (i2 = this.o1) >= 0) {
                            ArrayList arrayList = this.s;
                            if (i2 < arrayList.size()) {
                                tbc tbcVar = (tbc) arrayList.get(this.o1);
                                f = tbcVar.h - tbcVar.g;
                                j = tbcVar.e;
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
                tbc tbcVar2 = this.h;
                if (tbcVar2 != null) {
                    f = tbcVar2.h - tbcVar2.g;
                    j = tbcVar2.e;
                    j4 = f * ((float) j);
                }
            }
        }
        this.B1.i(h, contentHeight, j3, j4);
    }
}
