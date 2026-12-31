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
public final class oze extends View {
    private final Path A0;
    public final fze A1;
    public final RectF B0;
    public final o4f B1;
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
    public final nze M0;
    public float N;
    public final Paint N0;
    public float O;
    public final Drawable O0;
    public float P;
    public final TextPaint P0;
    public mze Q;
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
    public hze a;
    public float a0;
    public final ez9 a1;
    public Runnable b;
    public boolean b0;
    public boolean b1;
    public int c;
    public float c0;
    public final iza c1;
    public Runnable d;
    public boolean d0;
    public long d1;
    public long e;
    public gze e0;
    public long e1;
    public long f;
    public int f0;
    public final un f1;
    public final un g0;
    public long g1;
    public ize h;
    public final un h0;
    public ys9 h1;
    public final un i0;
    public long i1;
    public final un j0;
    public long j1;
    public final un k0;
    public float k1;
    public final un l0;
    public int l1;
    public final un m0;
    public int m1;
    public int n;
    public boolean n0;
    public int n1;
    public final nn0 o0;
    public int o1;
    public final rn0 p0;
    public int p1;
    public final rn0 q0;
    public int q1;
    public final ArrayList r;
    public final rn0 r0;
    public boolean r1;
    public final ArrayList s;
    public final RectF s0;
    public boolean s1;
    private final Path t0;
    public float t1;
    public final ore u0;
    public boolean u1;
    public final Drawable v0;
    public VelocityTracker v1;
    public ize w;
    public final nze w0;
    public boolean w1;
    public final Paint x;
    public final RectF x0;
    public boolean x1;
    private final Path y;
    public final Paint y0;
    public float y1;
    private final Path z0;
    public final dze z1;

