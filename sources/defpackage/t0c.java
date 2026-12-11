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
public final class t0c extends View {
    public final Paint A0;
    public int A1;
    public final Paint B0;
    public final Paint C0;
    public final Paint D0;
    private final Path E;
    public final Paint E0;
    public boolean F;
    public final TextPaint F0;
    public String G;
    public final RectF G0;
    public boolean H;
    private final Path H0;
    public long I;
    public final Paint I0;
    public long J;
    public final s0c J0;
    public float K;
    public final Paint K0;
    public float L;
    public final Drawable L0;
    public float M;
    public final TextPaint M0;
    public r0c N;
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
    public final r2a X0;
    public boolean Y0;
    public final y4b Z0;
    public n0c a;
    public boolean a0;
    public long a1;
    public Runnable b;
    public m0c b0;
    public long b1;
    public int c;
    public int c0;
    public final fn c1;
    public Runnable d;
    public final fn d0;
    public long d1;
    public long e;
    public final fn e0;
    public tya e1;
    public long f;
    public final fn f0;
    public long f1;
    public final fn g0;
    public long g1;
    public o0c h;
    public final fn h0;
    public float h1;
    public final fn i0;
    public int i1;
    public final fn j0;
    public int j1;
    public boolean k0;
    public int k1;
    public final cn0 l0;
    public int l1;
    public final gn0 m0;
    public boolean m1;
    public int n;
    public final gn0 n0;
    public boolean n1;
    public final gn0 o0;
    public float o1;
    public final RectF p0;
    public boolean p1;
    private final Path q0;
    public VelocityTracker q1;
    public final ArrayList r;
    public final ysb r0;
    public boolean r1;
    public final ArrayList s;
    public final Drawable s0;
    public boolean s1;
    public final s0c t0;
    public int t1;
    public final RectF u0;
    public final float[] u1;
    public final Paint v0;
    public int v1;
    public o0c w;
    private final Path w0;
    public int w1;
    public final Paint x;
    private final Path x0;
    public int x1;
    private final Path y;
    public final RectF y0;
    public int y1;
    private final Path z0;
    public int z1;

