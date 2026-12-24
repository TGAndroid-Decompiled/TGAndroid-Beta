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
public final class kdc extends View {
    private final Path A0;
    public final bdc A1;
    public final RectF B0;
    public final oic B1;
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
    public final jdc M0;
    public float N;
    public final Paint N0;
    public float O;
    public final Drawable O0;
    public float P;
    public final TextPaint P0;
    public idc Q;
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
    public ddc a;
    public float a0;
    public final hda a1;
    public Runnable b;
    public boolean b0;
    public boolean b1;
    public int c;
    public float c0;
    public final vfb c1;
    public Runnable d;
    public boolean d0;
    public long d1;
    public long e;
    public cdc e0;
    public long e1;
    public long f;
    public int f0;
    public final io f1;
    public final io g0;
    public long g1;
    public edc h;
    public final io h0;
    public yx9 h1;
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
    public final to0 o0;
    public int o1;
    public final xo0 p0;
    public int p1;
    public final xo0 q0;
    public int q1;
    public final ArrayList r;
    public final xo0 r0;
    public boolean r1;
    public final ArrayList s;
    public final RectF s0;
    public boolean s1;
    private final Path t0;
    public float t1;
    public final z4c u0;
    public boolean u1;
    public final Drawable v0;
    public VelocityTracker v1;
    public edc w;
    public final jdc w0;
    public boolean w1;
    public final Paint x;
    public final RectF x0;
    public boolean x1;
    private final Path y;
    public final Paint y0;
    public float y1;
    private final Path z0;
    public final zcc z1;