    public oze(Context context, ViewGroup viewGroup, beb bebVar, wue wueVar, nn0 nn0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.H = new Path();
        this.f0 = 1;
        t43 t43Var = t43.h;
        this.g0 = new un(this, 0L, 360L, t43Var);
        this.h0 = new un(360L, this, t43Var);
        this.i0 = new un(this, 0L, 360L, t43Var);
        this.j0 = new un(360L, this, t43Var);
        this.k0 = new un(this, 0L, 360L, t43Var);
        this.l0 = new un(this, 0L, 360L, t43Var);
        this.m0 = new un(this, 0L, 320L, t43Var);
        this.n0 = true;
        this.s0 = new RectF();
        this.t0 = new Path();
        this.w0 = new nze();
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
        this.M0 = new nze();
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
        this.a1 = new ez9(getContext(), null);
        this.d1 = -1L;
        this.e1 = -1L;
        this.f1 = new un(0.0f, this, 0L, 340L, t43Var);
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
        this.z1 = new dze(this, new i9b(this, (byte) 9));
        this.A1 = new fze(this, (byte) 0);
        this.B1 = new o4f(this);
        this.F1 = new float[8];
        paint7.setColor(Integer.MAX_VALUE);
        textPaint2.setTextSize(pm.M(12.0f));
        textPaint2.setTypeface(pm.o());
        textPaint2.setColor(-1);
        textPaint3.setTextSize(pm.M(12.0f));
        textPaint3.setColor(-1);
        paint6.setColor(1090519039);
        paint8.setShader(linearGradient);
        paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        paint.setShadowLayer(pm.M(1.0f), 0.0f, pm.M(1.0f), 436207616);
        textPaint.setTextSize(pm.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(pm.M(2.0f), 0.0f, pm.M(2.0f), 1073741824);
        textPaint.setTypeface(pm.o());
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-16777216);
        paint5.setColor(-1);
        paint4.setColor(637534208);
        this.u0 = new ore(rf6.M0(2131743870, null), 12.0f, pm.o());
        Drawable mutate = getContext().getResources().getDrawable(2131232820).mutate();
        this.v0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231197).mutate();
        this.O0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0 = nn0Var;
        this.p0 = new rn0(nn0Var, this, 0, false);
        this.q0 = new rn0(nn0Var, this, 3, false);
        this.r0 = new rn0(nn0Var, this, 4, false);
        this.c1 = new iza(this, viewGroup, wueVar, nn0Var, bebVar, (byte) 9);
    }

    private float getAudioHeight() {
        return pm.Y1(this.j0.e(this.T), pm.M(28.0f), pm.M(38.0f));
    }

    public long getBaseDuration() {
        ize izeVar = this.h;
        if (izeVar != null) {
            return Math.max(1L, izeVar.e);
        }
        ize izeVar2 = this.w;
        if (izeVar2 != null) {
            return Math.max(1L, izeVar2.e);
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
                f += pm.M(4.0f);
            }
            f += pm.Y1(((ize) arrayList.get(i)).k.c, pm.M(28.0f), pm.M(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (!this.I) {
            return 0.0f;
        }
        return pm.Y1(this.h0.e(this.K), pm.M(28.0f), pm.M(38.0f));
    }

    private float getVideoHeight() {
        ize izeVar = this.h;
        if (izeVar == null) {
            return 0.0f;
        }
        return pm.Y1(izeVar.k.c, pm.M(28.0f), pm.M(38.0f));
    }

    public final void b(float r25, float r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oze.b(float, float, boolean):void");
    }

    public final void c() {
        long k;
        float max;
        ize izeVar;
        ize izeVar2;
        float f;
        float max2;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (this.s1) {
            float f2 = 1.0f / (1000.0f / pm.r);
            float f3 = this.t1;
            long M = (pm.M(32.0f) / this.G1) * ((float) min) * f2 * f3;
            if (this.b1) {
                this.t1 = (f2 * 0.25f) + f3;
            }
            int i = this.l1;
            int i2 = -1;
            if (i == 4 && (izeVar2 = this.h) != null) {
                float f4 = izeVar2.g;
                long j = this.f;
                long j2 = izeVar2.e;
                float f5 = (float) j2;
                if (f4 < ((float) j) / f5) {
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    if (izeVar2.h > ((float) (j + min)) / f5) {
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
                ize izeVar3 = this.h;
                float f6 = ((float) (k2 - j)) / ((float) izeVar3.e);
                if (f6 > f) {
                    max2 = Math.min(1.0f - izeVar3.h, f6);
                } else {
                    max2 = Math.max(f - izeVar3.g, f6);
                }
                ize izeVar4 = this.h;
                izeVar4.g = Utilities.i(izeVar4.g + max2, 1.0f, f);
                ize izeVar5 = this.h;
                izeVar5.h = Utilities.i(izeVar5.h + max2, 1.0f, f);
                hze hzeVar = this.a;
                if (hzeVar != null) {
                    hzeVar.w(false, this.h.g);
                    this.a.m0(this.h.h);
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
                    if (this.T && (izeVar = this.h) != null) {
                        float f9 = izeVar.h;
                        float f10 = (float) izeVar.e;
                        k = Utilities.k(j4 - (i2 * M), (f9 * f10) - (f7 * f8), (izeVar.g * f10) - (this.a0 * f8));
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
                    hze hzeVar2 = this.a;
                    if (hzeVar2 != null) {
                        hzeVar2.f0(this.W);
                        this.a.d0(this.a0);
                        this.a.u(this.e, false);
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
        ez9 ez9Var = this.a1;
        if (ez9Var.b()) {
            int i = ez9Var.j;
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            if (this.w1) {
                this.f = Math.max(0.0f, (((i - this.K1) - this.J1) / this.G1) * ((float) min));
            } else if (!this.T) {
                ez9Var.a();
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
            hze hzeVar = this.a;
            if (hzeVar != null) {
                hzeVar.G(false);
            }
        }
    }

    public final int d(android.view.MotionEvent r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oze.d(android.view.MotionEvent, boolean):int");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oze.dispatchDraw(android.graphics.Canvas):void");
    }

    public final void e(float f, float f2, float f3, long j, Canvas canvas) {
        long j2;
        float f4;
        if (this.b1) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = (float) Utilities.k(j, getBaseDuration(), 0L);
        ize izeVar = this.w;
        if (izeVar != null) {
            f4 = (izeVar.g * ((float) izeVar.e)) + ((float) izeVar.f);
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
        dze dzeVar = this.z1;
        float g = vp1.g(dzeVar.f, dzeVar.c.c, dzeVar.a() * f5, f6, this.K1 + this.J1);
        float f7 = (1.0f - f3) * (((f2 - f) / 2.0f) / 2.0f);
        float f8 = f + f7;
        float f9 = f2 - f7;
        Paint paint = this.G0;
        paint.setAlpha((int) (38.0f * f3));
        Paint paint2 = this.H0;
        paint2.setAlpha((int) (f3 * 255.0f));
        RectF rectF = pm.P;
        rectF.set(g - pm.O(1.5f), f8, pm.O(1.5f) + g, f9);
        rectF.inset(-pm.O(0.66f), -pm.O(0.66f));
        canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint);
        rectF.set(g - pm.O(1.5f), f8, pm.O(1.5f) + g, f9);
        canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint2);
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
        RectF rectF = pm.P;
        float f10 = 10.0f;
        rectF.set(f3 - pm.M(10.0f), f, pm.M(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.H1, this.I1, 255, 31);
        int i = (int) (255.0f * f5);
        Paint paint3 = this.D0;
        paint3.setAlpha(i);
        canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint3);
        if (this.b1) {
            f6 = 2.5f;
        } else {
            f6 = 10.0f;
        }
        rectF.inset(pm.M(f6), pm.M(2.0f));
        boolean z = this.b1;
        Paint paint4 = this.E0;
        if (z) {
            canvas.drawRoundRect(rectF, pm.M(3.0f), pm.M(3.0f), paint4);
        } else {
            canvas.drawRect(rectF, paint4);
        }
        float M = pm.M(2.0f);
        float M2 = pm.M(10.0f);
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
        float z2 = of4.z(pm.M(f7), M, 2.0f, f3);
        float f11 = f + f2;
        float f12 = (f11 - M2) / 2.0f;
        if (this.b1) {
            f8 = 2.0f;
        } else {
            f8 = 10.0f;
        }
        float f13 = (f11 + M2) / 2.0f;
        rectF.set(z2, f12, os2.B(pm.M(f8), M, 2.0f, f3), f13);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, pm.M(1.0f), pm.M(1.0f), paint2);
            if (paint != null && !this.b1) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, pm.M(1.0f), pm.M(1.0f), paint5);
            }
        }
        if (this.b1) {
            f9 = 2.5f;
        } else {
            f9 = 10.0f;
        }
        float x = vp1.x(pm.M(f9), M, 2.0f, f4);
        if (this.b1) {
            f10 = 2.5f;
        }
        rectF.set(x, f12, of4.y(pm.M(f10), M, 2.0f, f4), f13);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, pm.M(1.0f), pm.M(1.0f), paint2);
            if (paint != null) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, pm.M(1.0f), pm.M(1.0f), paint5);
            }
        }
        canvas.restore();
    }

    public final void g(Canvas canvas, mze mzeVar, int i, int i2, float f, int i3, float f2, Paint paint) {
        bze bzeVar;
        int i4;
        bze bzeVar2;
        float f3;
        float f4;
        float f5;
        boolean z;
        float f6;
        int i5;
        float d;
        float f7;
        Bitmap bitmap;
        mze mzeVar2 = mzeVar;
        int i6 = mzeVar2.f;
        if (i6 != 0) {
            float a = this.z1.a();
            float f8 = i6;
            float f9 = f8 * a;
            int min = Math.min(mzeVar2.d.size(), i2);
            if (a > 1.0f) {
                if (mzeVar2.k == null && !mzeVar2.l && mzeVar2.i != null && mzeVar2.f > 0 && mzeVar2.b > 0) {
                    mzeVar2.k = new bze(mzeVar2.q, mzeVar2.i, 0L, mzeVar2.f, mzeVar2.g, mzeVar2.h);
                }
                bzeVar = mzeVar2.k;
            } else {
                bzeVar = null;
            }
            int i7 = (int) this.z1.e;
            if (bzeVar != null) {
                long j = mzeVar2.j;
                if (j == -1) {
                    j = 0;
                }
                float f10 = ((float) mzeVar2.b) / i7;
                i4 = i7;
                if (bzeVar.l != j || bzeVar.m != f10) {
                    bzeVar.a();
                    bzeVar.l = j;
                    bzeVar.m = f10;
                }
            } else {
                i4 = i7;
                if (a <= 1.0f && (bzeVar2 = mzeVar2.k) != null) {
                    bzeVar2.g();
                    mzeVar2.k = null;
                }
            }
            int i8 = -1;
            float f11 = Float.MAX_VALUE;
            int i9 = 0;
            int i10 = i;
            float f12 = f;
            while (i10 < min) {
                lze lzeVar = (lze) mzeVar2.d.get(i10);
                if (lzeVar.a != null && f12 < this.H1) {
                    float f13 = f12 + f9;
                    if (f13 > 0.0f) {
                        f3 = f8;
                        paint.setAlpha((int) (lzeVar.b.f(false, 1.0f) * 255.0f));
                        float height = i3 - ((int) ((lzeVar.a.getHeight() - f2) / 2.0f));
                        if (a <= 1.0f) {
                            canvas.drawBitmap(lzeVar.a, f12, height, paint);
                            f5 = a;
                            f4 = f9;
                            i10++;
                            f12 += f4;
                            mzeVar2 = mzeVar;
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
                                if (bzeVar == null) {
                                    d = 0.0f;
                                } else {
                                    d = bzeVar.d(min3);
                                }
                                if (d < 1.0f) {
                                    paint.setAlpha(alpha);
                                    f7 = d;
                                    canvas.drawBitmap(lzeVar.a, max, height, paint);
                                } else {
                                    f7 = d;
                                }
                                if (f7 > 0.0f) {
                                    paint.setAlpha((int) (alpha * f7));
                                    aze azeVar = (aze) bzeVar.g.get(min3);
                                    if (azeVar == null) {
                                        bitmap = null;
                                    } else {
                                        bitmap = azeVar.a;
                                    }
                                    canvas.drawBitmap(bitmap, max, height, paint);
                                } else if (bzeVar != null && this.z1.d && bzeVar.h(min3)) {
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
                            mzeVar2 = mzeVar;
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
                mzeVar2 = mzeVar;
                f8 = f3;
                a = f5;
                f9 = f4;
                min = min;
            }
            if (bzeVar != null) {
                bzeVar.i = Math.max(bzeVar.i, (i9 / 2) + i9);
                if (i8 >= 0) {
                    bzeVar.f(i8);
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
            f = getVideoHeight() + pm.M(4.0f);
        } else {
            f = 0.0f;
        }
        float f5 = f3 + f;
        if (this.s.isEmpty()) {
            collageHeight = 0.0f;
        } else {
            collageHeight = getCollageHeight() + pm.M(4.0f);
        }
        float f6 = f5 + collageHeight;
        if (this.I) {
            f2 = getRoundHeight() + pm.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        float f7 = f6 + f2;
        if (this.R) {
            f4 = pm.M(4.0f) + getAudioHeight();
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
        return pm.Y1(this.m0.c, pm.M(28.0f) + this.L1 + this.L1, getContentHeight());
    }

    public final float h(int i) {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float f = this.G1;
        float f2 = (this.C1 - ((float) this.f)) / ((float) min);
        dze dzeVar = this.z1;
        float g = vp1.g(dzeVar.f, dzeVar.c.c, dzeVar.a() * f2, f, this.K1 + this.J1);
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
            return pm.O(5.0f) + g;
        }
        return g - pm.O(5.0f);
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
        dze dzeVar = this.z1;
        if (dzeVar.d) {
            if (this.r1) {
                i = 0;
            } else {
                i = this.l1;
            }
            if (q(i)) {
                dzeVar.b((this.C1 - ((float) this.f)) / ((float) Math.min(getBaseDuration(), getMaxScrollDuration())));
            }
        }
    }

    public final void k(ViewGroup viewGroup, wue wueVar, nn0 nn0Var, beb bebVar) {
        int i;
        int i2 = this.p1;
        try {
            if (i2 == 2 && this.R) {
                kqa kqaVar = new kqa(getContext(), 0);
                kqaVar.b = 0.0f;
                kqaVar.c = 1.5f;
                kqaVar.c(this.c0);
                kqaVar.h = new yjf(this) {
                    public final oze b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        oze ozeVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                ozeVar.h.i = f.floatValue();
                                hze hzeVar = ozeVar.a;
                                if (hzeVar != null) {
                                    hzeVar.N(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                ozeVar.getClass();
                                ozeVar.c0 = f.floatValue();
                                hze hzeVar2 = ozeVar.a;
                                if (hzeVar2 != null) {
                                    hzeVar2.q(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                ozeVar.getClass();
                                ozeVar.P = f.floatValue();
                                hze hzeVar3 = ozeVar.a;
                                if (hzeVar3 != null) {
                                    hzeVar3.i(f.floatValue());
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
                float min2 = Math.min((i3 - i4) - i5, ((((pm.V1(this.a0, 1.0f, this.j0.c) * ((float) this.V)) + ((float) (this.U - this.f))) / ((float) min)) * this.G1) + i4 + i5);
                wx5 I = wx5.I(viewGroup, wueVar, this);
                I.q(kqaVar);
                I.o(true);
                I.b(2131232123, rf6.M0(2131744138, null), new fze(this, (byte) 2), false);
                I.Y(5);
                I.l0 = true;
                I.d0((-(this.H1 - min2)) + pm.M(18.0f), this.J0.top);
                I.c0();
                I.U(nn0Var, -bebVar.getX(), -bebVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 1 && this.I) {
                kqa kqaVar2 = new kqa(getContext(), 0);
                kqaVar2.b = 0.0f;
                kqaVar2.c = 1.5f;
                kqaVar2.c(this.P);
                kqaVar2.h = new yjf(this) {
                    public final oze b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        oze ozeVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                ozeVar.h.i = f.floatValue();
                                hze hzeVar = ozeVar.a;
                                if (hzeVar != null) {
                                    hzeVar.N(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                ozeVar.getClass();
                                ozeVar.c0 = f.floatValue();
                                hze hzeVar2 = ozeVar.a;
                                if (hzeVar2 != null) {
                                    hzeVar2.q(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                ozeVar.getClass();
                                ozeVar.P = f.floatValue();
                                hze hzeVar3 = ozeVar.a;
                                if (hzeVar3 != null) {
                                    hzeVar3.i(f.floatValue());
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
                float min4 = Math.min((i6 - i7) - i8, ((((pm.V1(this.O, 1.0f, this.h0.c) * ((float) this.L)) + ((float) (this.M - this.f))) / ((float) min3)) * this.G1) + i7 + i8);
                wx5 I2 = wx5.I(viewGroup, wueVar, this);
                I2.q(kqaVar2);
                I2.o(true);
                I2.b(2131232123, rf6.M0(2131743901, null), new fze(this, (byte) 3), false);
                I2.Y(5);
                I2.l0 = true;
                I2.d0((-(this.H1 - min4)) + pm.M(18.0f), this.B0.top);
                I2.c0();
                I2.U(nn0Var, -bebVar.getX(), -bebVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 0 && this.h != null) {
                kqa kqaVar3 = new kqa(getContext(), 0);
                kqaVar3.b = 0.0f;
                kqaVar3.c = 1.5f;
                kqaVar3.c(this.h.i);
                kqaVar3.h = new yjf(this) {
                    public final oze b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        oze ozeVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                ozeVar.h.i = f.floatValue();
                                hze hzeVar = ozeVar.a;
                                if (hzeVar != null) {
                                    hzeVar.N(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                ozeVar.getClass();
                                ozeVar.c0 = f.floatValue();
                                hze hzeVar2 = ozeVar.a;
                                if (hzeVar2 != null) {
                                    hzeVar2.q(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                ozeVar.getClass();
                                ozeVar.P = f.floatValue();
                                hze hzeVar3 = ozeVar.a;
                                if (hzeVar3 != null) {
                                    hzeVar3.i(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                wx5 I3 = wx5.I(viewGroup, wueVar, this);
                I3.q(kqaVar3);
                I3.Y(5);
                I3.l0 = true;
                I3.d0(pm.M(18.0f), this.x0.top);
                I3.c0();
                I3.U(nn0Var, -bebVar.getX(), -bebVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 3 && (i = this.q1) >= 0) {
                ArrayList arrayList = this.s;
                if (i < arrayList.size()) {
                    ize izeVar = (ize) arrayList.get(this.q1);
                    kqa kqaVar4 = new kqa(getContext(), 0);
                    kqaVar4.b = 0.0f;
                    kqaVar4.c = 1.5f;
                    kqaVar4.c(izeVar.i);
                    kqaVar4.h = new li9(this, izeVar, (byte) 26);
                    wx5 I4 = wx5.I(viewGroup, wueVar, this);
                    I4.q(kqaVar4);
                    I4.Y(5);
                    I4.l0 = true;
                    I4.d0(pm.M(18.0f), izeVar.j.top);
                    I4.c0();
                    I4.U(nn0Var, -bebVar.getX(), -bebVar.getY());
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
        ize izeVar = this.h;
        if (izeVar == null && !this.I) {
            long j7 = this.U;
            long k3 = Utilities.k(j7 + f, 0L, -(this.V - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.U = k3;
            float f5 = (float) (k3 - j7);
            this.W = Utilities.i(this.W - (f5 / ((float) this.V)), 1.0f, 0.0f);
            this.a0 = Utilities.i(this.a0 - (f5 / ((float) this.V)), 1.0f, 0.0f);
            hze hzeVar = this.a;
            if (hzeVar != null) {
                hzeVar.f0(this.W);
                this.a.d0(this.a0);
            }
        } else if (this.T) {
            if (izeVar != null) {
                float f6 = izeVar.g;
                long j8 = izeVar.e;
                f2 = ((float) j8) * f6;
                float f7 = izeVar.h;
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
                hze hzeVar2 = this.a;
                if (hzeVar2 != null) {
                    hzeVar2.f0(this.W);
                    this.a.d0(this.a0);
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
                hze hzeVar3 = this.a;
                if (hzeVar3 != null) {
                    hzeVar3.f0(this.W);
                    this.a.d0(this.a0);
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
        hze hzeVar4 = this.a;
        if (hzeVar4 != null) {
            hzeVar4.w0(this.U + (this.W * ((float) this.V)));
        }
        if (!this.s1) {
            hze hzeVar5 = this.a;
            if (hzeVar5 != null) {
                hzeVar5.G(true);
                ize izeVar2 = this.h;
                if (izeVar2 != null) {
                    long j20 = this.U + (this.W * ((float) this.V));
                    float f17 = izeVar2.h;
                    float f18 = (float) izeVar2.e;
                    k2 = Utilities.k(j20, f17 * f18, izeVar2.g * f18);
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
                hze hzeVar6 = this.a;
                this.e = k2;
                hzeVar6.u(k2, false);
                return;
            } else if (!this.x1) {
                return;
            }
        }
        ize izeVar3 = this.h;
        if (izeVar3 != null) {
            long j22 = this.U + (this.W * ((float) this.V));
            float f22 = izeVar3.h;
            float f23 = (float) izeVar3.e;
            k = Utilities.k(j22, f22 * f23, izeVar3.g * f23);
            this.e = k;
        } else if (this.I && izeVar3 != null) {
            long j23 = this.U + (this.W * ((float) this.V));
            float f24 = this.O;
            float f25 = (float) izeVar3.e;
            k = Utilities.k(j23, f24 * f25, this.N * f25);
            this.e = k;
        } else {
            float f26 = this.W;
            k = Utilities.k(f26 * ((float) j5), this.V, 0L);
            this.e = k;
        }
        hze hzeVar7 = this.a;
        if (hzeVar7 != null) {
            hzeVar7.u(k, false);
        }
    }

    public final void o(ize izeVar, float f) {
        long j;
        long k;
        long j2;
        long k2;
        long j3;
        long j4;
        long j5;
        long j6;
        if (izeVar != null) {
            ize izeVar2 = this.w;
            if (izeVar2 != izeVar && izeVar2 != null) {
                if (this.n == this.s.indexOf(izeVar)) {
                    ize izeVar3 = this.w;
                    float f2 = (float) izeVar3.e;
                    float f3 = izeVar.h;
                    float f4 = (float) izeVar.e;
                    float f5 = izeVar.g;
                    long j7 = (f2 * 0.0f) - (f5 * f4);
                    float min = Math.min(f3 - f5, ((izeVar3.h - izeVar3.g) * f2) / f4);
                    long j8 = izeVar.f;
                    long j9 = f;
                    long j10 = j8 + j9;
                    if (j10 > (f2 * 1.0f) - (f3 * f4)) {
                        ize izeVar4 = this.w;
                        float i = Utilities.i((((izeVar4.h * ((float) izeVar4.e)) - ((float) j8)) - ((float) j9)) / ((float) izeVar.e), 1.0f, min);
                        izeVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        izeVar.g = i2;
                        ize izeVar5 = this.w;
                        float f6 = izeVar5.h;
                        float f7 = (float) izeVar5.e;
                        float f8 = izeVar.h;
                        float f9 = (float) izeVar.e;
                        long j11 = (f6 * f7) - (f8 * f9);
                        long j12 = (izeVar5.g * f7) - (i2 * f9);
                        if (j11 < j12) {
                            j6 = j12;
                            j5 = j11;
                        } else {
                            j5 = j12;
                            j6 = j11;
                        }
                        izeVar.f = Utilities.k(izeVar.f + j9, j6, j5);
                        hze hzeVar = this.a;
                        if (hzeVar != null) {
                            hzeVar.c0(izeVar.g, izeVar.a);
                            this.a.i0(izeVar.h, izeVar.a);
                        }
                    } else if (j10 < j7) {
                        ize izeVar6 = this.w;
                        float i3 = Utilities.i((((izeVar6.g * ((float) izeVar6.e)) - ((float) j8)) - ((float) j9)) / ((float) izeVar.e), 1.0f - min, 0.0f);
                        izeVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        izeVar.h = i4;
                        ize izeVar7 = this.w;
                        float f10 = izeVar7.h;
                        float f11 = (float) izeVar7.e;
                        float f12 = (float) izeVar.e;
                        long j13 = (f10 * f11) - (i4 * f12);
                        long j14 = (izeVar7.g * f11) - (izeVar.g * f12);
                        if (j13 < j14) {
                            j4 = j14;
                            j3 = j13;
                        } else {
                            j3 = j14;
                            j4 = j13;
                        }
                        izeVar.f = Utilities.k(izeVar.f + j9, j4, j3);
                        hze hzeVar2 = this.a;
                        if (hzeVar2 != null) {
                            hzeVar2.c0(izeVar.g, izeVar.a);
                            this.a.i0(izeVar.h, izeVar.a);
                        }
                    } else {
                        izeVar.f = j10;
                    }
                } else {
                    long j15 = izeVar.f + f;
                    float f13 = (float) izeVar.e;
                    izeVar.f = Utilities.k(j15, ((float) getBaseDuration()) - (izeVar.h * f13), (-izeVar.g) * f13);
                }
            }
            invalidate();
            hze hzeVar3 = this.a;
            if (hzeVar3 != null) {
                hzeVar3.u0(izeVar.a, izeVar.f);
            }
            if (!this.s1) {
                hze hzeVar4 = this.a;
                if (hzeVar4 != null) {
                    hzeVar4.G(true);
                    ize izeVar8 = this.w;
                    if (izeVar8 != izeVar && izeVar8 != null) {
                        long j16 = izeVar.f + (izeVar.g * ((float) izeVar.e));
                        float f14 = izeVar8.h;
                        float f15 = (float) izeVar8.e;
                        k2 = Utilities.k(j16, f14 * f15, izeVar8.g * f15);
                    } else {
                        float f16 = izeVar.g;
                        k2 = Utilities.k(f16 * ((float) j2), izeVar.e, 0L);
                    }
                    ize izeVar9 = this.w;
                    if (izeVar9 != izeVar && izeVar9 != null && Math.abs(this.e - k2) > 400) {
                        this.g1 = this.e;
                        this.f1.f(true, 1.0f);
                    }
                    hze hzeVar5 = this.a;
                    this.e = k2;
                    hzeVar5.u(k2, false);
                    return;
                } else if (!this.x1) {
                    return;
                }
            }
            ize izeVar10 = this.w;
            if (izeVar10 != izeVar && izeVar10 != null) {
                long j17 = izeVar.f + (izeVar.g * ((float) izeVar.e));
                float f17 = izeVar10.h;
                float f18 = (float) izeVar10.e;
                k = Utilities.k(j17, f17 * f18, izeVar10.g * f18);
                this.e = k;
            } else {
                float f19 = izeVar.g;
                k = Utilities.k(f19 * ((float) j), izeVar.e, 0L);
                this.e = k;
            }
            hze hzeVar6 = this.a;
            if (hzeVar6 != null) {
                hzeVar6.u(k, false);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.P0.setTextSize(pm.M(12.0f));
        this.T0.setTextSize(pm.M(12.0f));
        int M = pm.M(12.0f);
        this.K1 = M;
        int M2 = pm.M(5.0f);
        this.L1 = M2;
        setPadding(M, M2, pm.M(12.0f), pm.M(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.H1 = size;
        int M3 = pm.M(388.0f);
        this.I1 = M3;
        setMeasuredDimension(size, M3);
        int M4 = pm.M(10.0f);
        this.J1 = M4;
        this.G1 = (this.H1 - (M4 << 1)) - (this.K1 << 1);
        ize izeVar = this.h;
        if (izeVar != null && izeVar.d != null && izeVar.c == null) {
            izeVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                ize izeVar2 = (ize) obj;
                if (izeVar2.d != null && izeVar2.c == null) {
                    izeVar2.a(false);
                    izeVar2.b();
                }
            }
        }
        if (this.S != null && this.e0 == null) {
            v();
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oze.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        ize izeVar = this.h;
        long j = izeVar.e;
        this.f = Utilities.k((((izeVar.h + izeVar.g) / 2.0f) * ((float) j)) - (((float) min) / 2.0f), j - min, 0L);
        invalidate();
    }

    public final boolean q(int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oze.q(int):boolean");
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
        ize izeVar;
        ize izeVar2 = this.h;
        ArrayList arrayList = this.s;
        if (izeVar2 != null || this.R || !arrayList.isEmpty()) {
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            dze dzeVar = this.z1;
            float a = ((((f - this.K1) - this.J1) / this.G1) - (dzeVar.f * dzeVar.c.c)) / dzeVar.a();
            ize izeVar3 = this.w;
            if (izeVar3 != null) {
                j = (izeVar3.g * ((float) izeVar3.e)) + ((float) izeVar3.f);
            } else {
                j = 0;
            }
            float f2 = a * ((float) min);
            if (izeVar3 == null) {
                if (this.h == null) {
                    j = this.U;
                } else {
                    j = 0;
                }
            }
            long i = Utilities.i((f2 - ((float) j)) + ((float) this.f), (float) getBaseDuration(), 0.0f);
            ize izeVar4 = this.h;
            if (izeVar4 != null) {
                float f3 = ((float) i) / ((float) izeVar4.e);
                if (f3 < izeVar4.g || f3 > izeVar4.h) {
                    return false;
                }
            }
            if (this.w == null || (i >= 0 && i < (izeVar.h - izeVar.g) * ((float) izeVar.e))) {
                if (this.R && izeVar4 == null && arrayList.isEmpty()) {
                    float f4 = ((float) i) / ((float) this.V);
                    if (f4 < this.W || f4 > this.a0) {
                        return false;
                    }
                }
                this.e = i;
                invalidate();
                hze hzeVar = this.a;
                if (hzeVar != null) {
                    hzeVar.u(i, z);
                }
                ys9 ys9Var = this.h1;
                if (ys9Var != null) {
                    pm.r(ys9Var);
                    this.h1 = null;
                }
                if (z) {
                    ys9 ys9Var2 = new ys9(this, i, (byte) 11);
                    this.h1 = ys9Var2;
                    pm.i3(ys9Var2, 150L);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public void setCollage(ArrayList<bbb> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        mze mzeVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            ize izeVar = (ize) arrayList2.get(i);
            if (izeVar != null && (mzeVar = izeVar.c) != null) {
                mzeVar.a();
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
            gze gzeVar = (gze) arrayList3.get(i2);
            if (gzeVar != null) {
                gzeVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.l0.f(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                bbb bbbVar = arrayList.get(i3);
                if (bbbVar.K) {
                    ize izeVar2 = new ize(this);
                    izeVar2.a = i3;
                    izeVar2.b = false;
                    izeVar2.d = bbbVar.L.getAbsolutePath();
                    izeVar2.e = bbbVar.h0;
                    izeVar2.f = bbbVar.X;
                    izeVar2.i = bbbVar.P;
                    izeVar2.g = bbbVar.V;
                    izeVar2.h = bbbVar.W;
                    izeVar2.a(false);
                    izeVar2.b();
                    arrayList2.add(izeVar2);
                }
            }
        }
        w();
        this.n = 0;
    }

    public void setDelegate(hze hzeVar) {
        this.a = hzeVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oze.setProgress(long):void");
    }

    public void setRoundNull(boolean z) {
        t(null, 0L, 0L, 0.0f, 0.0f, 0.0f, z);
    }

    public void setTimeHintContainer(ViewGroup viewGroup) {
        this.B1.h(viewGroup);
    }

    public void setVideoLeft(float f) {
        ize izeVar = this.h;
        if (izeVar == null) {
            return;
        }
        izeVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        ize izeVar = this.h;
        if (izeVar == null) {
            return;
        }
        izeVar.h = f;
        invalidate();
    }

    public final void t(String str, long j, long j2, float f, float f2, float f3, boolean z) {
        boolean z2;
        long j3;
        boolean z3;
        boolean z4;
        ize izeVar;
        long maxScrollDuration;
        if (TextUtils.equals(this.J, str)) {
            return;
        }
        mze mzeVar = this.Q;
        Long l = null;
        if (mzeVar != null) {
            mzeVar.a();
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
            if (getMeasuredWidth() > 0 && this.Q == null && ((izeVar = this.h) == null || izeVar.e >= 1)) {
                String str2 = this.J;
                int i = this.H1;
                int i2 = this.K1;
                int i3 = (i - i2) - i2;
                int M = pm.M(38.0f);
                long j5 = this.L;
                if (j5 > 2) {
                    l = Long.valueOf(j5);
                }
                ize izeVar2 = this.h;
                if (izeVar2 != null) {
                    maxScrollDuration = izeVar2.e;
                } else {
                    maxScrollDuration = getMaxScrollDuration();
                }
                j3 = j4;
                z2 = false;
                z3 = true;
                this.Q = new mze(this, false, str2, i3, M, l, maxScrollDuration, -1L, -1L, new fze(this, (byte) 1));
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
        ize izeVar = this.h;
        if (izeVar == null) {
            str2 = null;
        } else {
            str2 = izeVar.d;
        }
        if (TextUtils.equals(str2, str)) {
            return;
        }
        ize izeVar2 = this.h;
        if (izeVar2 != null) {
            mze mzeVar = izeVar2.c;
            if (mzeVar != null) {
                mzeVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            ize izeVar3 = new ize(this);
            this.h = izeVar3;
            izeVar3.b = z;
            izeVar3.d = str;
            izeVar3.e = j;
            izeVar3.i = f;
            izeVar3.a(false);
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
                this.e0 = new gze(this, this.S, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.b0 = false;
                this.k0.f(true, 1.0f);
            }
        }
    }

    public final void w() {
        ize izeVar;
        mx9 mx9Var = new mx9((byte) 25);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, mx9Var);
        if (arrayList.isEmpty()) {
            izeVar = null;
        } else {
            izeVar = (ize) arrayList.get(0);
        }
        this.w = izeVar;
        if (izeVar != null) {
            long j = izeVar.f;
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
            dze dzeVar = this.z1;
            dzeVar.g((this.C1 - ((float) this.f)) / f, Math.round(Utilities.i(f / 2500.0f, 12.0f, 2.0f)));
            dzeVar.f(this.k1, this.K1 + this.J1, this.G1);
            dzeVar.d(this.D1, false);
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
        dze dzeVar = this.z1;
        if ((!dzeVar.d && !this.s1) || !q(i)) {
            this.B1.b();
            return;
        }
        float h = h(i);
        float contentHeight = ((this.I1 - getContentHeight()) + this.L1) - pm.O(4.0f);
        long j3 = this.D1;
        long j4 = -1;
        if (dzeVar.d) {
            if (i != 2 && i != 3) {
                if (i != 6 && i != 7) {
                    if (i != 10 && i != 11) {
                        if ((i == 13 || i == 14) && (i2 = this.o1) >= 0) {
                            ArrayList arrayList = this.s;
                            if (i2 < arrayList.size()) {
                                ize izeVar = (ize) arrayList.get(this.o1);
                                f = izeVar.h - izeVar.g;
                                j = izeVar.e;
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
                ize izeVar2 = this.h;
                if (izeVar2 != null) {
                    f = izeVar2.h - izeVar2.g;
                    j = izeVar2.e;
                    j4 = f * ((float) j);
                }
            }
        }
        this.B1.i(h, contentHeight, j3, j4);
    }
}