    public t0c(Context context, ViewGroup viewGroup, ojb ojbVar, ewb ewbVar, cn0 cn0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.E = new Path();
        this.c0 = 1;
        r63 r63Var = r63.h;
        this.d0 = new fn(this, 0L, 360L, r63Var);
        this.e0 = new fn(360L, this, r63Var);
        this.f0 = new fn(this, 0L, 360L, r63Var);
        this.g0 = new fn(360L, this, r63Var);
        this.h0 = new fn(this, 0L, 360L, r63Var);
        this.i0 = new fn(this, 0L, 360L, r63Var);
        this.j0 = new fn(this, 0L, 320L, r63Var);
        this.k0 = true;
        this.p0 = new RectF();
        this.q0 = new Path();
        this.t0 = new s0c();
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
        this.J0 = new s0c();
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
        this.X0 = new r2a(getContext(), null);
        this.a1 = -1L;
        this.b1 = -1L;
        this.c1 = new fn(0.0f, this, 0L, 340L, r63Var);
        this.d1 = -1L;
        this.i1 = -1;
        this.j1 = -1;
        this.k1 = -1;
        this.l1 = -1;
        this.o1 = 1.0f;
        this.r1 = true;
        this.s1 = false;
        this.u1 = new float[8];
        paint7.setColor(Integer.MAX_VALUE);
        textPaint2.setTextSize(am.M(12.0f));
        textPaint2.setTypeface(am.o());
        textPaint2.setColor(-1);
        textPaint3.setTextSize(am.M(12.0f));
        textPaint3.setColor(-1);
        paint6.setColor(1090519039);
        paint8.setShader(linearGradient);
        paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        paint.setShadowLayer(am.M(1.0f), 0.0f, am.M(1.0f), 436207616);
        textPaint.setTextSize(am.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(am.M(2.0f), 0.0f, am.M(2.0f), 1073741824);
        textPaint.setTypeface(am.o());
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-16777216);
        paint5.setColor(-1);
        paint4.setColor(637534208);
        this.r0 = new ysb(jh6.M0(2131744029, null), 12.0f, am.o());
        Drawable mutate = getContext().getResources().getDrawable(2131232815).mutate();
        this.s0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231194).mutate();
        this.L0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.l0 = cn0Var;
        this.m0 = new gn0(cn0Var, this, 0, false);
        this.n0 = new gn0(cn0Var, this, 3, false);
        this.o0 = new gn0(cn0Var, this, 4, false);
        this.Z0 = new y4b(this, viewGroup, ewbVar, cn0Var, ojbVar, (byte) 7);
    }

    private float getAudioHeight() {
        return am.X1(this.g0.d(this.Q), am.M(28.0f), am.M(38.0f));
    }

    public long getBaseDuration() {
        o0c o0cVar = this.h;
        if (o0cVar != null) {
            return Math.max(1L, o0cVar.e);
        }
        o0c o0cVar2 = this.w;
        if (o0cVar2 != null) {
            return Math.max(1L, o0cVar2.e);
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
                f += am.M(4.0f);
            }
            f += am.X1(((o0c) arrayList.get(i)).k.c, am.M(28.0f), am.M(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (!this.F) {
            return 0.0f;
        }
        return am.X1(this.e0.d(this.H), am.M(28.0f), am.M(38.0f));
    }

    private float getVideoHeight() {
        o0c o0cVar = this.h;
        if (o0cVar == null) {
            return 0.0f;
        }
        return am.X1(o0cVar.k.c, am.M(28.0f), am.M(38.0f));
    }

    public final int b(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t0c.b(android.view.MotionEvent):int");
    }

    public final void c(float f, float f2, float f3, long j, Canvas canvas) {
        long j2;
        float f4;
        if (this.Y0) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = (float) Utilities.k(j, getBaseDuration(), 0L);
        o0c o0cVar = this.w;
        if (o0cVar != null) {
            f4 = (o0cVar.g * ((float) o0cVar.e)) + ((float) o0cVar.f);
        } else {
            if (this.h == null) {
                j2 = this.R;
            } else {
                j2 = 0;
            }
            f4 = (float) j2;
        }
        float f5 = (this.v1 * (((k + f4) - ((float) this.f)) / ((float) min))) + this.z1 + this.y1;
        float f6 = (1.0f - f3) * (((f2 - f) / 2.0f) / 2.0f);
        float f7 = f + f6;
        float f8 = f2 - f6;
        Paint paint = this.D0;
        paint.setAlpha((int) (38.0f * f3));
        Paint paint2 = this.E0;
        paint2.setAlpha((int) (f3 * 255.0f));
        RectF rectF = am.P;
        rectF.set(f5 - am.O(1.5f), f7, am.O(1.5f) + f5, f8);
        rectF.inset(-am.O(0.66f), -am.O(0.66f));
        canvas.drawRoundRect(rectF, am.M(6.0f), am.M(6.0f), paint);
        rectF.set(f5 - am.O(1.5f), f7, am.O(1.5f) + f5, f8);
        canvas.drawRoundRect(rectF, am.M(6.0f), am.M(6.0f), paint2);
    }

    @Override
    public final void computeScroll() {
        r2a r2aVar = this.X0;
        if (r2aVar.b()) {
            int i = r2aVar.j;
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            if (this.r1) {
                this.f = Math.max(0.0f, (((i - this.z1) - this.y1) / this.v1) * ((float) min));
            } else if (!this.Q) {
                r2aVar.a();
                return;
            } else {
                int i2 = this.z1;
                int i3 = this.y1;
                float f = this.v1;
                float f2 = (float) min;
                h(((((i - i2) - i3) / f) * f2) - ((((this.t1 - i2) - i3) / f) * f2));
            }
            invalidate();
            this.t1 = i;
        } else if (this.s1) {
            this.s1 = false;
            n0c n0cVar = this.a;
            if (n0cVar != null) {
                n0cVar.t0(false);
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
        RectF rectF = am.P;
        float f10 = 10.0f;
        rectF.set(f3 - am.M(10.0f), f, am.M(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.w1, this.x1, 255, 31);
        int i = (int) (255.0f * f5);
        Paint paint3 = this.A0;
        paint3.setAlpha(i);
        canvas.drawRoundRect(rectF, am.M(6.0f), am.M(6.0f), paint3);
        if (this.Y0) {
            f6 = 2.5f;
        } else {
            f6 = 10.0f;
        }
        rectF.inset(am.M(f6), am.M(2.0f));
        boolean z = this.Y0;
        Paint paint4 = this.B0;
        if (z) {
            canvas.drawRoundRect(rectF, am.M(3.0f), am.M(3.0f), paint4);
        } else {
            canvas.drawRect(rectF, paint4);
        }
        float M = am.M(2.0f);
        float M2 = am.M(10.0f);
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
        float x = ah4.x(am.M(f7), M, 2.0f, f3);
        float f11 = f + f2;
        float f12 = (f11 - M2) / 2.0f;
        if (this.Y0) {
            f8 = 2.0f;
        } else {
            f8 = 10.0f;
        }
        float f13 = (f11 + M2) / 2.0f;
        rectF.set(x, f12, ku2.A(am.M(f8), M, 2.0f, f3), f13);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, am.M(1.0f), am.M(1.0f), paint2);
            if (paint != null && !this.Y0) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, am.M(1.0f), am.M(1.0f), paint5);
            }
        }
        if (this.Y0) {
            f9 = 2.5f;
        } else {
            f9 = 10.0f;
        }
        float y = kq1.y(am.M(f9), M, 2.0f, f4);
        if (this.Y0) {
            f10 = 2.5f;
        }
        rectF.set(y, f12, ah4.e(am.M(f10), M, 2.0f, f4), f13);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, am.M(1.0f), am.M(1.0f), paint2);
            if (paint != null) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, am.M(1.0f), am.M(1.0f), paint5);
            }
        }
        canvas.restore();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t0c.dispatchDraw(android.graphics.Canvas):void");
    }

    public final void e(ViewGroup viewGroup, ewb ewbVar, cn0 cn0Var, ojb ojbVar) {
        int i;
        int i2 = this.k1;
        try {
            if (i2 == 2 && this.O) {
                jva jvaVar = new jva(getContext(), 0);
                jvaVar.b = 0.0f;
                jvaVar.c = 1.5f;
                jvaVar.c(this.W);
                jvaVar.h = new xkc(this) {
                    public final t0c b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        t0c t0cVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                t0cVar.getClass();
                                t0cVar.W = f.floatValue();
                                n0c n0cVar = t0cVar.a;
                                if (n0cVar != null) {
                                    n0cVar.x(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                t0cVar.getClass();
                                t0cVar.M = f.floatValue();
                                n0c n0cVar2 = t0cVar.a;
                                if (n0cVar2 != null) {
                                    n0cVar2.s(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                t0cVar.h.i = f.floatValue();
                                n0c n0cVar3 = t0cVar.a;
                                if (n0cVar3 != null) {
                                    n0cVar3.H0(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                long min = Math.min(getBaseDuration(), getMaxScrollDuration());
                int i3 = this.w1;
                int i4 = this.z1;
                int i5 = this.y1;
                float min2 = Math.min((i3 - i4) - i5, ((((am.U1(this.U, 1.0f, this.g0.c) * ((float) this.S)) + ((float) (this.R - this.f))) / ((float) min)) * this.v1) + i4 + i5);
                uz5 I = uz5.I(viewGroup, ewbVar, this);
                I.q(jvaVar);
                I.o(true);
                I.b(2131232118, jh6.M0(2131744296, null), new k0c(this, (byte) 1), false);
                I.Y(5);
                I.l0 = true;
                I.d0((-(this.w1 - min2)) + am.M(18.0f), this.G0.top);
                I.c0();
                I.U(cn0Var, -ojbVar.getX(), -ojbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 1 && this.F) {
                jva jvaVar2 = new jva(getContext(), 0);
                jvaVar2.b = 0.0f;
                jvaVar2.c = 1.5f;
                jvaVar2.c(this.M);
                jvaVar2.h = new xkc(this) {
                    public final t0c b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        t0c t0cVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                t0cVar.getClass();
                                t0cVar.W = f.floatValue();
                                n0c n0cVar = t0cVar.a;
                                if (n0cVar != null) {
                                    n0cVar.x(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                t0cVar.getClass();
                                t0cVar.M = f.floatValue();
                                n0c n0cVar2 = t0cVar.a;
                                if (n0cVar2 != null) {
                                    n0cVar2.s(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                t0cVar.h.i = f.floatValue();
                                n0c n0cVar3 = t0cVar.a;
                                if (n0cVar3 != null) {
                                    n0cVar3.H0(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                long min3 = Math.min(getBaseDuration(), getMaxScrollDuration());
                int i6 = this.w1;
                int i7 = this.z1;
                int i8 = this.y1;
                float min4 = Math.min((i6 - i7) - i8, ((((am.U1(this.L, 1.0f, this.e0.c) * ((float) this.I)) + ((float) (this.J - this.f))) / ((float) min3)) * this.v1) + i7 + i8);
                uz5 I2 = uz5.I(viewGroup, ewbVar, this);
                I2.q(jvaVar2);
                I2.o(true);
                I2.b(2131232118, jh6.M0(2131744060, null), new k0c(this, (byte) 2), false);
                I2.Y(5);
                I2.l0 = true;
                I2.d0((-(this.w1 - min4)) + am.M(18.0f), this.y0.top);
                I2.c0();
                I2.U(cn0Var, -ojbVar.getX(), -ojbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 0 && this.h != null) {
                jva jvaVar3 = new jva(getContext(), 0);
                jvaVar3.b = 0.0f;
                jvaVar3.c = 1.5f;
                jvaVar3.c(this.h.i);
                jvaVar3.h = new xkc(this) {
                    public final t0c b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        t0c t0cVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                t0cVar.getClass();
                                t0cVar.W = f.floatValue();
                                n0c n0cVar = t0cVar.a;
                                if (n0cVar != null) {
                                    n0cVar.x(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                t0cVar.getClass();
                                t0cVar.M = f.floatValue();
                                n0c n0cVar2 = t0cVar.a;
                                if (n0cVar2 != null) {
                                    n0cVar2.s(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                t0cVar.h.i = f.floatValue();
                                n0c n0cVar3 = t0cVar.a;
                                if (n0cVar3 != null) {
                                    n0cVar3.H0(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                uz5 I3 = uz5.I(viewGroup, ewbVar, this);
                I3.q(jvaVar3);
                I3.Y(5);
                I3.l0 = true;
                I3.d0(am.M(18.0f), this.u0.top);
                I3.c0();
                I3.U(cn0Var, -ojbVar.getX(), -ojbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 3 && (i = this.l1) >= 0) {
                ArrayList arrayList = this.s;
                if (i < arrayList.size()) {
                    o0c o0cVar = (o0c) arrayList.get(this.l1);
                    jva jvaVar4 = new jva(getContext(), 0);
                    jvaVar4.b = 0.0f;
                    jvaVar4.c = 1.5f;
                    jvaVar4.c(o0cVar.i);
                    jvaVar4.h = new yn9(this, o0cVar, (byte) 20);
                    uz5 I4 = uz5.I(viewGroup, ewbVar, this);
                    I4.q(jvaVar4);
                    I4.Y(5);
                    I4.l0 = true;
                    I4.d0(am.M(18.0f), o0cVar.j.top);
                    I4.c0();
                    I4.U(cn0Var, -ojbVar.getX(), -ojbVar.getY());
                    performHapticFeedback(0, 1);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final long f() {
        return this.c0 * 59000;
    }

    public final long g() {
        return Math.max(1000.0f, ((float) Math.min(getBaseDuration(), 59000L)) * 0.15f);
    }

    public int getContentHeight() {
        float f;
        float collageHeight;
        float f2;
        float f3 = this.A1;
        float f4 = 0.0f;
        if (this.h != null) {
            f = getVideoHeight() + am.M(4.0f);
        } else {
            f = 0.0f;
        }
        float f5 = f3 + f;
        if (this.s.isEmpty()) {
            collageHeight = 0.0f;
        } else {
            collageHeight = getCollageHeight() + am.M(4.0f);
        }
        float f6 = f5 + collageHeight;
        if (this.F) {
            f2 = getRoundHeight() + am.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        float f7 = f6 + f2;
        if (this.O) {
            f4 = am.M(4.0f) + getAudioHeight();
        }
        return (int) (f7 + f4 + this.A1);
    }

    public int getMaxCount() {
        return this.c0;
    }

    public long getMaxScrollDuration() {
        if (this.s.isEmpty()) {
            return Math.max(120000L, ((float) f()) * 1.5f);
        }
        return 70000L;
    }

    public int getTimelineHeight() {
        return am.X1(this.j0.c, am.M(28.0f) + this.A1 + this.A1, getContentHeight());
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
        o0c o0cVar = this.h;
        if (o0cVar == null && !this.F) {
            long j7 = this.R;
            long k3 = Utilities.k(j7 + f, 0L, -(this.S - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.R = k3;
            float f5 = (float) (k3 - j7);
            this.T = Utilities.i(this.T - (f5 / ((float) this.S)), 1.0f, 0.0f);
            this.U = Utilities.i(this.U - (f5 / ((float) this.S)), 1.0f, 0.0f);
            n0c n0cVar = this.a;
            if (n0cVar != null) {
                n0cVar.s1(this.T);
                this.a.l1(this.U);
            }
        } else if (this.Q) {
            if (o0cVar != null) {
                float f6 = o0cVar.g;
                long j8 = o0cVar.e;
                f2 = ((float) j8) * f6;
                float f7 = o0cVar.h;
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
                n0c n0cVar2 = this.a;
                if (n0cVar2 != null) {
                    n0cVar2.s1(this.T);
                    this.a.l1(this.U);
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
                n0c n0cVar3 = this.a;
                if (n0cVar3 != null) {
                    n0cVar3.s1(this.T);
                    this.a.l1(this.U);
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
        n0c n0cVar4 = this.a;
        if (n0cVar4 != null) {
            n0cVar4.g2(this.R + (this.T * ((float) this.S)));
        }
        if (!this.n1) {
            n0c n0cVar5 = this.a;
            if (n0cVar5 != null) {
                n0cVar5.t0(true);
                o0c o0cVar2 = this.h;
                if (o0cVar2 != null) {
                    long j20 = this.R + (this.T * ((float) this.S));
                    float f17 = o0cVar2.h;
                    float f18 = (float) o0cVar2.e;
                    k2 = Utilities.k(j20, f17 * f18, o0cVar2.g * f18);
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
                    this.c1.e(true, 1.0f);
                }
                n0c n0cVar6 = this.a;
                this.e = k2;
                n0cVar6.B(k2, false);
                return;
            } else if (!this.s1) {
                return;
            }
        }
        o0c o0cVar3 = this.h;
        if (o0cVar3 != null) {
            long j22 = this.R + (this.T * ((float) this.S));
            float f22 = o0cVar3.h;
            float f23 = (float) o0cVar3.e;
            k = Utilities.k(j22, f22 * f23, o0cVar3.g * f23);
            this.e = k;
        } else if (this.F && o0cVar3 != null) {
            long j23 = this.R + (this.T * ((float) this.S));
            float f24 = this.L;
            float f25 = (float) o0cVar3.e;
            k = Utilities.k(j23, f24 * f25, this.K * f25);
            this.e = k;
        } else {
            float f26 = this.T;
            k = Utilities.k(f26 * ((float) j5), this.S, 0L);
            this.e = k;
        }
        n0c n0cVar7 = this.a;
        if (n0cVar7 != null) {
            n0cVar7.B(k, false);
        }
    }

    public final void i(o0c o0cVar, float f) {
        long j;
        long k;
        long j2;
        long k2;
        long j3;
        long j4;
        long j5;
        long j6;
        if (o0cVar != null) {
            o0c o0cVar2 = this.w;
            if (o0cVar2 != o0cVar && o0cVar2 != null) {
                if (this.n == this.s.indexOf(o0cVar)) {
                    o0c o0cVar3 = this.w;
                    float f2 = (float) o0cVar3.e;
                    float f3 = o0cVar.h;
                    float f4 = (float) o0cVar.e;
                    float f5 = o0cVar.g;
                    long j7 = (f2 * 0.0f) - (f5 * f4);
                    float min = Math.min(f3 - f5, ((o0cVar3.h - o0cVar3.g) * f2) / f4);
                    long j8 = o0cVar.f;
                    long j9 = f;
                    long j10 = j8 + j9;
                    if (j10 > (f2 * 1.0f) - (f3 * f4)) {
                        o0c o0cVar4 = this.w;
                        float i = Utilities.i((((o0cVar4.h * ((float) o0cVar4.e)) - ((float) j8)) - ((float) j9)) / ((float) o0cVar.e), 1.0f, min);
                        o0cVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        o0cVar.g = i2;
                        o0c o0cVar5 = this.w;
                        float f6 = o0cVar5.h;
                        float f7 = (float) o0cVar5.e;
                        float f8 = o0cVar.h;
                        float f9 = (float) o0cVar.e;
                        long j11 = (f6 * f7) - (f8 * f9);
                        long j12 = (o0cVar5.g * f7) - (i2 * f9);
                        if (j11 < j12) {
                            j6 = j12;
                            j5 = j11;
                        } else {
                            j5 = j12;
                            j6 = j11;
                        }
                        o0cVar.f = Utilities.k(o0cVar.f + j9, j6, j5);
                        n0c n0cVar = this.a;
                        if (n0cVar != null) {
                            n0cVar.i1(o0cVar.g, o0cVar.a);
                            this.a.O1(o0cVar.h, o0cVar.a);
                        }
                    } else if (j10 < j7) {
                        o0c o0cVar6 = this.w;
                        float i3 = Utilities.i((((o0cVar6.g * ((float) o0cVar6.e)) - ((float) j8)) - ((float) j9)) / ((float) o0cVar.e), 1.0f - min, 0.0f);
                        o0cVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        o0cVar.h = i4;
                        o0c o0cVar7 = this.w;
                        float f10 = o0cVar7.h;
                        float f11 = (float) o0cVar7.e;
                        float f12 = (float) o0cVar.e;
                        long j13 = (f10 * f11) - (i4 * f12);
                        long j14 = (o0cVar7.g * f11) - (o0cVar.g * f12);
                        if (j13 < j14) {
                            j4 = j14;
                            j3 = j13;
                        } else {
                            j3 = j14;
                            j4 = j13;
                        }
                        o0cVar.f = Utilities.k(o0cVar.f + j9, j4, j3);
                        n0c n0cVar2 = this.a;
                        if (n0cVar2 != null) {
                            n0cVar2.i1(o0cVar.g, o0cVar.a);
                            this.a.O1(o0cVar.h, o0cVar.a);
                        }
                    } else {
                        o0cVar.f = j10;
                    }
                } else {
                    long j15 = o0cVar.f + f;
                    float f13 = (float) o0cVar.e;
                    o0cVar.f = Utilities.k(j15, ((float) getBaseDuration()) - (o0cVar.h * f13), (-o0cVar.g) * f13);
                }
            }
            invalidate();
            n0c n0cVar3 = this.a;
            if (n0cVar3 != null) {
                n0cVar3.b2(o0cVar.a, o0cVar.f);
            }
            if (!this.n1) {
                n0c n0cVar4 = this.a;
                if (n0cVar4 != null) {
                    n0cVar4.t0(true);
                    o0c o0cVar8 = this.w;
                    if (o0cVar8 != o0cVar && o0cVar8 != null) {
                        long j16 = o0cVar.f + (o0cVar.g * ((float) o0cVar.e));
                        float f14 = o0cVar8.h;
                        float f15 = (float) o0cVar8.e;
                        k2 = Utilities.k(j16, f14 * f15, o0cVar8.g * f15);
                    } else {
                        float f16 = o0cVar.g;
                        k2 = Utilities.k(f16 * ((float) j2), o0cVar.e, 0L);
                    }
                    o0c o0cVar9 = this.w;
                    if (o0cVar9 != o0cVar && o0cVar9 != null && Math.abs(this.e - k2) > 400) {
                        this.d1 = this.e;
                        this.c1.e(true, 1.0f);
                    }
                    n0c n0cVar5 = this.a;
                    this.e = k2;
                    n0cVar5.B(k2, false);
                    return;
                } else if (!this.s1) {
                    return;
                }
            }
            o0c o0cVar10 = this.w;
            if (o0cVar10 != o0cVar && o0cVar10 != null) {
                long j17 = o0cVar.f + (o0cVar.g * ((float) o0cVar.e));
                float f17 = o0cVar10.h;
                float f18 = (float) o0cVar10.e;
                k = Utilities.k(j17, f17 * f18, o0cVar10.g * f18);
                this.e = k;
            } else {
                float f19 = o0cVar.g;
                k = Utilities.k(f19 * ((float) j), o0cVar.e, 0L);
                this.e = k;
            }
            n0c n0cVar6 = this.a;
            if (n0cVar6 != null) {
                n0cVar6.B(k, false);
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
        o0c o0cVar = this.h;
        if (o0cVar == null) {
            long j7 = this.J;
            long k3 = Utilities.k(j7 + f, 0L, -(this.I - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.J = k3;
            float f2 = (float) (k3 - j7);
            this.K = Utilities.i(this.K - (f2 / ((float) this.I)), 1.0f, 0.0f);
            this.L = Utilities.i(this.L - (f2 / ((float) this.I)), 1.0f, 0.0f);
            n0c n0cVar = this.a;
            if (n0cVar != null) {
                n0cVar.l0(this.K);
                this.a.Z1(this.L);
            }
        } else if (this.H) {
            float f3 = o0cVar.h;
            float f4 = (float) o0cVar.e;
            float f5 = this.L;
            float f6 = (float) this.I;
            long j8 = (f3 * f4) - (f5 * f6);
            float f7 = o0cVar.g;
            float f8 = this.K;
            long j9 = (f7 * f4) - (f8 * f6);
            float min = Math.min(f5 - f8, ((f3 - f7) * f4) / f6);
            long j10 = this.J;
            long j11 = f;
            long j12 = j10 + j11;
            if (j12 > j8) {
                o0c o0cVar2 = this.h;
                float i = Utilities.i((((o0cVar2.h * ((float) o0cVar2.e)) - ((float) j10)) - ((float) j11)) / ((float) this.I), 1.0f, min);
                this.L = i;
                float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                this.K = i2;
                o0c o0cVar3 = this.h;
                float f9 = o0cVar3.h;
                float f10 = (float) o0cVar3.e;
                float f11 = this.L;
                float f12 = (float) this.I;
                long j13 = (f9 * f10) - (f11 * f12);
                long j14 = (o0cVar3.g * f10) - (i2 * f12);
                if (j13 < j14) {
                    j4 = j14;
                    j3 = j13;
                } else {
                    j3 = j14;
                    j4 = j13;
                }
                this.J = Utilities.k(this.J + j11, j4, j3);
                n0c n0cVar2 = this.a;
                if (n0cVar2 != null) {
                    n0cVar2.l0(this.K);
                    this.a.Z1(this.L);
                }
            } else if (j12 < j9) {
                o0c o0cVar4 = this.h;
                float i3 = Utilities.i((((o0cVar4.g * ((float) o0cVar4.e)) - ((float) j10)) - ((float) j11)) / ((float) this.I), 1.0f - min, 0.0f);
                this.K = i3;
                float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                this.L = i4;
                o0c o0cVar5 = this.h;
                float f13 = o0cVar5.h;
                float f14 = (float) o0cVar5.e;
                float f15 = (float) this.I;
                long j15 = (f13 * f14) - (i4 * f15);
                long j16 = (o0cVar5.g * f14) - (this.K * f15);
                if (j15 < j16) {
                    j2 = j16;
                    j = j15;
                } else {
                    j = j16;
                    j2 = j15;
                }
                this.J = Utilities.k(this.J + j11, j2, j);
                n0c n0cVar3 = this.a;
                if (n0cVar3 != null) {
                    n0cVar3.l0(this.K);
                    this.a.Z1(this.L);
                }
            } else {
                this.J = j12;
            }
        } else {
            long j17 = this.J + f;
            float f16 = (float) this.I;
            this.J = Utilities.k(j17, ((float) getBaseDuration()) - (this.L * f16), (-this.K) * f16);
        }
        invalidate();
        n0c n0cVar4 = this.a;
        if (n0cVar4 != null) {
            n0cVar4.Z0(this.J + (this.K * ((float) this.I)));
        }
        if (!this.n1) {
            n0c n0cVar5 = this.a;
            if (n0cVar5 != null) {
                n0cVar5.t0(true);
                o0c o0cVar6 = this.h;
                if (o0cVar6 != null) {
                    long j18 = this.J + (this.K * ((float) this.I));
                    float f17 = o0cVar6.h;
                    float f18 = (float) o0cVar6.e;
                    k2 = Utilities.k(j18, f17 * f18, o0cVar6.g * f18);
                } else {
                    float f19 = this.K;
                    k2 = Utilities.k(f19 * ((float) j6), this.I, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.d1 = this.e;
                    this.c1.e(true, 1.0f);
                }
                n0c n0cVar6 = this.a;
                this.e = k2;
                n0cVar6.B(k2, false);
                return;
            } else if (!this.s1) {
                return;
            }
        }
        o0c o0cVar7 = this.h;
        if (o0cVar7 != null) {
            long j19 = this.J + (this.K * ((float) this.I));
            float f20 = o0cVar7.h;
            float f21 = (float) o0cVar7.e;
            k = Utilities.k(j19, f20 * f21, o0cVar7.g * f21);
            this.e = k;
        } else {
            float f22 = this.K;
            k = Utilities.k(f22 * ((float) j5), this.I, 0L);
            this.e = k;
        }
        n0c n0cVar7 = this.a;
        if (n0cVar7 != null) {
            n0cVar7.B(k, false);
        }
    }

    public final void k() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        o0c o0cVar = this.h;
        long j = o0cVar.e;
        this.f = Utilities.k((((o0cVar.h + o0cVar.g) / 2.0f) * ((float) j)) - (((float) min) / 2.0f), j - min, 0L);
        invalidate();
    }

    public final void l(boolean z) {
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

    public final boolean m(boolean z, float f) {
        long j;
        o0c o0cVar;
        o0c o0cVar2 = this.h;
        ArrayList arrayList = this.s;
        if (o0cVar2 != null || this.O || !arrayList.isEmpty()) {
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            float f2 = ((f - this.z1) - this.y1) / this.v1;
            o0c o0cVar3 = this.w;
            if (o0cVar3 != null) {
                j = (o0cVar3.g * ((float) o0cVar3.e)) + ((float) o0cVar3.f);
            } else {
                j = 0;
            }
            float f3 = f2 * ((float) min);
            if (o0cVar3 == null) {
                if (this.h == null) {
                    j = this.R;
                } else {
                    j = 0;
                }
            }
            long i = Utilities.i((f3 - ((float) j)) + ((float) this.f), (float) getBaseDuration(), 0.0f);
            o0c o0cVar4 = this.h;
            if (o0cVar4 != null) {
                float f4 = ((float) i) / ((float) o0cVar4.e);
                if (f4 < o0cVar4.g || f4 > o0cVar4.h) {
                    return false;
                }
            }
            if (this.w == null || (i >= 0 && i < (o0cVar.h - o0cVar.g) * ((float) o0cVar.e))) {
                if (this.O && o0cVar4 == null && arrayList.isEmpty()) {
                    float f5 = ((float) i) / ((float) this.S);
                    if (f5 < this.T || f5 > this.U) {
                        return false;
                    }
                }
                this.e = i;
                invalidate();
                n0c n0cVar = this.a;
                if (n0cVar != null) {
                    n0cVar.B(i, z);
                }
                tya tyaVar = this.e1;
                if (tyaVar != null) {
                    am.r(tyaVar);
                    this.e1 = null;
                }
                if (z) {
                    tya tyaVar2 = new tya(this, i, (byte) 7);
                    this.e1 = tyaVar2;
                    am.g3(tyaVar2, 150L);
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
        o0c o0cVar;
        long maxScrollDuration;
        if (TextUtils.equals(this.G, str)) {
            return;
        }
        r0c r0cVar = this.N;
        Long l = null;
        if (r0cVar != null) {
            r0cVar.a();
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
            if (getMeasuredWidth() > 0 && this.N == null && ((o0cVar = this.h) == null || o0cVar.e >= 1)) {
                String str2 = this.G;
                int i = this.w1;
                int i2 = this.z1;
                int i3 = (i - i2) - i2;
                int M = am.M(38.0f);
                long j5 = this.I;
                if (j5 > 2) {
                    l = Long.valueOf(j5);
                }
                o0c o0cVar2 = this.h;
                if (o0cVar2 != null) {
                    maxScrollDuration = o0cVar2.e;
                } else {
                    maxScrollDuration = getMaxScrollDuration();
                }
                j3 = j4;
                z2 = false;
                z3 = true;
                this.N = new r0c(this, false, str2, i3, M, l, maxScrollDuration, -1L, -1L, new k0c(this, (byte) 0));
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
            p();
        }
        if (this.O && this.F && this.h == null) {
            this.T = 0.0f;
            this.U = Utilities.i(((float) j) / ((float) this.S), 1.0f, 0.0f);
        }
        if (!z) {
            this.e0.f(this.H, z3);
            this.g0.f(this.Q, z3);
            this.d0.f(this.F, z3);
        }
        invalidate();
    }

    public final void o(boolean z, String str, long j, float f) {
        String str2;
        o0c o0cVar = this.h;
        if (o0cVar == null) {
            str2 = null;
        } else {
            str2 = o0cVar.d;
        }
        if (TextUtils.equals(str2, str)) {
            return;
        }
        o0c o0cVar2 = this.h;
        if (o0cVar2 != null) {
            r0c r0cVar = o0cVar2.c;
            if (r0cVar != null) {
                r0cVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            o0c o0cVar3 = new o0c(this);
            this.h = o0cVar3;
            o0cVar3.b = z;
            o0cVar3.d = str;
            o0cVar3.e = j;
            o0cVar3.i = f;
            o0cVar3.a(false);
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

    @Override
    public final void onMeasure(int i, int i2) {
        this.M0.setTextSize(am.M(12.0f));
        this.Q0.setTextSize(am.M(12.0f));
        int M = am.M(12.0f);
        this.z1 = M;
        int M2 = am.M(5.0f);
        this.A1 = M2;
        setPadding(M, M2, am.M(12.0f), am.M(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.w1 = size;
        int M3 = am.M(388.0f);
        this.x1 = M3;
        setMeasuredDimension(size, M3);
        int M4 = am.M(10.0f);
        this.y1 = M4;
        this.v1 = (this.w1 - (M4 << 1)) - (this.z1 << 1);
        o0c o0cVar = this.h;
        if (o0cVar != null && o0cVar.d != null && o0cVar.c == null) {
            o0cVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                o0c o0cVar2 = (o0c) obj;
                if (o0cVar2.d != null && o0cVar2.c == null) {
                    o0cVar2.a(false);
                    o0cVar2.b();
                }
            }
        }
        if (this.P != null && this.b0 == null) {
            p();
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t0c.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        if (getMeasuredWidth() > 0) {
            if (this.b0 == null || this.a0) {
                this.b0 = new m0c(this, this.P, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.V = false;
                this.h0.e(true, 1.0f);
            }
        }
    }

    public final void q() {
        o0c o0cVar;
        ama amaVar = new ama((byte) 13);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, amaVar);
        if (arrayList.isEmpty()) {
            o0cVar = null;
        } else {
            o0cVar = (o0c) arrayList.get(0);
        }
        this.w = o0cVar;
        if (o0cVar != null) {
            long j = o0cVar.f;
        }
    }

    public void setCollage(ArrayList<kgb> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        r0c r0cVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            o0c o0cVar = (o0c) arrayList2.get(i);
            if (o0cVar != null && (r0cVar = o0cVar.c) != null) {
                r0cVar.a();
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
            m0c m0cVar = (m0c) arrayList3.get(i2);
            if (m0cVar != null) {
                m0cVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.i0.e(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                kgb kgbVar = arrayList.get(i3);
                if (kgbVar.K) {
                    o0c o0cVar2 = new o0c(this);
                    o0cVar2.a = i3;
                    o0cVar2.b = false;
                    o0cVar2.d = kgbVar.L.getAbsolutePath();
                    o0cVar2.e = kgbVar.h0;
                    o0cVar2.f = kgbVar.X;
                    o0cVar2.i = kgbVar.P;
                    o0cVar2.g = kgbVar.V;
                    o0cVar2.h = kgbVar.W;
                    o0cVar2.a(false);
                    o0cVar2.b();
                    arrayList2.add(o0cVar2);
                }
            }
        }
        q();
        this.n = 0;
    }

    public void setDelegate(n0c n0cVar) {
        this.a = n0cVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t0c.setProgress(long):void");
    }

    public void setRoundNull(boolean z) {
        n(null, 0L, 0L, 0.0f, 0.0f, 0.0f, z);
    }

    public void setVideoLeft(float f) {
        o0c o0cVar = this.h;
        if (o0cVar == null) {
            return;
        }
        o0cVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        o0c o0cVar = this.h;
        if (o0cVar == null) {
            return;
        }
        o0cVar.h = f;
        invalidate();
    }
}