    public kdc(Context context, ViewGroup viewGroup, gvb gvbVar, h8c h8cVar, to0 to0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.H = new Path();
        this.f0 = 1;
        m93 m93Var = m93.h;
        this.g0 = new io(this, 0L, 360L, m93Var);
        this.h0 = new io(360L, this, m93Var);
        this.i0 = new io(this, 0L, 360L, m93Var);
        this.j0 = new io(360L, this, m93Var);
        this.k0 = new io(this, 0L, 360L, m93Var);
        this.l0 = new io(this, 0L, 360L, m93Var);
        this.m0 = new io(this, 0L, 320L, m93Var);
        this.n0 = true;
        this.s0 = new RectF();
        this.t0 = new Path();
        this.w0 = new jdc();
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
        this.M0 = new jdc();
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
        this.a1 = new hda(getContext(), null);
        this.d1 = -1L;
        this.e1 = -1L;
        this.f1 = new io(0.0f, this, 0L, 340L, m93Var);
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
        this.z1 = new zcc(this, new jzb(this, (byte) 6));
        this.A1 = new bdc(this, (byte) 0);
        this.B1 = new oic(this);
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
        this.u0 = new z4c(xo6.M0(2131743903, null), 12.0f, cn.o());
        Drawable mutate = getContext().getResources().getDrawable(2131232820).mutate();
        this.v0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231197).mutate();
        this.O0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0 = to0Var;
        this.p0 = new xo0(to0Var, this, 0, false);
        this.q0 = new xo0(to0Var, this, 3, false);
        this.r0 = new xo0(to0Var, this, 4, false);
        this.c1 = new vfb(this, viewGroup, h8cVar, to0Var, gvbVar, (byte) 9);
    }

    private float getAudioHeight() {
        return cn.Y1(this.j0.e(this.T), cn.M(28.0f), cn.M(38.0f));
    }

    public long getBaseDuration() {
        edc edcVar = this.h;
        if (edcVar != null) {
            return Math.max(1L, edcVar.e);
        }
        edc edcVar2 = this.w;
        if (edcVar2 != null) {
            return Math.max(1L, edcVar2.e);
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
            f += cn.Y1(((edc) arrayList.get(i)).k.c, cn.M(28.0f), cn.M(38.0f));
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
        edc edcVar = this.h;
        if (edcVar == null) {
            return 0.0f;
        }
        return cn.Y1(edcVar.k.c, cn.M(28.0f), cn.M(38.0f));
    }

    public final void b(float r25, float r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kdc.b(float, float, boolean):void");
    }

    public final void c() {
        long k;
        float max;
        edc edcVar;
        edc edcVar2;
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
            if (i == 4 && (edcVar2 = this.h) != null) {
                float f4 = edcVar2.g;
                long j = this.f;
                long j2 = edcVar2.e;
                float f5 = (float) j2;
                if (f4 < ((float) j) / f5) {
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    if (edcVar2.h > ((float) (j + min)) / f5) {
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
                edc edcVar3 = this.h;
                float f6 = ((float) (k2 - j)) / ((float) edcVar3.e);
                if (f6 > f) {
                    max2 = Math.min(1.0f - edcVar3.h, f6);
                } else {
                    max2 = Math.max(f - edcVar3.g, f6);
                }
                edc edcVar4 = this.h;
                edcVar4.g = Utilities.i(edcVar4.g + max2, 1.0f, f);
                edc edcVar5 = this.h;
                edcVar5.h = Utilities.i(edcVar5.h + max2, 1.0f, f);
                ddc ddcVar = this.a;
                if (ddcVar != null) {
                    ddcVar.H(false, this.h.g);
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
                    if (this.T && (edcVar = this.h) != null) {
                        float f9 = edcVar.h;
                        float f10 = (float) edcVar.e;
                        k = Utilities.k(j4 - (i2 * M), (f9 * f10) - (f7 * f8), (edcVar.g * f10) - (this.a0 * f8));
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
                    ddc ddcVar2 = this.a;
                    if (ddcVar2 != null) {
                        ddcVar2.i0(this.W);
                        this.a.e0(this.a0);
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
        hda hdaVar = this.a1;
        if (hdaVar.b()) {
            int i = hdaVar.j;
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            if (this.w1) {
                this.f = Math.max(0.0f, (((i - this.K1) - this.J1) / this.G1) * ((float) min));
            } else if (!this.T) {
                hdaVar.a();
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
            ddc ddcVar = this.a;
            if (ddcVar != null) {
                ddcVar.O(false);
            }
        }
    }

    public final int d(android.view.MotionEvent r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kdc.d(android.view.MotionEvent, boolean):int");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kdc.dispatchDraw(android.graphics.Canvas):void");
    }

    public final void e(float f, float f2, float f3, long j, Canvas canvas) {
        long j2;
        float f4;
        if (this.b1) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = (float) Utilities.k(j, getBaseDuration(), 0L);
        edc edcVar = this.w;
        if (edcVar != null) {
            f4 = (edcVar.g * ((float) edcVar.e)) + ((float) edcVar.f);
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
        zcc zccVar = this.z1;
        float g = ds1.g(zccVar.f, zccVar.c.c, zccVar.a() * f5, f6, this.K1 + this.J1);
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
        float y = rl4.y(cn.M(f7), M, 2.0f, f3);
        float f11 = f + f2;
        float f12 = (f11 - M2) / 2.0f;
        if (this.b1) {
            f8 = 2.0f;
        } else {
            f8 = 10.0f;
        }
        float f13 = (f11 + M2) / 2.0f;
        rectF.set(y, f12, ax2.B(cn.M(f8), M, 2.0f, f3), f13);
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
        float x = ds1.x(cn.M(f9), M, 2.0f, f4);
        if (this.b1) {
            f10 = 2.5f;
        }
        rectF.set(x, f12, rl4.x(cn.M(f10), M, 2.0f, f4), f13);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, cn.M(1.0f), cn.M(1.0f), paint2);
            if (paint != null) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, cn.M(1.0f), cn.M(1.0f), paint5);
            }
        }
        canvas.restore();
    }

    public final void g(Canvas canvas, idc idcVar, int i, int i2, float f, int i3, float f2, Paint paint) {
        ycc yccVar;
        int i4;
        ycc yccVar2;
        float f3;
        float f4;
        float f5;
        boolean z;
        float f6;
        int i5;
        float d;
        float f7;
        Bitmap bitmap;
        idc idcVar2 = idcVar;
        int i6 = idcVar2.f;
        if (i6 != 0) {
            float a = this.z1.a();
            float f8 = i6;
            float f9 = f8 * a;
            int min = Math.min(idcVar2.d.size(), i2);
            if (a > 1.0f) {
                if (idcVar2.k == null && !idcVar2.l && idcVar2.i != null && idcVar2.f > 0 && idcVar2.b > 0) {
                    idcVar2.k = new ycc(idcVar2.q, idcVar2.i, 0L, idcVar2.f, idcVar2.g, idcVar2.h);
                }
                yccVar = idcVar2.k;
            } else {
                yccVar = null;
            }
            int i7 = (int) this.z1.e;
            if (yccVar != null) {
                long j = idcVar2.j;
                if (j == -1) {
                    j = 0;
                }
                float f10 = ((float) idcVar2.b) / i7;
                i4 = i7;
                if (yccVar.l != j || yccVar.m != f10) {
                    yccVar.a();
                    yccVar.l = j;
                    yccVar.m = f10;
                }
            } else {
                i4 = i7;
                if (a <= 1.0f && (yccVar2 = idcVar2.k) != null) {
                    yccVar2.g();
                    idcVar2.k = null;
                }
            }
            int i8 = -1;
            float f11 = Float.MAX_VALUE;
            int i9 = 0;
            int i10 = i;
            float f12 = f;
            while (i10 < min) {
                hdc hdcVar = (hdc) idcVar2.d.get(i10);
                if (hdcVar.a != null && f12 < this.H1) {
                    float f13 = f12 + f9;
                    if (f13 > 0.0f) {
                        f3 = f8;
                        paint.setAlpha((int) (hdcVar.b.f(false, 1.0f) * 255.0f));
                        float height = i3 - ((int) ((hdcVar.a.getHeight() - f2) / 2.0f));
                        if (a <= 1.0f) {
                            canvas.drawBitmap(hdcVar.a, f12, height, paint);
                            f5 = a;
                            f4 = f9;
                            i10++;
                            f12 += f4;
                            idcVar2 = idcVar;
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
                                if (yccVar == null) {
                                    d = 0.0f;
                                } else {
                                    d = yccVar.d(min3);
                                }
                                if (d < 1.0f) {
                                    paint.setAlpha(alpha);
                                    f7 = d;
                                    canvas.drawBitmap(hdcVar.a, max, height, paint);
                                } else {
                                    f7 = d;
                                }
                                if (f7 > 0.0f) {
                                    paint.setAlpha((int) (alpha * f7));
                                    xcc xccVar = (xcc) yccVar.g.get(min3);
                                    if (xccVar == null) {
                                        bitmap = null;
                                    } else {
                                        bitmap = xccVar.a;
                                    }
                                    canvas.drawBitmap(bitmap, max, height, paint);
                                } else if (yccVar != null && this.z1.d && yccVar.h(min3)) {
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
                            idcVar2 = idcVar;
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
                idcVar2 = idcVar;
                f8 = f3;
                a = f5;
                f9 = f4;
                min = min;
            }
            if (yccVar != null) {
                yccVar.i = Math.max(yccVar.i, (i9 / 2) + i9);
                if (i8 >= 0) {
                    yccVar.f(i8);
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
        zcc zccVar = this.z1;
        float g = ds1.g(zccVar.f, zccVar.c.c, zccVar.a() * f2, f, this.K1 + this.J1);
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
        zcc zccVar = this.z1;
        if (zccVar.d) {
            if (this.r1) {
                i = 0;
            } else {
                i = this.l1;
            }
            if (q(i)) {
                zccVar.b((this.C1 - ((float) this.f)) / ((float) Math.min(getBaseDuration(), getMaxScrollDuration())));
            }
        }
    }

    public final void k(ViewGroup viewGroup, h8c h8cVar, to0 to0Var, gvb gvbVar) {
        int i;
        int i2 = this.p1;
        try {
            if (i2 == 2 && this.R) {
                q6b q6bVar = new q6b(getContext(), 0);
                q6bVar.b = 0.0f;
                q6bVar.c = 1.5f;
                q6bVar.c(this.c0);
                q6bVar.h = new kyc(this) {
                    public final kdc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        kdc kdcVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                kdcVar.h.i = f.floatValue();
                                ddc ddcVar = kdcVar.a;
                                if (ddcVar != null) {
                                    ddcVar.S(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                kdcVar.getClass();
                                kdcVar.c0 = f.floatValue();
                                ddc ddcVar2 = kdcVar.a;
                                if (ddcVar2 != null) {
                                    ddcVar2.v(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                kdcVar.getClass();
                                kdcVar.P = f.floatValue();
                                ddc ddcVar3 = kdcVar.a;
                                if (ddcVar3 != null) {
                                    ddcVar3.p(f.floatValue());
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
                g76 I = g76.I(viewGroup, h8cVar, this);
                I.q(q6bVar);
                I.o(true);
                I.b(2131232123, xo6.M0(2131744170, null), new bdc(this, (byte) 2), false);
                I.Y(5);
                I.l0 = true;
                I.d0((-(this.H1 - min2)) + cn.M(18.0f), this.J0.top);
                I.c0();
                I.U(to0Var, -gvbVar.getX(), -gvbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 1 && this.I) {
                q6b q6bVar2 = new q6b(getContext(), 0);
                q6bVar2.b = 0.0f;
                q6bVar2.c = 1.5f;
                q6bVar2.c(this.P);
                q6bVar2.h = new kyc(this) {
                    public final kdc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        kdc kdcVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                kdcVar.h.i = f.floatValue();
                                ddc ddcVar = kdcVar.a;
                                if (ddcVar != null) {
                                    ddcVar.S(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                kdcVar.getClass();
                                kdcVar.c0 = f.floatValue();
                                ddc ddcVar2 = kdcVar.a;
                                if (ddcVar2 != null) {
                                    ddcVar2.v(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                kdcVar.getClass();
                                kdcVar.P = f.floatValue();
                                ddc ddcVar3 = kdcVar.a;
                                if (ddcVar3 != null) {
                                    ddcVar3.p(f.floatValue());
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
                g76 I2 = g76.I(viewGroup, h8cVar, this);
                I2.q(q6bVar2);
                I2.o(true);
                I2.b(2131232123, xo6.M0(2131743934, null), new bdc(this, (byte) 3), false);
                I2.Y(5);
                I2.l0 = true;
                I2.d0((-(this.H1 - min4)) + cn.M(18.0f), this.B0.top);
                I2.c0();
                I2.U(to0Var, -gvbVar.getX(), -gvbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 0 && this.h != null) {
                q6b q6bVar3 = new q6b(getContext(), 0);
                q6bVar3.b = 0.0f;
                q6bVar3.c = 1.5f;
                q6bVar3.c(this.h.i);
                q6bVar3.h = new kyc(this) {
                    public final kdc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        kdc kdcVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                kdcVar.h.i = f.floatValue();
                                ddc ddcVar = kdcVar.a;
                                if (ddcVar != null) {
                                    ddcVar.S(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                kdcVar.getClass();
                                kdcVar.c0 = f.floatValue();
                                ddc ddcVar2 = kdcVar.a;
                                if (ddcVar2 != null) {
                                    ddcVar2.v(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                kdcVar.getClass();
                                kdcVar.P = f.floatValue();
                                ddc ddcVar3 = kdcVar.a;
                                if (ddcVar3 != null) {
                                    ddcVar3.p(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                g76 I3 = g76.I(viewGroup, h8cVar, this);
                I3.q(q6bVar3);
                I3.Y(5);
                I3.l0 = true;
                I3.d0(cn.M(18.0f), this.x0.top);
                I3.c0();
                I3.U(to0Var, -gvbVar.getX(), -gvbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 3 && (i = this.q1) >= 0) {
                ArrayList arrayList = this.s;
                if (i < arrayList.size()) {
                    edc edcVar = (edc) arrayList.get(this.q1);
                    q6b q6bVar4 = new q6b(getContext(), 0);
                    q6bVar4.b = 0.0f;
                    q6bVar4.c = 1.5f;
                    q6bVar4.c(edcVar.i);
                    q6bVar4.h = new vh9(this, edcVar, (byte) 28);
                    g76 I4 = g76.I(viewGroup, h8cVar, this);
                    I4.q(q6bVar4);
                    I4.Y(5);
                    I4.l0 = true;
                    I4.d0(cn.M(18.0f), edcVar.j.top);
                    I4.c0();
                    I4.U(to0Var, -gvbVar.getX(), -gvbVar.getY());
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
        edc edcVar = this.h;
        if (edcVar == null && !this.I) {
            long j7 = this.U;
            long k3 = Utilities.k(j7 + f, 0L, -(this.V - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.U = k3;
            float f5 = (float) (k3 - j7);
            this.W = Utilities.i(this.W - (f5 / ((float) this.V)), 1.0f, 0.0f);
            this.a0 = Utilities.i(this.a0 - (f5 / ((float) this.V)), 1.0f, 0.0f);
            ddc ddcVar = this.a;
            if (ddcVar != null) {
                ddcVar.i0(this.W);
                this.a.e0(this.a0);
            }
        } else if (this.T) {
            if (edcVar != null) {
                float f6 = edcVar.g;
                long j8 = edcVar.e;
                f2 = ((float) j8) * f6;
                float f7 = edcVar.h;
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
                ddc ddcVar2 = this.a;
                if (ddcVar2 != null) {
                    ddcVar2.i0(this.W);
                    this.a.e0(this.a0);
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
                ddc ddcVar3 = this.a;
                if (ddcVar3 != null) {
                    ddcVar3.i0(this.W);
                    this.a.e0(this.a0);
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
        ddc ddcVar4 = this.a;
        if (ddcVar4 != null) {
            ddcVar4.A0(this.U + (this.W * ((float) this.V)));
        }
        if (!this.s1) {
            ddc ddcVar5 = this.a;
            if (ddcVar5 != null) {
                ddcVar5.O(true);
                edc edcVar2 = this.h;
                if (edcVar2 != null) {
                    long j20 = this.U + (this.W * ((float) this.V));
                    float f17 = edcVar2.h;
                    float f18 = (float) edcVar2.e;
                    k2 = Utilities.k(j20, f17 * f18, edcVar2.g * f18);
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
                ddc ddcVar6 = this.a;
                this.e = k2;
                ddcVar6.y(k2, false);
                return;
            } else if (!this.x1) {
                return;
            }
        }
        edc edcVar3 = this.h;
        if (edcVar3 != null) {
            long j22 = this.U + (this.W * ((float) this.V));
            float f22 = edcVar3.h;
            float f23 = (float) edcVar3.e;
            k = Utilities.k(j22, f22 * f23, edcVar3.g * f23);
            this.e = k;
        } else if (this.I && edcVar3 != null) {
            long j23 = this.U + (this.W * ((float) this.V));
            float f24 = this.O;
            float f25 = (float) edcVar3.e;
            k = Utilities.k(j23, f24 * f25, this.N * f25);
            this.e = k;
        } else {
            float f26 = this.W;
            k = Utilities.k(f26 * ((float) j5), this.V, 0L);
            this.e = k;
        }
        ddc ddcVar7 = this.a;
        if (ddcVar7 != null) {
            ddcVar7.y(k, false);
        }
    }

    public final void o(edc edcVar, float f) {
        long j;
        long k;
        long j2;
        long k2;
        long j3;
        long j4;
        long j5;
        long j6;
        if (edcVar != null) {
            edc edcVar2 = this.w;
            if (edcVar2 != edcVar && edcVar2 != null) {
                if (this.n == this.s.indexOf(edcVar)) {
                    edc edcVar3 = this.w;
                    float f2 = (float) edcVar3.e;
                    float f3 = edcVar.h;
                    float f4 = (float) edcVar.e;
                    float f5 = edcVar.g;
                    long j7 = (f2 * 0.0f) - (f5 * f4);
                    float min = Math.min(f3 - f5, ((edcVar3.h - edcVar3.g) * f2) / f4);
                    long j8 = edcVar.f;
                    long j9 = f;
                    long j10 = j8 + j9;
                    if (j10 > (f2 * 1.0f) - (f3 * f4)) {
                        edc edcVar4 = this.w;
                        float i = Utilities.i((((edcVar4.h * ((float) edcVar4.e)) - ((float) j8)) - ((float) j9)) / ((float) edcVar.e), 1.0f, min);
                        edcVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        edcVar.g = i2;
                        edc edcVar5 = this.w;
                        float f6 = edcVar5.h;
                        float f7 = (float) edcVar5.e;
                        float f8 = edcVar.h;
                        float f9 = (float) edcVar.e;
                        long j11 = (f6 * f7) - (f8 * f9);
                        long j12 = (edcVar5.g * f7) - (i2 * f9);
                        if (j11 < j12) {
                            j6 = j12;
                            j5 = j11;
                        } else {
                            j5 = j12;
                            j6 = j11;
                        }
                        edcVar.f = Utilities.k(edcVar.f + j9, j6, j5);
                        ddc ddcVar = this.a;
                        if (ddcVar != null) {
                            ddcVar.c0(edcVar.g, edcVar.a);
                            this.a.p0(edcVar.h, edcVar.a);
                        }
                    } else if (j10 < j7) {
                        edc edcVar6 = this.w;
                        float i3 = Utilities.i((((edcVar6.g * ((float) edcVar6.e)) - ((float) j8)) - ((float) j9)) / ((float) edcVar.e), 1.0f - min, 0.0f);
                        edcVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        edcVar.h = i4;
                        edc edcVar7 = this.w;
                        float f10 = edcVar7.h;
                        float f11 = (float) edcVar7.e;
                        float f12 = (float) edcVar.e;
                        long j13 = (f10 * f11) - (i4 * f12);
                        long j14 = (edcVar7.g * f11) - (edcVar.g * f12);
                        if (j13 < j14) {
                            j4 = j14;
                            j3 = j13;
                        } else {
                            j3 = j14;
                            j4 = j13;
                        }
                        edcVar.f = Utilities.k(edcVar.f + j9, j4, j3);
                        ddc ddcVar2 = this.a;
                        if (ddcVar2 != null) {
                            ddcVar2.c0(edcVar.g, edcVar.a);
                            this.a.p0(edcVar.h, edcVar.a);
                        }
                    } else {
                        edcVar.f = j10;
                    }
                } else {
                    long j15 = edcVar.f + f;
                    float f13 = (float) edcVar.e;
                    edcVar.f = Utilities.k(j15, ((float) getBaseDuration()) - (edcVar.h * f13), (-edcVar.g) * f13);
                }
            }
            invalidate();
            ddc ddcVar3 = this.a;
            if (ddcVar3 != null) {
                ddcVar3.x0(edcVar.a, edcVar.f);
            }
            if (!this.s1) {
                ddc ddcVar4 = this.a;
                if (ddcVar4 != null) {
                    ddcVar4.O(true);
                    edc edcVar8 = this.w;
                    if (edcVar8 != edcVar && edcVar8 != null) {
                        long j16 = edcVar.f + (edcVar.g * ((float) edcVar.e));
                        float f14 = edcVar8.h;
                        float f15 = (float) edcVar8.e;
                        k2 = Utilities.k(j16, f14 * f15, edcVar8.g * f15);
                    } else {
                        float f16 = edcVar.g;
                        k2 = Utilities.k(f16 * ((float) j2), edcVar.e, 0L);
                    }
                    edc edcVar9 = this.w;
                    if (edcVar9 != edcVar && edcVar9 != null && Math.abs(this.e - k2) > 400) {
                        this.g1 = this.e;
                        this.f1.f(true, 1.0f);
                    }
                    ddc ddcVar5 = this.a;
                    this.e = k2;
                    ddcVar5.y(k2, false);
                    return;
                } else if (!this.x1) {
                    return;
                }
            }
            edc edcVar10 = this.w;
            if (edcVar10 != edcVar && edcVar10 != null) {
                long j17 = edcVar.f + (edcVar.g * ((float) edcVar.e));
                float f17 = edcVar10.h;
                float f18 = (float) edcVar10.e;
                k = Utilities.k(j17, f17 * f18, edcVar10.g * f18);
                this.e = k;
            } else {
                float f19 = edcVar.g;
                k = Utilities.k(f19 * ((float) j), edcVar.e, 0L);
                this.e = k;
            }
            ddc ddcVar6 = this.a;
            if (ddcVar6 != null) {
                ddcVar6.y(k, false);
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
        edc edcVar = this.h;
        if (edcVar != null && edcVar.d != null && edcVar.c == null) {
            edcVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                edc edcVar2 = (edc) obj;
                if (edcVar2.d != null && edcVar2.c == null) {
                    edcVar2.a(false);
                    edcVar2.b();
                }
            }
        }
        if (this.S != null && this.e0 == null) {
            v();
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kdc.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        edc edcVar = this.h;
        long j = edcVar.e;
        this.f = Utilities.k((((edcVar.h + edcVar.g) / 2.0f) * ((float) j)) - (((float) min) / 2.0f), j - min, 0L);
        invalidate();
    }

    public final boolean q(int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kdc.q(int):boolean");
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
        edc edcVar;
        edc edcVar2 = this.h;
        ArrayList arrayList = this.s;
        if (edcVar2 != null || this.R || !arrayList.isEmpty()) {
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            zcc zccVar = this.z1;
            float a = ((((f - this.K1) - this.J1) / this.G1) - (zccVar.f * zccVar.c.c)) / zccVar.a();
            edc edcVar3 = this.w;
            if (edcVar3 != null) {
                j = (edcVar3.g * ((float) edcVar3.e)) + ((float) edcVar3.f);
            } else {
                j = 0;
            }
            float f2 = a * ((float) min);
            if (edcVar3 == null) {
                if (this.h == null) {
                    j = this.U;
                } else {
                    j = 0;
                }
            }
            long i = Utilities.i((f2 - ((float) j)) + ((float) this.f), (float) getBaseDuration(), 0.0f);
            edc edcVar4 = this.h;
            if (edcVar4 != null) {
                float f3 = ((float) i) / ((float) edcVar4.e);
                if (f3 < edcVar4.g || f3 > edcVar4.h) {
                    return false;
                }
            }
            if (this.w == null || (i >= 0 && i < (edcVar.h - edcVar.g) * ((float) edcVar.e))) {
                if (this.R && edcVar4 == null && arrayList.isEmpty()) {
                    float f4 = ((float) i) / ((float) this.V);
                    if (f4 < this.W || f4 > this.a0) {
                        return false;
                    }
                }
                this.e = i;
                invalidate();
                ddc ddcVar = this.a;
                if (ddcVar != null) {
                    ddcVar.y(i, z);
                }
                yx9 yx9Var = this.h1;
                if (yx9Var != null) {
                    cn.r(yx9Var);
                    this.h1 = null;
                }
                if (z) {
                    yx9 yx9Var2 = new yx9(this, i, (byte) 12);
                    this.h1 = yx9Var2;
                    cn.h3(yx9Var2, 150L);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public void setCollage(ArrayList<bsb> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        idc idcVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            edc edcVar = (edc) arrayList2.get(i);
            if (edcVar != null && (idcVar = edcVar.c) != null) {
                idcVar.a();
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
            cdc cdcVar = (cdc) arrayList3.get(i2);
            if (cdcVar != null) {
                cdcVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.l0.f(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                bsb bsbVar = arrayList.get(i3);
                if (bsbVar.K) {
                    edc edcVar2 = new edc(this);
                    edcVar2.a = i3;
                    edcVar2.b = false;
                    edcVar2.d = bsbVar.L.getAbsolutePath();
                    edcVar2.e = bsbVar.h0;
                    edcVar2.f = bsbVar.X;
                    edcVar2.i = bsbVar.P;
                    edcVar2.g = bsbVar.V;
                    edcVar2.h = bsbVar.W;
                    edcVar2.a(false);
                    edcVar2.b();
                    arrayList2.add(edcVar2);
                }
            }
        }
        w();
        this.n = 0;
    }

    public void setDelegate(ddc ddcVar) {
        this.a = ddcVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kdc.setProgress(long):void");
    }

    public void setRoundNull(boolean z) {
        t(null, 0L, 0L, 0.0f, 0.0f, 0.0f, z);
    }

    public void setTimeHintContainer(ViewGroup viewGroup) {
        this.B1.h(viewGroup);
    }

    public void setVideoLeft(float f) {
        edc edcVar = this.h;
        if (edcVar == null) {
            return;
        }
        edcVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        edc edcVar = this.h;
        if (edcVar == null) {
            return;
        }
        edcVar.h = f;
        invalidate();
    }

    public final void t(String str, long j, long j2, float f, float f2, float f3, boolean z) {
        boolean z2;
        long j3;
        boolean z3;
        boolean z4;
        edc edcVar;
        long maxScrollDuration;
        if (TextUtils.equals(this.J, str)) {
            return;
        }
        idc idcVar = this.Q;
        Long l = null;
        if (idcVar != null) {
            idcVar.a();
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
            if (getMeasuredWidth() > 0 && this.Q == null && ((edcVar = this.h) == null || edcVar.e >= 1)) {
                String str2 = this.J;
                int i = this.H1;
                int i2 = this.K1;
                int i3 = (i - i2) - i2;
                int M = cn.M(38.0f);
                long j5 = this.L;
                if (j5 > 2) {
                    l = Long.valueOf(j5);
                }
                edc edcVar2 = this.h;
                if (edcVar2 != null) {
                    maxScrollDuration = edcVar2.e;
                } else {
                    maxScrollDuration = getMaxScrollDuration();
                }
                j3 = j4;
                z2 = false;
                z3 = true;
                this.Q = new idc(this, false, str2, i3, M, l, maxScrollDuration, -1L, -1L, new bdc(this, (byte) 1));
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
        edc edcVar = this.h;
        if (edcVar == null) {
            str2 = null;
        } else {
            str2 = edcVar.d;
        }
        if (TextUtils.equals(str2, str)) {
            return;
        }
        edc edcVar2 = this.h;
        if (edcVar2 != null) {
            idc idcVar = edcVar2.c;
            if (idcVar != null) {
                idcVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            edc edcVar3 = new edc(this);
            this.h = edcVar3;
            edcVar3.b = z;
            edcVar3.d = str;
            edcVar3.e = j;
            edcVar3.i = f;
            edcVar3.a(false);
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
                this.e0 = new cdc(this, this.S, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.b0 = false;
                this.k0.f(true, 1.0f);
            }
        }
    }

    public final void w() {
        edc edcVar;
        zfa zfaVar = new zfa((byte) 21);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, zfaVar);
        if (arrayList.isEmpty()) {
            edcVar = null;
        } else {
            edcVar = (edc) arrayList.get(0);
        }
        this.w = edcVar;
        if (edcVar != null) {
            long j = edcVar.f;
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
            zcc zccVar = this.z1;
            zccVar.g((this.C1 - ((float) this.f)) / f, Math.round(Utilities.i(f / 2500.0f, 12.0f, 2.0f)));
            zccVar.f(this.k1, this.K1 + this.J1, this.G1);
            zccVar.d(this.D1, false);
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
        zcc zccVar = this.z1;
        if ((!zccVar.d && !this.s1) || !q(i)) {
            this.B1.b();
            return;
        }
        float h = h(i);
        float contentHeight = ((this.I1 - getContentHeight()) + this.L1) - cn.O(4.0f);
        long j3 = this.D1;
        long j4 = -1;
        if (zccVar.d) {
            if (i != 2 && i != 3) {
                if (i != 6 && i != 7) {
                    if (i != 10 && i != 11) {
                        if ((i == 13 || i == 14) && (i2 = this.o1) >= 0) {
                            ArrayList arrayList = this.s;
                            if (i2 < arrayList.size()) {
                                edc edcVar = (edc) arrayList.get(this.o1);
                                f = edcVar.h - edcVar.g;
                                j = edcVar.e;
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
                edc edcVar2 = this.h;
                if (edcVar2 != null) {
                    f = edcVar2.h - edcVar2.g;
                    j = edcVar2.e;
                    j4 = f * ((float) j);
                }
            }
        }
        this.B1.i(h, contentHeight, j3, j4);
    }
}
