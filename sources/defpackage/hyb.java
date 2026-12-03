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
public final class hyb extends View {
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
    public final gyb J0;
    public float K;
    public final Paint K0;
    public float L;
    public final Drawable L0;
    public float M;
    public final TextPaint M0;
    public fyb N;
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
    public final n0a X0;
    public boolean Y0;
    public final m2b Z0;
    public ayb a;
    public boolean a0;
    public long a1;
    public Runnable b;
    public zxb b0;
    public long b1;
    public int c;
    public int c0;
    public final um c1;
    public Runnable d;
    public final um d0;
    public long d1;
    public long e;
    public final um e0;
    public hwa e1;
    public long f;
    public final um f0;
    public long f1;
    public final um g0;
    public long g1;
    public cyb h;
    public final um h0;
    public float h1;
    public final um i0;
    public int i1;
    public final um j0;
    public int j1;
    public boolean k0;
    public int k1;
    public final rm0 l0;
    public int l1;
    public final vm0 m0;
    public boolean m1;
    public int n;
    public final vm0 n0;
    public boolean n1;
    public final vm0 o0;
    public float o1;
    public final RectF p0;
    public boolean p1;
    private final Path q0;
    public VelocityTracker q1;
    public final ArrayList r;
    public final nqb r0;
    public boolean r1;
    public final ArrayList s;
    public final Drawable s0;
    public boolean s1;
    public final gyb t0;
    public int t1;
    public final RectF u0;
    public final float[] u1;
    public final Paint v0;
    public int v1;
    public cyb w;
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

