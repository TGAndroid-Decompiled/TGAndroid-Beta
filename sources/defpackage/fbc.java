package defpackage;

import android.content.Context;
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
public final class fbc extends View {
    private final Path A0;
    public int A1;
    public final RectF B0;
    public int B1;
    private final Path C0;
    public int C1;
    public final Paint D0;
    public int D1;
    public final Paint E0;
    public final Paint F0;
    public final Paint G0;
    private final Path H;
    public final Paint H0;
    public boolean I;
    public final TextPaint I0;
    public String J;
    public final RectF J0;
    public boolean K;
    private final Path K0;
    public long L;
    public final Paint L0;
    public long M;
    public final ebc M0;
    public float N;
    public final Paint N0;
    public float O;
    public final Drawable O0;
    public float P;
    public final TextPaint P0;
    public dbc Q;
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
    public zac a;
    public float a0;
    public final tba a1;
    public Runnable b;
    public boolean b0;
    public boolean b1;
    public int c;
    public float c0;
    public final keb c1;
    public Runnable d;
    public boolean d0;
    public long d1;
    public long e;
    public yac e0;
    public long e1;
    public long f;
    public int f0;
    public final hn f1;
    public final hn g0;
    public long g1;
    public abc h;
    public final hn h0;
    public hw9 h1;
    public final hn i0;
    public long i1;
    public final hn j0;
    public long j1;
    public final hn k0;
    public float k1;
    public final hn l0;
    public int l1;
    public final hn m0;
    public int m1;
    public int n;
    public boolean n0;
    public int n1;
    public final tn0 o0;
    public int o1;
    public final xn0 p0;
    public boolean p1;
    public final xn0 q0;
    public boolean q1;
    public final ArrayList r;
    public final xn0 r0;
    public float r1;
    public final ArrayList s;
    public final RectF s0;
    public boolean s1;
    private final Path t0;
    public VelocityTracker t1;
    public final y2c u0;
    public boolean u1;
    public final Drawable v0;
    public boolean v1;
    public abc w;
    public final ebc w0;
    public int w1;
    public final Paint x;
    public final RectF x0;
    public final float[] x1;
    private final Path y;
    public final Paint y0;
    public int y1;
    private final Path z0;
    public int z1;