    public hyb(Context context, ViewGroup viewGroup, bhb bhbVar, stb stbVar, rm0 rm0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.E = new Path();
        this.c0 = 1;
        k63 k63Var = k63.h;
        this.d0 = new um(this, 0L, 360L, k63Var);
        this.e0 = new um(360L, this, k63Var);
        this.f0 = new um(this, 0L, 360L, k63Var);
        this.g0 = new um(360L, this, k63Var);
        this.h0 = new um(this, 0L, 360L, k63Var);
        this.i0 = new um(this, 0L, 360L, k63Var);
        this.j0 = new um(this, 0L, 320L, k63Var);
        this.k0 = true;
        this.p0 = new RectF();
        this.q0 = new Path();
        this.t0 = new gyb();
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
        this.J0 = new gyb();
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
        this.X0 = new n0a(getContext(), null);
        this.a1 = -1L;
        this.b1 = -1L;
        this.c1 = new um(0.0f, this, 0L, 340L, k63Var);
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
        textPaint2.setTextSize(pl.M(12.0f));
        textPaint2.setTypeface(pl.o());
        textPaint2.setColor(-1);
        textPaint3.setTextSize(pl.M(12.0f));
        textPaint3.setColor(-1);
        paint6.setColor(1090519039);
        paint8.setShader(linearGradient);
        paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        paint.setShadowLayer(pl.M(1.0f), 0.0f, pl.M(1.0f), 436207616);
        textPaint.setTextSize(pl.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(pl.M(2.0f), 0.0f, pl.M(2.0f), 1073741824);
        textPaint.setTypeface(pl.o());
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-16777216);
        paint5.setColor(-1);
        paint4.setColor(637534208);
        this.r0 = new nqb(qf6.M0(2131744094, null), 12.0f, pl.o());
        Drawable mutate = getContext().getResources().getDrawable(2131232808).mutate();
        this.s0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231194).mutate();
        this.L0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.l0 = rm0Var;
        this.m0 = new vm0(rm0Var, this, 0, false);
        this.n0 = new vm0(rm0Var, this, 3, false);
        this.o0 = new vm0(rm0Var, this, 4, false);
        this.Z0 = new m2b(this, viewGroup, stbVar, rm0Var, bhbVar, (byte) 6);
    }

    private float getAudioHeight() {
        return pl.W1(this.g0.d(this.Q), pl.M(28.0f), pl.M(38.0f));
    }

    public long getBaseDuration() {
        cyb cybVar = this.h;
        if (cybVar != null) {
            return Math.max(1L, cybVar.e);
        }
        cyb cybVar2 = this.w;
        if (cybVar2 != null) {
            return Math.max(1L, cybVar2.e);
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
                f += pl.M(4.0f);
            }
            f += pl.W1(((cyb) arrayList.get(i)).k.c, pl.M(28.0f), pl.M(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (!this.F) {
            return 0.0f;
        }
        return pl.W1(this.e0.d(this.H), pl.M(28.0f), pl.M(38.0f));
    }

    private float getVideoHeight() {
        cyb cybVar = this.h;
        if (cybVar == null) {
            return 0.0f;
        }
        return pl.W1(cybVar.k.c, pl.M(28.0f), pl.M(38.0f));
    }

    public final int b(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hyb.b(android.view.MotionEvent):int");
    }

    public final void c(float f, float f2, float f3, long j, Canvas canvas) {
        long j2;
        float f4;
        if (this.Y0) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = (float) Utilities.k(j, getBaseDuration(), 0L);
        cyb cybVar = this.w;
        if (cybVar != null) {
            f4 = (cybVar.g * ((float) cybVar.e)) + ((float) cybVar.f);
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
        RectF rectF = pl.P;
        rectF.set(f5 - pl.O(1.5f), f7, pl.O(1.5f) + f5, f8);
        rectF.inset(-pl.O(0.66f), -pl.O(0.66f));
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint);
        rectF.set(f5 - pl.O(1.5f), f7, pl.O(1.5f) + f5, f8);
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint2);
    }

    @Override
    public final void computeScroll() {
        n0a n0aVar = this.X0;
        if (n0aVar.b()) {
            int i = n0aVar.j;
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            if (this.r1) {
                this.f = Math.max(0.0f, (((i - this.z1) - this.y1) / this.v1) * ((float) min));
            } else if (!this.Q) {
                n0aVar.a();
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
            ayb aybVar = this.a;
            if (aybVar != null) {
                aybVar.v0(false);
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
        RectF rectF = pl.P;
        float f10 = 10.0f;
        rectF.set(f3 - pl.M(10.0f), f, pl.M(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.w1, this.x1, 255, 31);
        int i = (int) (255.0f * f5);
        Paint paint3 = this.A0;
        paint3.setAlpha(i);
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint3);
        if (this.Y0) {
            f6 = 2.5f;
        } else {
            f6 = 10.0f;
        }
        rectF.inset(pl.M(f6), pl.M(2.0f));
        boolean z = this.Y0;
        Paint paint4 = this.B0;
        if (z) {
            canvas.drawRoundRect(rectF, pl.M(3.0f), pl.M(3.0f), paint4);
        } else {
            canvas.drawRect(rectF, paint4);
        }
        float M = pl.M(2.0f);
        float M2 = pl.M(10.0f);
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
        float w = en4.w(pl.M(f7), M, 2.0f, f3);
        float f11 = f + f2;
        float f12 = (f11 - M2) / 2.0f;
        if (this.Y0) {
            f8 = 2.0f;
        } else {
            f8 = 10.0f;
        }
        float f13 = (f11 + M2) / 2.0f;
        rectF.set(w, f12, zt2.B(pl.M(f8), M, 2.0f, f3), f13);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, pl.M(1.0f), pl.M(1.0f), paint2);
            if (paint != null && !this.Y0) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, pl.M(1.0f), pl.M(1.0f), paint5);
            }
        }
        if (this.Y0) {
            f9 = 2.5f;
        } else {
            f9 = 10.0f;
        }
        float z2 = dq1.z(pl.M(f9), M, 2.0f, f4);
        if (this.Y0) {
            f10 = 2.5f;
        }
        rectF.set(z2, f12, en4.e(pl.M(f10), M, 2.0f, f4), f13);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, pl.M(1.0f), pl.M(1.0f), paint2);
            if (paint != null) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, pl.M(1.0f), pl.M(1.0f), paint5);
            }
        }
        canvas.restore();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hyb.dispatchDraw(android.graphics.Canvas):void");
    }

    public final void e(ViewGroup viewGroup, stb stbVar, rm0 rm0Var, bhb bhbVar) {
        int i;
        int i2 = this.k1;
        try {
            if (i2 == 2 && this.O) {
                xsa xsaVar = new xsa(getContext(), 0);
                xsaVar.b = 0.0f;
                xsaVar.c = 1.5f;
                xsaVar.c(this.W);
                xsaVar.h = new qic(this) {
                    public final hyb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        hyb hybVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                hybVar.getClass();
                                hybVar.W = f.floatValue();
                                ayb aybVar = hybVar.a;
                                if (aybVar != null) {
                                    aybVar.y(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                hybVar.getClass();
                                hybVar.M = f.floatValue();
                                ayb aybVar2 = hybVar.a;
                                if (aybVar2 != null) {
                                    aybVar2.t(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                hybVar.h.i = f.floatValue();
                                ayb aybVar3 = hybVar.a;
                                if (aybVar3 != null) {
                                    aybVar3.H0(f.floatValue());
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
                float min2 = Math.min((i3 - i4) - i5, ((((pl.T1(this.U, 1.0f, this.g0.c) * ((float) this.S)) + ((float) (this.R - this.f))) / ((float) min)) * this.v1) + i4 + i5);
                dy5 I = dy5.I(viewGroup, stbVar, this);
                I.q(xsaVar);
                I.o(true);
                I.b(2131232116, qf6.M0(2131744361, null), new xxb(this, (byte) 1), false);
                I.Y(5);
                I.f0 = true;
                I.d0((-(this.w1 - min2)) + pl.M(18.0f), this.G0.top);
                I.c0();
                I.U(rm0Var, -bhbVar.getX(), -bhbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 1 && this.F) {
                xsa xsaVar2 = new xsa(getContext(), 0);
                xsaVar2.b = 0.0f;
                xsaVar2.c = 1.5f;
                xsaVar2.c(this.M);
                xsaVar2.h = new qic(this) {
                    public final hyb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        hyb hybVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                hybVar.getClass();
                                hybVar.W = f.floatValue();
                                ayb aybVar = hybVar.a;
                                if (aybVar != null) {
                                    aybVar.y(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                hybVar.getClass();
                                hybVar.M = f.floatValue();
                                ayb aybVar2 = hybVar.a;
                                if (aybVar2 != null) {
                                    aybVar2.t(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                hybVar.h.i = f.floatValue();
                                ayb aybVar3 = hybVar.a;
                                if (aybVar3 != null) {
                                    aybVar3.H0(f.floatValue());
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
                float min4 = Math.min((i6 - i7) - i8, ((((pl.T1(this.L, 1.0f, this.e0.c) * ((float) this.I)) + ((float) (this.J - this.f))) / ((float) min3)) * this.v1) + i7 + i8);
                dy5 I2 = dy5.I(viewGroup, stbVar, this);
                I2.q(xsaVar2);
                I2.o(true);
                I2.b(2131232116, qf6.M0(2131744125, null), new xxb(this, (byte) 2), false);
                I2.Y(5);
                I2.f0 = true;
                I2.d0((-(this.w1 - min4)) + pl.M(18.0f), this.y0.top);
                I2.c0();
                I2.U(rm0Var, -bhbVar.getX(), -bhbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 0 && this.h != null) {
                xsa xsaVar3 = new xsa(getContext(), 0);
                xsaVar3.b = 0.0f;
                xsaVar3.c = 1.5f;
                xsaVar3.c(this.h.i);
                xsaVar3.h = new qic(this) {
                    public final hyb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        hyb hybVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                hybVar.getClass();
                                hybVar.W = f.floatValue();
                                ayb aybVar = hybVar.a;
                                if (aybVar != null) {
                                    aybVar.y(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                hybVar.getClass();
                                hybVar.M = f.floatValue();
                                ayb aybVar2 = hybVar.a;
                                if (aybVar2 != null) {
                                    aybVar2.t(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                hybVar.h.i = f.floatValue();
                                ayb aybVar3 = hybVar.a;
                                if (aybVar3 != null) {
                                    aybVar3.H0(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                dy5 I3 = dy5.I(viewGroup, stbVar, this);
                I3.q(xsaVar3);
                I3.Y(5);
                I3.f0 = true;
                I3.d0(pl.M(18.0f), this.u0.top);
                I3.c0();
                I3.U(rm0Var, -bhbVar.getX(), -bhbVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 3 && (i = this.l1) >= 0) {
                ArrayList arrayList = this.s;
                if (i < arrayList.size()) {
                    cyb cybVar = (cyb) arrayList.get(this.l1);
                    xsa xsaVar4 = new xsa(getContext(), 0);
                    xsaVar4.b = 0.0f;
                    xsaVar4.c = 1.5f;
                    xsaVar4.c(cybVar.i);
                    xsaVar4.h = new pw9(this, cybVar, (byte) 19);
                    dy5 I4 = dy5.I(viewGroup, stbVar, this);
                    I4.q(xsaVar4);
                    I4.Y(5);
                    I4.f0 = true;
                    I4.d0(pl.M(18.0f), cybVar.j.top);
                    I4.c0();
                    I4.U(rm0Var, -bhbVar.getX(), -bhbVar.getY());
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
            f = getVideoHeight() + pl.M(4.0f);
        } else {
            f = 0.0f;
        }
        float f5 = f3 + f;
        if (this.s.isEmpty()) {
            collageHeight = 0.0f;
        } else {
            collageHeight = getCollageHeight() + pl.M(4.0f);
        }
        float f6 = f5 + collageHeight;
        if (this.F) {
            f2 = getRoundHeight() + pl.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        float f7 = f6 + f2;
        if (this.O) {
            f4 = pl.M(4.0f) + getAudioHeight();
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
        return pl.W1(this.j0.c, pl.M(28.0f) + this.A1 + this.A1, getContentHeight());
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
        cyb cybVar = this.h;
        if (cybVar == null && !this.F) {
            long j7 = this.R;
            long k3 = Utilities.k(j7 + f, 0L, -(this.S - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.R = k3;
            float f5 = (float) (k3 - j7);
            this.T = Utilities.i(this.T - (f5 / ((float) this.S)), 1.0f, 0.0f);
            this.U = Utilities.i(this.U - (f5 / ((float) this.S)), 1.0f, 0.0f);
            ayb aybVar = this.a;
            if (aybVar != null) {
                aybVar.E1(this.T);
                this.a.s1(this.U);
            }
        } else if (this.Q) {
            if (cybVar != null) {
                float f6 = cybVar.g;
                long j8 = cybVar.e;
                f2 = ((float) j8) * f6;
                float f7 = cybVar.h;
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
                ayb aybVar2 = this.a;
                if (aybVar2 != null) {
                    aybVar2.E1(this.T);
                    this.a.s1(this.U);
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
                ayb aybVar3 = this.a;
                if (aybVar3 != null) {
                    aybVar3.E1(this.T);
                    this.a.s1(this.U);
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
        ayb aybVar4 = this.a;
        if (aybVar4 != null) {
            aybVar4.g2(this.R + (this.T * ((float) this.S)));
        }
        if (!this.n1) {
            ayb aybVar5 = this.a;
            if (aybVar5 != null) {
                aybVar5.v0(true);
                cyb cybVar2 = this.h;
                if (cybVar2 != null) {
                    long j20 = this.R + (this.T * ((float) this.S));
                    float f17 = cybVar2.h;
                    float f18 = (float) cybVar2.e;
                    k2 = Utilities.k(j20, f17 * f18, cybVar2.g * f18);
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
                ayb aybVar6 = this.a;
                this.e = k2;
                aybVar6.C(k2, false);
                return;
            } else if (!this.s1) {
                return;
            }
        }
        cyb cybVar3 = this.h;
        if (cybVar3 != null) {
            long j22 = this.R + (this.T * ((float) this.S));
            float f22 = cybVar3.h;
            float f23 = (float) cybVar3.e;
            k = Utilities.k(j22, f22 * f23, cybVar3.g * f23);
            this.e = k;
        } else if (this.F && cybVar3 != null) {
            long j23 = this.R + (this.T * ((float) this.S));
            float f24 = this.L;
            float f25 = (float) cybVar3.e;
            k = Utilities.k(j23, f24 * f25, this.K * f25);
            this.e = k;
        } else {
            float f26 = this.T;
            k = Utilities.k(f26 * ((float) j5), this.S, 0L);
            this.e = k;
        }
        ayb aybVar7 = this.a;
        if (aybVar7 != null) {
            aybVar7.C(k, false);
        }
    }

    public final void i(cyb cybVar, float f) {
        long j;
        long k;
        long j2;
        long k2;
        long j3;
        long j4;
        long j5;
        long j6;
        if (cybVar != null) {
            cyb cybVar2 = this.w;
            if (cybVar2 != cybVar && cybVar2 != null) {
                if (this.n == this.s.indexOf(cybVar)) {
                    cyb cybVar3 = this.w;
                    float f2 = (float) cybVar3.e;
                    float f3 = cybVar.h;
                    float f4 = (float) cybVar.e;
                    float f5 = cybVar.g;
                    long j7 = (f2 * 0.0f) - (f5 * f4);
                    float min = Math.min(f3 - f5, ((cybVar3.h - cybVar3.g) * f2) / f4);
                    long j8 = cybVar.f;
                    long j9 = f;
                    long j10 = j8 + j9;
                    if (j10 > (f2 * 1.0f) - (f3 * f4)) {
                        cyb cybVar4 = this.w;
                        float i = Utilities.i((((cybVar4.h * ((float) cybVar4.e)) - ((float) j8)) - ((float) j9)) / ((float) cybVar.e), 1.0f, min);
                        cybVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        cybVar.g = i2;
                        cyb cybVar5 = this.w;
                        float f6 = cybVar5.h;
                        float f7 = (float) cybVar5.e;
                        float f8 = cybVar.h;
                        float f9 = (float) cybVar.e;
                        long j11 = (f6 * f7) - (f8 * f9);
                        long j12 = (cybVar5.g * f7) - (i2 * f9);
                        if (j11 < j12) {
                            j6 = j12;
                            j5 = j11;
                        } else {
                            j5 = j12;
                            j6 = j11;
                        }
                        cybVar.f = Utilities.k(cybVar.f + j9, j6, j5);
                        ayb aybVar = this.a;
                        if (aybVar != null) {
                            aybVar.p1(cybVar.g, cybVar.a);
                            this.a.O1(cybVar.h, cybVar.a);
                        }
                    } else if (j10 < j7) {
                        cyb cybVar6 = this.w;
                        float i3 = Utilities.i((((cybVar6.g * ((float) cybVar6.e)) - ((float) j8)) - ((float) j9)) / ((float) cybVar.e), 1.0f - min, 0.0f);
                        cybVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        cybVar.h = i4;
                        cyb cybVar7 = this.w;
                        float f10 = cybVar7.h;
                        float f11 = (float) cybVar7.e;
                        float f12 = (float) cybVar.e;
                        long j13 = (f10 * f11) - (i4 * f12);
                        long j14 = (cybVar7.g * f11) - (cybVar.g * f12);
                        if (j13 < j14) {
                            j4 = j14;
                            j3 = j13;
                        } else {
                            j3 = j14;
                            j4 = j13;
                        }
                        cybVar.f = Utilities.k(cybVar.f + j9, j4, j3);
                        ayb aybVar2 = this.a;
                        if (aybVar2 != null) {
                            aybVar2.p1(cybVar.g, cybVar.a);
                            this.a.O1(cybVar.h, cybVar.a);
                        }
                    } else {
                        cybVar.f = j10;
                    }
                } else {
                    long j15 = cybVar.f + f;
                    float f13 = (float) cybVar.e;
                    cybVar.f = Utilities.k(j15, ((float) getBaseDuration()) - (cybVar.h * f13), (-cybVar.g) * f13);
                }
            }
            invalidate();
            ayb aybVar3 = this.a;
            if (aybVar3 != null) {
                aybVar3.b2(cybVar.a, cybVar.f);
            }
            if (!this.n1) {
                ayb aybVar4 = this.a;
                if (aybVar4 != null) {
                    aybVar4.v0(true);
                    cyb cybVar8 = this.w;
                    if (cybVar8 != cybVar && cybVar8 != null) {
                        long j16 = cybVar.f + (cybVar.g * ((float) cybVar.e));
                        float f14 = cybVar8.h;
                        float f15 = (float) cybVar8.e;
                        k2 = Utilities.k(j16, f14 * f15, cybVar8.g * f15);
                    } else {
                        float f16 = cybVar.g;
                        k2 = Utilities.k(f16 * ((float) j2), cybVar.e, 0L);
                    }
                    cyb cybVar9 = this.w;
                    if (cybVar9 != cybVar && cybVar9 != null && Math.abs(this.e - k2) > 400) {
                        this.d1 = this.e;
                        this.c1.e(true, 1.0f);
                    }
                    ayb aybVar5 = this.a;
                    this.e = k2;
                    aybVar5.C(k2, false);
                    return;
                } else if (!this.s1) {
                    return;
                }
            }
            cyb cybVar10 = this.w;
            if (cybVar10 != cybVar && cybVar10 != null) {
                long j17 = cybVar.f + (cybVar.g * ((float) cybVar.e));
                float f17 = cybVar10.h;
                float f18 = (float) cybVar10.e;
                k = Utilities.k(j17, f17 * f18, cybVar10.g * f18);
                this.e = k;
            } else {
                float f19 = cybVar.g;
                k = Utilities.k(f19 * ((float) j), cybVar.e, 0L);
                this.e = k;
            }
            ayb aybVar6 = this.a;
            if (aybVar6 != null) {
                aybVar6.C(k, false);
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
        cyb cybVar = this.h;
        if (cybVar == null) {
            long j7 = this.J;
            long k3 = Utilities.k(j7 + f, 0L, -(this.I - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.J = k3;
            float f2 = (float) (k3 - j7);
            this.K = Utilities.i(this.K - (f2 / ((float) this.I)), 1.0f, 0.0f);
            this.L = Utilities.i(this.L - (f2 / ((float) this.I)), 1.0f, 0.0f);
            ayb aybVar = this.a;
            if (aybVar != null) {
                aybVar.m0(this.K);
                this.a.Z1(this.L);
            }
        } else if (this.H) {
            float f3 = cybVar.h;
            float f4 = (float) cybVar.e;
            float f5 = this.L;
            float f6 = (float) this.I;
            long j8 = (f3 * f4) - (f5 * f6);
            float f7 = cybVar.g;
            float f8 = this.K;
            long j9 = (f7 * f4) - (f8 * f6);
            float min = Math.min(f5 - f8, ((f3 - f7) * f4) / f6);
            long j10 = this.J;
            long j11 = f;
            long j12 = j10 + j11;
            if (j12 > j8) {
                cyb cybVar2 = this.h;
                float i = Utilities.i((((cybVar2.h * ((float) cybVar2.e)) - ((float) j10)) - ((float) j11)) / ((float) this.I), 1.0f, min);
                this.L = i;
                float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                this.K = i2;
                cyb cybVar3 = this.h;
                float f9 = cybVar3.h;
                float f10 = (float) cybVar3.e;
                float f11 = this.L;
                float f12 = (float) this.I;
                long j13 = (f9 * f10) - (f11 * f12);
                long j14 = (cybVar3.g * f10) - (i2 * f12);
                if (j13 < j14) {
                    j4 = j14;
                    j3 = j13;
                } else {
                    j3 = j14;
                    j4 = j13;
                }
                this.J = Utilities.k(this.J + j11, j4, j3);
                ayb aybVar2 = this.a;
                if (aybVar2 != null) {
                    aybVar2.m0(this.K);
                    this.a.Z1(this.L);
                }
            } else if (j12 < j9) {
                cyb cybVar4 = this.h;
                float i3 = Utilities.i((((cybVar4.g * ((float) cybVar4.e)) - ((float) j10)) - ((float) j11)) / ((float) this.I), 1.0f - min, 0.0f);
                this.K = i3;
                float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                this.L = i4;
                cyb cybVar5 = this.h;
                float f13 = cybVar5.h;
                float f14 = (float) cybVar5.e;
                float f15 = (float) this.I;
                long j15 = (f13 * f14) - (i4 * f15);
                long j16 = (cybVar5.g * f14) - (this.K * f15);
                if (j15 < j16) {
                    j2 = j16;
                    j = j15;
                } else {
                    j = j16;
                    j2 = j15;
                }
                this.J = Utilities.k(this.J + j11, j2, j);
                ayb aybVar3 = this.a;
                if (aybVar3 != null) {
                    aybVar3.m0(this.K);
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
        ayb aybVar4 = this.a;
        if (aybVar4 != null) {
            aybVar4.c1(this.J + (this.K * ((float) this.I)));
        }
        if (!this.n1) {
            ayb aybVar5 = this.a;
            if (aybVar5 != null) {
                aybVar5.v0(true);
                cyb cybVar6 = this.h;
                if (cybVar6 != null) {
                    long j18 = this.J + (this.K * ((float) this.I));
                    float f17 = cybVar6.h;
                    float f18 = (float) cybVar6.e;
                    k2 = Utilities.k(j18, f17 * f18, cybVar6.g * f18);
                } else {
                    float f19 = this.K;
                    k2 = Utilities.k(f19 * ((float) j6), this.I, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.d1 = this.e;
                    this.c1.e(true, 1.0f);
                }
                ayb aybVar6 = this.a;
                this.e = k2;
                aybVar6.C(k2, false);
                return;
            } else if (!this.s1) {
                return;
            }
        }
        cyb cybVar7 = this.h;
        if (cybVar7 != null) {
            long j19 = this.J + (this.K * ((float) this.I));
            float f20 = cybVar7.h;
            float f21 = (float) cybVar7.e;
            k = Utilities.k(j19, f20 * f21, cybVar7.g * f21);
            this.e = k;
        } else {
            float f22 = this.K;
            k = Utilities.k(f22 * ((float) j5), this.I, 0L);
            this.e = k;
        }
        ayb aybVar7 = this.a;
        if (aybVar7 != null) {
            aybVar7.C(k, false);
        }
    }

    public final void k() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        cyb cybVar = this.h;
        long j = cybVar.e;
        this.f = Utilities.k((((cybVar.h + cybVar.g) / 2.0f) * ((float) j)) - (((float) min) / 2.0f), j - min, 0L);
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
        cyb cybVar;
        cyb cybVar2 = this.h;
        ArrayList arrayList = this.s;
        if (cybVar2 != null || this.O || !arrayList.isEmpty()) {
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            float f2 = ((f - this.z1) - this.y1) / this.v1;
            cyb cybVar3 = this.w;
            if (cybVar3 != null) {
                j = (cybVar3.g * ((float) cybVar3.e)) + ((float) cybVar3.f);
            } else {
                j = 0;
            }
            float f3 = f2 * ((float) min);
            if (cybVar3 == null) {
                if (this.h == null) {
                    j = this.R;
                } else {
                    j = 0;
                }
            }
            long i = Utilities.i((f3 - ((float) j)) + ((float) this.f), (float) getBaseDuration(), 0.0f);
            cyb cybVar4 = this.h;
            if (cybVar4 != null) {
                float f4 = ((float) i) / ((float) cybVar4.e);
                if (f4 < cybVar4.g || f4 > cybVar4.h) {
                    return false;
                }
            }
            if (this.w == null || (i >= 0 && i < (cybVar.h - cybVar.g) * ((float) cybVar.e))) {
                if (this.O && cybVar4 == null && arrayList.isEmpty()) {
                    float f5 = ((float) i) / ((float) this.S);
                    if (f5 < this.T || f5 > this.U) {
                        return false;
                    }
                }
                this.e = i;
                invalidate();
                ayb aybVar = this.a;
                if (aybVar != null) {
                    aybVar.C(i, z);
                }
                hwa hwaVar = this.e1;
                if (hwaVar != null) {
                    pl.r(hwaVar);
                    this.e1 = null;
                }
                if (z) {
                    hwa hwaVar2 = new hwa(this, i, (byte) 7);
                    this.e1 = hwaVar2;
                    pl.f3(hwaVar2, 150L);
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
        cyb cybVar;
        long maxScrollDuration;
        if (TextUtils.equals(this.G, str)) {
            return;
        }
        fyb fybVar = this.N;
        Long l = null;
        if (fybVar != null) {
            fybVar.a();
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
            if (getMeasuredWidth() > 0 && this.N == null && ((cybVar = this.h) == null || cybVar.e >= 1)) {
                String str2 = this.G;
                int i = this.w1;
                int i2 = this.z1;
                int i3 = (i - i2) - i2;
                int M = pl.M(38.0f);
                long j5 = this.I;
                if (j5 > 2) {
                    l = Long.valueOf(j5);
                }
                cyb cybVar2 = this.h;
                if (cybVar2 != null) {
                    maxScrollDuration = cybVar2.e;
                } else {
                    maxScrollDuration = getMaxScrollDuration();
                }
                j3 = j4;
                z2 = false;
                z3 = true;
                this.N = new fyb(this, false, str2, i3, M, l, maxScrollDuration, -1L, -1L, new xxb(this, (byte) 0));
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
        cyb cybVar = this.h;
        if (cybVar == null) {
            str2 = null;
        } else {
            str2 = cybVar.d;
        }
        if (TextUtils.equals(str2, str)) {
            return;
        }
        cyb cybVar2 = this.h;
        if (cybVar2 != null) {
            fyb fybVar = cybVar2.c;
            if (fybVar != null) {
                fybVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            cyb cybVar3 = new cyb(this);
            this.h = cybVar3;
            cybVar3.b = z;
            cybVar3.d = str;
            cybVar3.e = j;
            cybVar3.i = f;
            cybVar3.a(false);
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
        this.M0.setTextSize(pl.M(12.0f));
        this.Q0.setTextSize(pl.M(12.0f));
        int M = pl.M(12.0f);
        this.z1 = M;
        int M2 = pl.M(5.0f);
        this.A1 = M2;
        setPadding(M, M2, pl.M(12.0f), pl.M(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.w1 = size;
        int M3 = pl.M(388.0f);
        this.x1 = M3;
        setMeasuredDimension(size, M3);
        int M4 = pl.M(10.0f);
        this.y1 = M4;
        this.v1 = (this.w1 - (M4 << 1)) - (this.z1 << 1);
        cyb cybVar = this.h;
        if (cybVar != null && cybVar.d != null && cybVar.c == null) {
            cybVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                cyb cybVar2 = (cyb) obj;
                if (cybVar2.d != null && cybVar2.c == null) {
                    cybVar2.a(false);
                    cybVar2.b();
                }
            }
        }
        if (this.P != null && this.b0 == null) {
            p();
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hyb.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        if (getMeasuredWidth() > 0) {
            if (this.b0 == null || this.a0) {
                this.b0 = new zxb(this, this.P, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.V = false;
                this.h0.e(true, 1.0f);
            }
        }
    }

    public final void q() {
        cyb cybVar;
        ysa ysaVar = new ysa((byte) 10);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, ysaVar);
        if (arrayList.isEmpty()) {
            cybVar = null;
        } else {
            cybVar = (cyb) arrayList.get(0);
        }
        this.w = cybVar;
        if (cybVar != null) {
            long j = cybVar.f;
        }
    }

    public void setCollage(ArrayList<wdb> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        fyb fybVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            cyb cybVar = (cyb) arrayList2.get(i);
            if (cybVar != null && (fybVar = cybVar.c) != null) {
                fybVar.a();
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
            zxb zxbVar = (zxb) arrayList3.get(i2);
            if (zxbVar != null) {
                zxbVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.i0.e(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                wdb wdbVar = arrayList.get(i3);
                if (wdbVar.K) {
                    cyb cybVar2 = new cyb(this);
                    cybVar2.a = i3;
                    cybVar2.b = false;
                    cybVar2.d = wdbVar.L.getAbsolutePath();
                    cybVar2.e = wdbVar.h0;
                    cybVar2.f = wdbVar.X;
                    cybVar2.i = wdbVar.P;
                    cybVar2.g = wdbVar.V;
                    cybVar2.h = wdbVar.W;
                    cybVar2.a(false);
                    cybVar2.b();
                    arrayList2.add(cybVar2);
                }
            }
        }
        q();
        this.n = 0;
    }

    public void setDelegate(ayb aybVar) {
        this.a = aybVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hyb.setProgress(long):void");
    }

    public void setRoundNull(boolean z) {
        n(null, 0L, 0L, 0.0f, 0.0f, 0.0f, z);
    }

    public void setVideoLeft(float f) {
        cyb cybVar = this.h;
        if (cybVar == null) {
            return;
        }
        cybVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        cyb cybVar = this.h;
        if (cybVar == null) {
            return;
        }
        cybVar.h = f;
        invalidate();
    }
}