    public fbc(Context context, ViewGroup viewGroup, etb etbVar, f6c f6cVar, tn0 tn0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.H = new Path();
        this.f0 = 1;
        i83 i83Var = i83.h;
        this.g0 = new hn(this, 0L, 360L, i83Var);
        this.h0 = new hn(360L, this, i83Var);
        this.i0 = new hn(this, 0L, 360L, i83Var);
        this.j0 = new hn(360L, this, i83Var);
        this.k0 = new hn(this, 0L, 360L, i83Var);
        this.l0 = new hn(this, 0L, 360L, i83Var);
        this.m0 = new hn(this, 0L, 320L, i83Var);
        this.n0 = true;
        this.s0 = new RectF();
        this.t0 = new Path();
        this.w0 = new ebc();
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
        this.M0 = new ebc();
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
        this.a1 = new tba(getContext(), null);
        this.d1 = -1L;
        this.e1 = -1L;
        this.f1 = new hn(0.0f, this, 0L, 340L, i83Var);
        this.g1 = -1L;
        this.l1 = -1;
        this.m1 = -1;
        this.n1 = -1;
        this.o1 = -1;
        this.r1 = 1.0f;
        this.u1 = true;
        this.v1 = false;
        this.x1 = new float[8];
        paint7.setColor(Integer.MAX_VALUE);
        textPaint2.setTextSize(cm.M(12.0f));
        textPaint2.setTypeface(cm.o());
        textPaint2.setColor(-1);
        textPaint3.setTextSize(cm.M(12.0f));
        textPaint3.setColor(-1);
        paint6.setColor(1090519039);
        paint8.setShader(linearGradient);
        paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        paint.setShadowLayer(cm.M(1.0f), 0.0f, cm.M(1.0f), 436207616);
        textPaint.setTextSize(cm.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(cm.M(2.0f), 0.0f, cm.M(2.0f), 1073741824);
        textPaint.setTypeface(cm.o());
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-16777216);
        paint5.setColor(-1);
        paint4.setColor(637534208);
        this.u0 = new y2c(on6.M0(2131743977, null), 12.0f, cm.o());
        Drawable mutate = getContext().getResources().getDrawable(2131232819).mutate();
        this.v0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231196).mutate();
        this.O0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0 = tn0Var;
        this.p0 = new xn0(tn0Var, this, 0, false);
        this.q0 = new xn0(tn0Var, this, 3, false);
        this.r0 = new xn0(tn0Var, this, 4, false);
        this.c1 = new keb(this, viewGroup, f6cVar, tn0Var, etbVar, (byte) 7);
    }

    private float getAudioHeight() {
        return cm.X1(this.j0.d(this.T), cm.M(28.0f), cm.M(38.0f));
    }

    public long getBaseDuration() {
        abc abcVar = this.h;
        if (abcVar != null) {
            return Math.max(1L, abcVar.e);
        }
        abc abcVar2 = this.w;
        if (abcVar2 != null) {
            return Math.max(1L, abcVar2.e);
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
                f += cm.M(4.0f);
            }
            f += cm.X1(((abc) arrayList.get(i)).k.c, cm.M(28.0f), cm.M(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (!this.I) {
            return 0.0f;
        }
        return cm.X1(this.h0.d(this.K), cm.M(28.0f), cm.M(38.0f));
    }

    private float getVideoHeight() {
        abc abcVar = this.h;
        if (abcVar == null) {
            return 0.0f;
        }
        return cm.X1(abcVar.k.c, cm.M(28.0f), cm.M(38.0f));
    }

    public final int b(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fbc.b(android.view.MotionEvent):int");
    }

    public final void c(float f, float f2, float f3, long j, Canvas canvas) {
        long j2;
        float f4;
        if (this.b1) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = (float) Utilities.k(j, getBaseDuration(), 0L);
        abc abcVar = this.w;
        if (abcVar != null) {
            f4 = (abcVar.g * ((float) abcVar.e)) + ((float) abcVar.f);
        } else {
            if (this.h == null) {
                j2 = this.U;
            } else {
                j2 = 0;
            }
            f4 = (float) j2;
        }
        float f5 = (this.y1 * (((k + f4) - ((float) this.f)) / ((float) min))) + this.C1 + this.B1;
        float f6 = (1.0f - f3) * (((f2 - f) / 2.0f) / 2.0f);
        float f7 = f + f6;
        float f8 = f2 - f6;
        Paint paint = this.G0;
        paint.setAlpha((int) (38.0f * f3));
        Paint paint2 = this.H0;
        paint2.setAlpha((int) (f3 * 255.0f));
        RectF rectF = cm.P;
        rectF.set(f5 - cm.O(1.5f), f7, cm.O(1.5f) + f5, f8);
        rectF.inset(-cm.O(0.66f), -cm.O(0.66f));
        canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint);
        rectF.set(f5 - cm.O(1.5f), f7, cm.O(1.5f) + f5, f8);
        canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint2);
    }

    @Override
    public final void computeScroll() {
        tba tbaVar = this.a1;
        if (tbaVar.b()) {
            int i = tbaVar.j;
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            if (this.u1) {
                this.f = Math.max(0.0f, (((i - this.C1) - this.B1) / this.y1) * ((float) min));
            } else if (!this.T) {
                tbaVar.a();
                return;
            } else {
                int i2 = this.C1;
                int i3 = this.B1;
                float f = this.y1;
                float f2 = (float) min;
                h(((((i - i2) - i3) / f) * f2) - ((((this.w1 - i2) - i3) / f) * f2));
            }
            invalidate();
            this.w1 = i;
        } else if (this.v1) {
            this.v1 = false;
            zac zacVar = this.a;
            if (zacVar != null) {
                zacVar.Q(false);
            }
        }
    }

    public final void d(Canvas canvas, Paint paint, float f, float f2, float f3, float f4, float f5) {
        float f6;
        Paint paint2;
        float f7;
        float f8;
        float f9;
        if (f5 <= 0.0f) {
            return;
        }
        RectF rectF = cm.P;
        float f10 = 10.0f;
        rectF.set(f3 - cm.M(10.0f), f, cm.M(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.z1, this.A1, 255, 31);
        int i = (int) (255.0f * f5);
        Paint paint3 = this.D0;
        paint3.setAlpha(i);
        canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint3);
        if (this.b1) {
            f6 = 2.5f;
        } else {
            f6 = 10.0f;
        }
        rectF.inset(cm.M(f6), cm.M(2.0f));
        boolean z = this.b1;
        Paint paint4 = this.E0;
        if (z) {
            canvas.drawRoundRect(rectF, cm.M(3.0f), cm.M(3.0f), paint4);
        } else {
            canvas.drawRect(rectF, paint4);
        }
        float M = cm.M(2.0f);
        float M2 = cm.M(10.0f);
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
        float y = nk4.y(cm.M(f7), M, 2.0f, f3);
        float f11 = f + f2;
        float f12 = (f11 - M2) / 2.0f;
        if (this.b1) {
            f8 = 2.0f;
        } else {
            f8 = 10.0f;
        }
        float f13 = (f11 + M2) / 2.0f;
        rectF.set(y, f12, xv2.B(cm.M(f8), M, 2.0f, f3), f13);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, cm.M(1.0f), cm.M(1.0f), paint2);
            if (paint != null && !this.b1) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, cm.M(1.0f), cm.M(1.0f), paint5);
            }
        }
        if (this.b1) {
            f9 = 2.5f;
        } else {
            f9 = 10.0f;
        }
        float x = fr1.x(cm.M(f9), M, 2.0f, f4);
        if (this.b1) {
            f10 = 2.5f;
        }
        rectF.set(x, f12, nk4.x(cm.M(f10), M, 2.0f, f4), f13);
        if (!this.b1) {
            canvas.drawRoundRect(rectF, cm.M(1.0f), cm.M(1.0f), paint2);
            if (paint != null) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, cm.M(1.0f), cm.M(1.0f), paint5);
            }
        }
        canvas.restore();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fbc.dispatchDraw(android.graphics.Canvas):void");
    }

    public final void e(ViewGroup viewGroup, f6c f6cVar, tn0 tn0Var, etb etbVar) {
        int i;
        int i2 = this.n1;
        try {
            if (i2 == 2 && this.R) {
                t4b t4bVar = new t4b(getContext(), 0);
                t4bVar.b = 0.0f;
                t4bVar.c = 1.5f;
                t4bVar.c(this.c0);
                t4bVar.h = new yvc(this) {
                    public final fbc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        fbc fbcVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                fbcVar.getClass();
                                fbcVar.c0 = f.floatValue();
                                zac zacVar = fbcVar.a;
                                if (zacVar != null) {
                                    zacVar.v(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                fbcVar.getClass();
                                fbcVar.P = f.floatValue();
                                zac zacVar2 = fbcVar.a;
                                if (zacVar2 != null) {
                                    zacVar2.p(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                fbcVar.h.i = f.floatValue();
                                zac zacVar3 = fbcVar.a;
                                if (zacVar3 != null) {
                                    zacVar3.W(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                long min = Math.min(getBaseDuration(), getMaxScrollDuration());
                int i3 = this.z1;
                int i4 = this.C1;
                int i5 = this.B1;
                float min2 = Math.min((i3 - i4) - i5, ((((cm.U1(this.a0, 1.0f, this.j0.c) * ((float) this.V)) + ((float) (this.U - this.f))) / ((float) min)) * this.y1) + i4 + i5);
                y56 I = y56.I(viewGroup, f6cVar, this);
                I.q(t4bVar);
                I.o(true);
                I.b(2131232122, on6.M0(2131744244, null), new vac(this, (byte) 1), false);
                I.Y(5);
                I.l0 = true;
                I.d0((-(this.z1 - min2)) + cm.M(18.0f), this.J0.top);
                I.c0();
                I.U(tn0Var, -etbVar.getX(), -etbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 1 && this.I) {
                t4b t4bVar2 = new t4b(getContext(), 0);
                t4bVar2.b = 0.0f;
                t4bVar2.c = 1.5f;
                t4bVar2.c(this.P);
                t4bVar2.h = new yvc(this) {
                    public final fbc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        fbc fbcVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                fbcVar.getClass();
                                fbcVar.c0 = f.floatValue();
                                zac zacVar = fbcVar.a;
                                if (zacVar != null) {
                                    zacVar.v(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                fbcVar.getClass();
                                fbcVar.P = f.floatValue();
                                zac zacVar2 = fbcVar.a;
                                if (zacVar2 != null) {
                                    zacVar2.p(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                fbcVar.h.i = f.floatValue();
                                zac zacVar3 = fbcVar.a;
                                if (zacVar3 != null) {
                                    zacVar3.W(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                long min3 = Math.min(getBaseDuration(), getMaxScrollDuration());
                int i6 = this.z1;
                int i7 = this.C1;
                int i8 = this.B1;
                float min4 = Math.min((i6 - i7) - i8, ((((cm.U1(this.O, 1.0f, this.h0.c) * ((float) this.L)) + ((float) (this.M - this.f))) / ((float) min3)) * this.y1) + i7 + i8);
                y56 I2 = y56.I(viewGroup, f6cVar, this);
                I2.q(t4bVar2);
                I2.o(true);
                I2.b(2131232122, on6.M0(2131744008, null), new vac(this, (byte) 2), false);
                I2.Y(5);
                I2.l0 = true;
                I2.d0((-(this.z1 - min4)) + cm.M(18.0f), this.B0.top);
                I2.c0();
                I2.U(tn0Var, -etbVar.getX(), -etbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 0 && this.h != null) {
                t4b t4bVar3 = new t4b(getContext(), 0);
                t4bVar3.b = 0.0f;
                t4bVar3.c = 1.5f;
                t4bVar3.c(this.h.i);
                t4bVar3.h = new yvc(this) {
                    public final fbc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        fbc fbcVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                fbcVar.getClass();
                                fbcVar.c0 = f.floatValue();
                                zac zacVar = fbcVar.a;
                                if (zacVar != null) {
                                    zacVar.v(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                fbcVar.getClass();
                                fbcVar.P = f.floatValue();
                                zac zacVar2 = fbcVar.a;
                                if (zacVar2 != null) {
                                    zacVar2.p(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                fbcVar.h.i = f.floatValue();
                                zac zacVar3 = fbcVar.a;
                                if (zacVar3 != null) {
                                    zacVar3.W(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                y56 I3 = y56.I(viewGroup, f6cVar, this);
                I3.q(t4bVar3);
                I3.Y(5);
                I3.l0 = true;
                I3.d0(cm.M(18.0f), this.x0.top);
                I3.c0();
                I3.U(tn0Var, -etbVar.getX(), -etbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 3 && (i = this.o1) >= 0) {
                ArrayList arrayList = this.s;
                if (i < arrayList.size()) {
                    abc abcVar = (abc) arrayList.get(this.o1);
                    t4b t4bVar4 = new t4b(getContext(), 0);
                    t4bVar4.b = 0.0f;
                    t4bVar4.c = 1.5f;
                    t4bVar4.c(abcVar.i);
                    t4bVar4.h = new tv9(this, abcVar, (byte) 22);
                    y56 I4 = y56.I(viewGroup, f6cVar, this);
                    I4.q(t4bVar4);
                    I4.Y(5);
                    I4.l0 = true;
                    I4.d0(cm.M(18.0f), abcVar.j.top);
                    I4.c0();
                    I4.U(tn0Var, -etbVar.getX(), -etbVar.getY());
                    performHapticFeedback(0, 1);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final long f() {
        return this.f0 * 59000;
    }

    public final long g() {
        return Math.max(1000.0f, ((float) Math.min(getBaseDuration(), 59000L)) * 0.15f);
    }

    public int getContentHeight() {
        float f;
        float collageHeight;
        float f2;
        float f3 = this.D1;
        float f4 = 0.0f;
        if (this.h != null) {
            f = getVideoHeight() + cm.M(4.0f);
        } else {
            f = 0.0f;
        }
        float f5 = f3 + f;
        if (this.s.isEmpty()) {
            collageHeight = 0.0f;
        } else {
            collageHeight = getCollageHeight() + cm.M(4.0f);
        }
        float f6 = f5 + collageHeight;
        if (this.I) {
            f2 = getRoundHeight() + cm.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        float f7 = f6 + f2;
        if (this.R) {
            f4 = cm.M(4.0f) + getAudioHeight();
        }
        return (int) (f7 + f4 + this.D1);
    }

    public int getMaxCount() {
        return this.f0;
    }

    public long getMaxScrollDuration() {
        if (this.s.isEmpty()) {
            return Math.max(120000L, ((float) f()) * 1.5f);
        }
        return 70000L;
    }

    public int getTimelineHeight() {
        return cm.X1(this.m0.c, cm.M(28.0f) + this.D1 + this.D1, getContentHeight());
    }

    public final void h(float f) {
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
        abc abcVar = this.h;
        if (abcVar == null && !this.I) {
            long j7 = this.U;
            long k3 = Utilities.k(j7 + f, 0L, -(this.V - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.U = k3;
            float f5 = (float) (k3 - j7);
            this.W = Utilities.i(this.W - (f5 / ((float) this.V)), 1.0f, 0.0f);
            this.a0 = Utilities.i(this.a0 - (f5 / ((float) this.V)), 1.0f, 0.0f);
            zac zacVar = this.a;
            if (zacVar != null) {
                zacVar.o0(this.W);
                this.a.i0(this.a0);
            }
        } else if (this.T) {
            if (abcVar != null) {
                float f6 = abcVar.g;
                long j8 = abcVar.e;
                f2 = ((float) j8) * f6;
                float f7 = abcVar.h;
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
                zac zacVar2 = this.a;
                if (zacVar2 != null) {
                    zacVar2.o0(this.W);
                    this.a.i0(this.a0);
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
                zac zacVar3 = this.a;
                if (zacVar3 != null) {
                    zacVar3.o0(this.W);
                    this.a.i0(this.a0);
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
        zac zacVar4 = this.a;
        if (zacVar4 != null) {
            zacVar4.D0(this.U + (this.W * ((float) this.V)));
        }
        if (!this.q1) {
            zac zacVar5 = this.a;
            if (zacVar5 != null) {
                zacVar5.Q(true);
                abc abcVar2 = this.h;
                if (abcVar2 != null) {
                    long j20 = this.U + (this.W * ((float) this.V));
                    float f17 = abcVar2.h;
                    float f18 = (float) abcVar2.e;
                    k2 = Utilities.k(j20, f17 * f18, abcVar2.g * f18);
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
                    this.f1.e(true, 1.0f);
                }
                zac zacVar6 = this.a;
                this.e = k2;
                zacVar6.y(k2, false);
                return;
            } else if (!this.v1) {
                return;
            }
        }
        abc abcVar3 = this.h;
        if (abcVar3 != null) {
            long j22 = this.U + (this.W * ((float) this.V));
            float f22 = abcVar3.h;
            float f23 = (float) abcVar3.e;
            k = Utilities.k(j22, f22 * f23, abcVar3.g * f23);
            this.e = k;
        } else if (this.I && abcVar3 != null) {
            long j23 = this.U + (this.W * ((float) this.V));
            float f24 = this.O;
            float f25 = (float) abcVar3.e;
            k = Utilities.k(j23, f24 * f25, this.N * f25);
            this.e = k;
        } else {
            float f26 = this.W;
            k = Utilities.k(f26 * ((float) j5), this.V, 0L);
            this.e = k;
        }
        zac zacVar7 = this.a;
        if (zacVar7 != null) {
            zacVar7.y(k, false);
        }
    }

    public final void i(abc abcVar, float f) {
        long j;
        long k;
        long j2;
        long k2;
        long j3;
        long j4;
        long j5;
        long j6;
        if (abcVar != null) {
            abc abcVar2 = this.w;
            if (abcVar2 != abcVar && abcVar2 != null) {
                if (this.n == this.s.indexOf(abcVar)) {
                    abc abcVar3 = this.w;
                    float f2 = (float) abcVar3.e;
                    float f3 = abcVar.h;
                    float f4 = (float) abcVar.e;
                    float f5 = abcVar.g;
                    long j7 = (f2 * 0.0f) - (f5 * f4);
                    float min = Math.min(f3 - f5, ((abcVar3.h - abcVar3.g) * f2) / f4);
                    long j8 = abcVar.f;
                    long j9 = f;
                    long j10 = j8 + j9;
                    if (j10 > (f2 * 1.0f) - (f3 * f4)) {
                        abc abcVar4 = this.w;
                        float i = Utilities.i((((abcVar4.h * ((float) abcVar4.e)) - ((float) j8)) - ((float) j9)) / ((float) abcVar.e), 1.0f, min);
                        abcVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        abcVar.g = i2;
                        abc abcVar5 = this.w;
                        float f6 = abcVar5.h;
                        float f7 = (float) abcVar5.e;
                        float f8 = abcVar.h;
                        float f9 = (float) abcVar.e;
                        long j11 = (f6 * f7) - (f8 * f9);
                        long j12 = (abcVar5.g * f7) - (i2 * f9);
                        if (j11 < j12) {
                            j6 = j12;
                            j5 = j11;
                        } else {
                            j5 = j12;
                            j6 = j11;
                        }
                        abcVar.f = Utilities.k(abcVar.f + j9, j6, j5);
                        zac zacVar = this.a;
                        if (zacVar != null) {
                            zacVar.f0(abcVar.g, abcVar.a);
                            this.a.r0(abcVar.h, abcVar.a);
                        }
                    } else if (j10 < j7) {
                        abc abcVar6 = this.w;
                        float i3 = Utilities.i((((abcVar6.g * ((float) abcVar6.e)) - ((float) j8)) - ((float) j9)) / ((float) abcVar.e), 1.0f - min, 0.0f);
                        abcVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        abcVar.h = i4;
                        abc abcVar7 = this.w;
                        float f10 = abcVar7.h;
                        float f11 = (float) abcVar7.e;
                        float f12 = (float) abcVar.e;
                        long j13 = (f10 * f11) - (i4 * f12);
                        long j14 = (abcVar7.g * f11) - (abcVar.g * f12);
                        if (j13 < j14) {
                            j4 = j14;
                            j3 = j13;
                        } else {
                            j3 = j14;
                            j4 = j13;
                        }
                        abcVar.f = Utilities.k(abcVar.f + j9, j4, j3);
                        zac zacVar2 = this.a;
                        if (zacVar2 != null) {
                            zacVar2.f0(abcVar.g, abcVar.a);
                            this.a.r0(abcVar.h, abcVar.a);
                        }
                    } else {
                        abcVar.f = j10;
                    }
                } else {
                    long j15 = abcVar.f + f;
                    float f13 = (float) abcVar.e;
                    abcVar.f = Utilities.k(j15, ((float) getBaseDuration()) - (abcVar.h * f13), (-abcVar.g) * f13);
                }
            }
            invalidate();
            zac zacVar3 = this.a;
            if (zacVar3 != null) {
                zacVar3.B0(abcVar.a, abcVar.f);
            }
            if (!this.q1) {
                zac zacVar4 = this.a;
                if (zacVar4 != null) {
                    zacVar4.Q(true);
                    abc abcVar8 = this.w;
                    if (abcVar8 != abcVar && abcVar8 != null) {
                        long j16 = abcVar.f + (abcVar.g * ((float) abcVar.e));
                        float f14 = abcVar8.h;
                        float f15 = (float) abcVar8.e;
                        k2 = Utilities.k(j16, f14 * f15, abcVar8.g * f15);
                    } else {
                        float f16 = abcVar.g;
                        k2 = Utilities.k(f16 * ((float) j2), abcVar.e, 0L);
                    }
                    abc abcVar9 = this.w;
                    if (abcVar9 != abcVar && abcVar9 != null && Math.abs(this.e - k2) > 400) {
                        this.g1 = this.e;
                        this.f1.e(true, 1.0f);
                    }
                    zac zacVar5 = this.a;
                    this.e = k2;
                    zacVar5.y(k2, false);
                    return;
                } else if (!this.v1) {
                    return;
                }
            }
            abc abcVar10 = this.w;
            if (abcVar10 != abcVar && abcVar10 != null) {
                long j17 = abcVar.f + (abcVar.g * ((float) abcVar.e));
                float f17 = abcVar10.h;
                float f18 = (float) abcVar10.e;
                k = Utilities.k(j17, f17 * f18, abcVar10.g * f18);
                this.e = k;
            } else {
                float f19 = abcVar.g;
                k = Utilities.k(f19 * ((float) j), abcVar.e, 0L);
                this.e = k;
            }
            zac zacVar6 = this.a;
            if (zacVar6 != null) {
                zacVar6.y(k, false);
            }
        }
    }

    public final void j(float f) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long k;
        long j6;
        long k2;
        abc abcVar = this.h;
        if (abcVar == null) {
            long j7 = this.M;
            long k3 = Utilities.k(j7 + f, 0L, -(this.L - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.M = k3;
            float f2 = (float) (k3 - j7);
            this.N = Utilities.i(this.N - (f2 / ((float) this.L)), 1.0f, 0.0f);
            this.O = Utilities.i(this.O - (f2 / ((float) this.L)), 1.0f, 0.0f);
            zac zacVar = this.a;
            if (zacVar != null) {
                zacVar.M(this.N);
                this.a.y0(this.O);
            }
        } else if (this.K) {
            float f3 = abcVar.h;
            float f4 = (float) abcVar.e;
            float f5 = this.O;
            float f6 = (float) this.L;
            long j8 = (f3 * f4) - (f5 * f6);
            float f7 = abcVar.g;
            float f8 = this.N;
            long j9 = (f7 * f4) - (f8 * f6);
            float min = Math.min(f5 - f8, ((f3 - f7) * f4) / f6);
            long j10 = this.M;
            long j11 = f;
            long j12 = j10 + j11;
            if (j12 > j8) {
                abc abcVar2 = this.h;
                float i = Utilities.i((((abcVar2.h * ((float) abcVar2.e)) - ((float) j10)) - ((float) j11)) / ((float) this.L), 1.0f, min);
                this.O = i;
                float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                this.N = i2;
                abc abcVar3 = this.h;
                float f9 = abcVar3.h;
                float f10 = (float) abcVar3.e;
                float f11 = this.O;
                float f12 = (float) this.L;
                long j13 = (f9 * f10) - (f11 * f12);
                long j14 = (abcVar3.g * f10) - (i2 * f12);
                if (j13 < j14) {
                    j4 = j14;
                    j3 = j13;
                } else {
                    j3 = j14;
                    j4 = j13;
                }
                this.M = Utilities.k(this.M + j11, j4, j3);
                zac zacVar2 = this.a;
                if (zacVar2 != null) {
                    zacVar2.M(this.N);
                    this.a.y0(this.O);
                }
            } else if (j12 < j9) {
                abc abcVar4 = this.h;
                float i3 = Utilities.i((((abcVar4.g * ((float) abcVar4.e)) - ((float) j10)) - ((float) j11)) / ((float) this.L), 1.0f - min, 0.0f);
                this.N = i3;
                float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                this.O = i4;
                abc abcVar5 = this.h;
                float f13 = abcVar5.h;
                float f14 = (float) abcVar5.e;
                float f15 = (float) this.L;
                long j15 = (f13 * f14) - (i4 * f15);
                long j16 = (abcVar5.g * f14) - (this.N * f15);
                if (j15 < j16) {
                    j2 = j16;
                    j = j15;
                } else {
                    j = j16;
                    j2 = j15;
                }
                this.M = Utilities.k(this.M + j11, j2, j);
                zac zacVar3 = this.a;
                if (zacVar3 != null) {
                    zacVar3.M(this.N);
                    this.a.y0(this.O);
                }
            } else {
                this.M = j12;
            }
        } else {
            long j17 = this.M + f;
            float f16 = (float) this.L;
            this.M = Utilities.k(j17, ((float) getBaseDuration()) - (this.O * f16), (-this.N) * f16);
        }
        invalidate();
        zac zacVar4 = this.a;
        if (zacVar4 != null) {
            zacVar4.d0(this.M + (this.N * ((float) this.L)));
        }
        if (!this.q1) {
            zac zacVar5 = this.a;
            if (zacVar5 != null) {
                zacVar5.Q(true);
                abc abcVar6 = this.h;
                if (abcVar6 != null) {
                    long j18 = this.M + (this.N * ((float) this.L));
                    float f17 = abcVar6.h;
                    float f18 = (float) abcVar6.e;
                    k2 = Utilities.k(j18, f17 * f18, abcVar6.g * f18);
                } else {
                    float f19 = this.N;
                    k2 = Utilities.k(f19 * ((float) j6), this.L, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.g1 = this.e;
                    this.f1.e(true, 1.0f);
                }
                zac zacVar6 = this.a;
                this.e = k2;
                zacVar6.y(k2, false);
                return;
            } else if (!this.v1) {
                return;
            }
        }
        abc abcVar7 = this.h;
        if (abcVar7 != null) {
            long j19 = this.M + (this.N * ((float) this.L));
            float f20 = abcVar7.h;
            float f21 = (float) abcVar7.e;
            k = Utilities.k(j19, f20 * f21, abcVar7.g * f21);
            this.e = k;
        } else {
            float f22 = this.N;
            k = Utilities.k(f22 * ((float) j5), this.L, 0L);
            this.e = k;
        }
        zac zacVar7 = this.a;
        if (zacVar7 != null) {
            zacVar7.y(k, false);
        }
    }

    public final void k() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        abc abcVar = this.h;
        long j = abcVar.e;
        this.f = Utilities.k((((abcVar.h + abcVar.g) / 2.0f) * ((float) j)) - (((float) min) / 2.0f), j - min, 0L);
        invalidate();
    }

    public final void l(boolean z) {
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

    public final boolean m(boolean z, float f) {
        long j;
        abc abcVar;
        abc abcVar2 = this.h;
        ArrayList arrayList = this.s;
        if (abcVar2 != null || this.R || !arrayList.isEmpty()) {
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            float f2 = ((f - this.C1) - this.B1) / this.y1;
            abc abcVar3 = this.w;
            if (abcVar3 != null) {
                j = (abcVar3.g * ((float) abcVar3.e)) + ((float) abcVar3.f);
            } else {
                j = 0;
            }
            float f3 = f2 * ((float) min);
            if (abcVar3 == null) {
                if (this.h == null) {
                    j = this.U;
                } else {
                    j = 0;
                }
            }
            long i = Utilities.i((f3 - ((float) j)) + ((float) this.f), (float) getBaseDuration(), 0.0f);
            abc abcVar4 = this.h;
            if (abcVar4 != null) {
                float f4 = ((float) i) / ((float) abcVar4.e);
                if (f4 < abcVar4.g || f4 > abcVar4.h) {
                    return false;
                }
            }
            if (this.w == null || (i >= 0 && i < (abcVar.h - abcVar.g) * ((float) abcVar.e))) {
                if (this.R && abcVar4 == null && arrayList.isEmpty()) {
                    float f5 = ((float) i) / ((float) this.V);
                    if (f5 < this.W || f5 > this.a0) {
                        return false;
                    }
                }
                this.e = i;
                invalidate();
                zac zacVar = this.a;
                if (zacVar != null) {
                    zacVar.y(i, z);
                }
                hw9 hw9Var = this.h1;
                if (hw9Var != null) {
                    cm.r(hw9Var);
                    this.h1 = null;
                }
                if (z) {
                    hw9 hw9Var2 = new hw9(this, i, (byte) 12);
                    this.h1 = hw9Var2;
                    cm.g3(hw9Var2, 150L);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void n(String str, long j, long j2, float f, float f2, float f3, boolean z) {
        boolean z2;
        long j3;
        boolean z3;
        boolean z4;
        abc abcVar;
        long maxScrollDuration;
        if (TextUtils.equals(this.J, str)) {
            return;
        }
        dbc dbcVar = this.Q;
        Long l = null;
        if (dbcVar != null) {
            dbcVar.a();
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
            if (getMeasuredWidth() > 0 && this.Q == null && ((abcVar = this.h) == null || abcVar.e >= 1)) {
                String str2 = this.J;
                int i = this.z1;
                int i2 = this.C1;
                int i3 = (i - i2) - i2;
                int M = cm.M(38.0f);
                long j5 = this.L;
                if (j5 > 2) {
                    l = Long.valueOf(j5);
                }
                abc abcVar2 = this.h;
                if (abcVar2 != null) {
                    maxScrollDuration = abcVar2.e;
                } else {
                    maxScrollDuration = getMaxScrollDuration();
                }
                j3 = j4;
                z2 = false;
                z3 = true;
                this.Q = new dbc(this, false, str2, i3, M, l, maxScrollDuration, -1L, -1L, new vac(this, (byte) 0));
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
            p();
        }
        if (this.R && this.I && this.h == null) {
            this.W = 0.0f;
            this.a0 = Utilities.i(((float) j) / ((float) this.V), 1.0f, 0.0f);
        }
        if (!z) {
            this.h0.f(this.K, z3);
            this.j0.f(this.T, z3);
            this.g0.f(this.I, z3);
        }
        invalidate();
    }

    public final void o(boolean z, String str, long j, float f) {
        String str2;
        abc abcVar = this.h;
        if (abcVar == null) {
            str2 = null;
        } else {
            str2 = abcVar.d;
        }
        if (TextUtils.equals(str2, str)) {
            return;
        }
        abc abcVar2 = this.h;
        if (abcVar2 != null) {
            dbc dbcVar = abcVar2.c;
            if (dbcVar != null) {
                dbcVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            abc abcVar3 = new abc(this);
            this.h = abcVar3;
            abcVar3.b = z;
            abcVar3.d = str;
            abcVar3.e = j;
            abcVar3.i = f;
            abcVar3.a(false);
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

    @Override
    public final void onMeasure(int i, int i2) {
        this.P0.setTextSize(cm.M(12.0f));
        this.T0.setTextSize(cm.M(12.0f));
        int M = cm.M(12.0f);
        this.C1 = M;
        int M2 = cm.M(5.0f);
        this.D1 = M2;
        setPadding(M, M2, cm.M(12.0f), cm.M(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.z1 = size;
        int M3 = cm.M(388.0f);
        this.A1 = M3;
        setMeasuredDimension(size, M3);
        int M4 = cm.M(10.0f);
        this.B1 = M4;
        this.y1 = (this.z1 - (M4 << 1)) - (this.C1 << 1);
        abc abcVar = this.h;
        if (abcVar != null && abcVar.d != null && abcVar.c == null) {
            abcVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                abc abcVar2 = (abc) obj;
                if (abcVar2.d != null && abcVar2.c == null) {
                    abcVar2.a(false);
                    abcVar2.b();
                }
            }
        }
        if (this.S != null && this.e0 == null) {
            p();
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fbc.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        if (getMeasuredWidth() > 0) {
            if (this.e0 == null || this.d0) {
                this.e0 = new yac(this, this.S, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.b0 = false;
                this.k0.e(true, 1.0f);
            }
        }
    }

    public final void q() {
        abc abcVar;
        lfa lfaVar = new lfa((byte) 19);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, lfaVar);
        if (arrayList.isEmpty()) {
            abcVar = null;
        } else {
            abcVar = (abc) arrayList.get(0);
        }
        this.w = abcVar;
        if (abcVar != null) {
            long j = abcVar.f;
        }
    }

    public void setCollage(ArrayList<aqb> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        dbc dbcVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            abc abcVar = (abc) arrayList2.get(i);
            if (abcVar != null && (dbcVar = abcVar.c) != null) {
                dbcVar.a();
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
            yac yacVar = (yac) arrayList3.get(i2);
            if (yacVar != null) {
                yacVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.l0.e(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                aqb aqbVar = arrayList.get(i3);
                if (aqbVar.K) {
                    abc abcVar2 = new abc(this);
                    abcVar2.a = i3;
                    abcVar2.b = false;
                    abcVar2.d = aqbVar.L.getAbsolutePath();
                    abcVar2.e = aqbVar.h0;
                    abcVar2.f = aqbVar.X;
                    abcVar2.i = aqbVar.P;
                    abcVar2.g = aqbVar.V;
                    abcVar2.h = aqbVar.W;
                    abcVar2.a(false);
                    abcVar2.b();
                    arrayList2.add(abcVar2);
                }
            }
        }
        q();
        this.n = 0;
    }

    public void setDelegate(zac zacVar) {
        this.a = zacVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fbc.setProgress(long):void");
    }

    public void setRoundNull(boolean z) {
        n(null, 0L, 0L, 0.0f, 0.0f, 0.0f, z);
    }

    public void setVideoLeft(float f) {
        abc abcVar = this.h;
        if (abcVar == null) {
            return;
        }
        abcVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        abc abcVar = this.h;
        if (abcVar == null) {
            return;
        }
        abcVar.h = f;
        invalidate();
    }
}
