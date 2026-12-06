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
public final class e0c extends View {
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
    public final d0c J0;
    public float K;
    public final Paint K0;
    public float L;
    public final Drawable L0;
    public float M;
    public final TextPaint M0;
    public c0c N;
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
    public final f2a X0;
    public boolean Y0;
    public final h4b Z0;
    public yzb a;
    public boolean a0;
    public long a1;
    public Runnable b;
    public xzb b0;
    public long b1;
    public int c;
    public int c0;
    public final zm c1;
    public Runnable d;
    public final zm d0;
    public long d1;
    public long e;
    public final zm e0;
    public dya e1;
    public long f;
    public final zm f0;
    public long f1;
    public final zm g0;
    public long g1;
    public zzb h;
    public final zm h0;
    public float h1;
    public final zm i0;
    public int i1;
    public final zm j0;
    public int j1;
    public boolean k0;
    public int k1;
    public final wm0 l0;
    public int l1;
    public final an0 m0;
    public boolean m1;
    public int n;
    public final an0 n0;
    public boolean n1;
    public final an0 o0;
    public float o1;
    public final RectF p0;
    public boolean p1;
    private final Path q0;
    public VelocityTracker q1;
    public final ArrayList r;
    public final hsb r0;
    public boolean r1;
    public final ArrayList s;
    public final Drawable s0;
    public boolean s1;
    public final d0c t0;
    public int t1;
    public final RectF u0;
    public final float[] u1;
    public final Paint v0;
    public int v1;
    public zzb w;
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

    public e0c(Context context, ViewGroup viewGroup, xib xibVar, nvb nvbVar, wm0 wm0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.E = new Path();
        this.c0 = 1;
        n63 n63Var = n63.h;
        this.d0 = new zm(this, 0L, 360L, n63Var);
        this.e0 = new zm(360L, this, n63Var);
        this.f0 = new zm(this, 0L, 360L, n63Var);
        this.g0 = new zm(360L, this, n63Var);
        this.h0 = new zm(this, 0L, 360L, n63Var);
        this.i0 = new zm(this, 0L, 360L, n63Var);
        this.j0 = new zm(this, 0L, 320L, n63Var);
        this.k0 = true;
        this.p0 = new RectF();
        this.q0 = new Path();
        this.t0 = new d0c();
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
        this.J0 = new d0c();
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
        this.X0 = new f2a(getContext(), null);
        this.a1 = -1L;
        this.b1 = -1L;
        this.c1 = new zm(0.0f, this, 0L, 340L, n63Var);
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
        textPaint2.setTextSize(ul.M(12.0f));
        textPaint2.setTypeface(ul.o());
        textPaint2.setColor(-1);
        textPaint3.setTextSize(ul.M(12.0f));
        textPaint3.setColor(-1);
        paint6.setColor(1090519039);
        paint8.setShader(linearGradient);
        paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        paint.setShadowLayer(ul.M(1.0f), 0.0f, ul.M(1.0f), 436207616);
        textPaint.setTextSize(ul.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(ul.M(2.0f), 0.0f, ul.M(2.0f), 1073741824);
        textPaint.setTypeface(ul.o());
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-16777216);
        paint5.setColor(-1);
        paint4.setColor(637534208);
        this.r0 = new hsb(fg6.M0(2131744052, null), 12.0f, ul.o());
        Drawable mutate = getContext().getResources().getDrawable(2131232812).mutate();
        this.s0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231194).mutate();
        this.L0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.l0 = wm0Var;
        this.m0 = new an0(wm0Var, this, 0, false);
        this.n0 = new an0(wm0Var, this, 3, false);
        this.o0 = new an0(wm0Var, this, 4, false);
        this.Z0 = new h4b(this, viewGroup, nvbVar, wm0Var, xibVar, (byte) 7);
    }

    private float getAudioHeight() {
        return ul.W1(this.g0.d(this.Q), ul.M(28.0f), ul.M(38.0f));
    }

    public long getBaseDuration() {
        zzb zzbVar = this.h;
        if (zzbVar != null) {
            return Math.max(1L, zzbVar.e);
        }
        zzb zzbVar2 = this.w;
        if (zzbVar2 != null) {
            return Math.max(1L, zzbVar2.e);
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
                f += ul.M(4.0f);
            }
            f += ul.W1(((zzb) arrayList.get(i)).k.c, ul.M(28.0f), ul.M(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (!this.F) {
            return 0.0f;
        }
        return ul.W1(this.e0.d(this.H), ul.M(28.0f), ul.M(38.0f));
    }

    private float getVideoHeight() {
        zzb zzbVar = this.h;
        if (zzbVar == null) {
            return 0.0f;
        }
        return ul.W1(zzbVar.k.c, ul.M(28.0f), ul.M(38.0f));
    }

    public final int b(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e0c.b(android.view.MotionEvent):int");
    }

    public final void c(float f, float f2, float f3, long j, Canvas canvas) {
        long j2;
        float f4;
        if (this.Y0) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = (float) Utilities.k(j, getBaseDuration(), 0L);
        zzb zzbVar = this.w;
        if (zzbVar != null) {
            f4 = (zzbVar.g * ((float) zzbVar.e)) + ((float) zzbVar.f);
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
        RectF rectF = ul.P;
        rectF.set(f5 - ul.O(1.5f), f7, ul.O(1.5f) + f5, f8);
        rectF.inset(-ul.O(0.66f), -ul.O(0.66f));
        canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), paint);
        rectF.set(f5 - ul.O(1.5f), f7, ul.O(1.5f) + f5, f8);
        canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), paint2);
    }

    @Override
    public final void computeScroll() {
        f2a f2aVar = this.X0;
        if (f2aVar.b()) {
            int i = f2aVar.j;
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            if (this.r1) {
                this.f = Math.max(0.0f, (((i - this.z1) - this.y1) / this.v1) * ((float) min));
            } else if (!this.Q) {
                f2aVar.a();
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
            yzb yzbVar = this.a;
            if (yzbVar != null) {
                yzbVar.u0(false);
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
        RectF rectF = ul.P;
        float f10 = 10.0f;
        rectF.set(f3 - ul.M(10.0f), f, ul.M(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.w1, this.x1, 255, 31);
        int i = (int) (255.0f * f5);
        Paint paint3 = this.A0;
        paint3.setAlpha(i);
        canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), paint3);
        if (this.Y0) {
            f6 = 2.5f;
        } else {
            f6 = 10.0f;
        }
        rectF.inset(ul.M(f6), ul.M(2.0f));
        boolean z = this.Y0;
        Paint paint4 = this.B0;
        if (z) {
            canvas.drawRoundRect(rectF, ul.M(3.0f), ul.M(3.0f), paint4);
        } else {
            canvas.drawRect(rectF, paint4);
        }
        float M = ul.M(2.0f);
        float M2 = ul.M(10.0f);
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
        float x = xg4.x(ul.M(f7), M, 2.0f, f3);
        float f11 = f + f2;
        float f12 = (f11 - M2) / 2.0f;
        if (this.Y0) {
            f8 = 2.0f;
        } else {
            f8 = 10.0f;
        }
        float f13 = (f11 + M2) / 2.0f;
        rectF.set(x, f12, gu2.A(ul.M(f8), M, 2.0f, f3), f13);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, ul.M(1.0f), ul.M(1.0f), paint2);
            if (paint != null && !this.Y0) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, ul.M(1.0f), ul.M(1.0f), paint5);
            }
        }
        if (this.Y0) {
            f9 = 2.5f;
        } else {
            f9 = 10.0f;
        }
        float y = iq1.y(ul.M(f9), M, 2.0f, f4);
        if (this.Y0) {
            f10 = 2.5f;
        }
        rectF.set(y, f12, xg4.e(ul.M(f10), M, 2.0f, f4), f13);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, ul.M(1.0f), ul.M(1.0f), paint2);
            if (paint != null) {
                paint5.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, ul.M(1.0f), ul.M(1.0f), paint5);
            }
        }
        canvas.restore();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e0c.dispatchDraw(android.graphics.Canvas):void");
    }

    public final void e(ViewGroup viewGroup, nvb nvbVar, wm0 wm0Var, xib xibVar) {
        int i;
        int i2 = this.k1;
        try {
            if (i2 == 2 && this.O) {
                sua suaVar = new sua(getContext(), 0);
                suaVar.b = 0.0f;
                suaVar.c = 1.5f;
                suaVar.c(this.W);
                suaVar.h = new mkc(this) {
                    public final e0c b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        e0c e0cVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                e0cVar.getClass();
                                e0cVar.W = f.floatValue();
                                yzb yzbVar = e0cVar.a;
                                if (yzbVar != null) {
                                    yzbVar.y(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                e0cVar.getClass();
                                e0cVar.M = f.floatValue();
                                yzb yzbVar2 = e0cVar.a;
                                if (yzbVar2 != null) {
                                    yzbVar2.s(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                e0cVar.h.i = f.floatValue();
                                yzb yzbVar3 = e0cVar.a;
                                if (yzbVar3 != null) {
                                    yzbVar3.G0(f.floatValue());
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
                float min2 = Math.min((i3 - i4) - i5, ((((ul.T1(this.U, 1.0f, this.g0.c) * ((float) this.S)) + ((float) (this.R - this.f))) / ((float) min)) * this.v1) + i4 + i5);
                sy5 I = sy5.I(viewGroup, nvbVar, this);
                I.q(suaVar);
                I.o(true);
                I.b(2131232116, fg6.M0(2131744319, null), new vzb(this, (byte) 1), false);
                I.Y(5);
                I.l0 = true;
                I.d0((-(this.w1 - min2)) + ul.M(18.0f), this.G0.top);
                I.c0();
                I.U(wm0Var, -xibVar.getX(), -xibVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 1 && this.F) {
                sua suaVar2 = new sua(getContext(), 0);
                suaVar2.b = 0.0f;
                suaVar2.c = 1.5f;
                suaVar2.c(this.M);
                suaVar2.h = new mkc(this) {
                    public final e0c b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        e0c e0cVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                e0cVar.getClass();
                                e0cVar.W = f.floatValue();
                                yzb yzbVar = e0cVar.a;
                                if (yzbVar != null) {
                                    yzbVar.y(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                e0cVar.getClass();
                                e0cVar.M = f.floatValue();
                                yzb yzbVar2 = e0cVar.a;
                                if (yzbVar2 != null) {
                                    yzbVar2.s(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                e0cVar.h.i = f.floatValue();
                                yzb yzbVar3 = e0cVar.a;
                                if (yzbVar3 != null) {
                                    yzbVar3.G0(f.floatValue());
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
                float min4 = Math.min((i6 - i7) - i8, ((((ul.T1(this.L, 1.0f, this.e0.c) * ((float) this.I)) + ((float) (this.J - this.f))) / ((float) min3)) * this.v1) + i7 + i8);
                sy5 I2 = sy5.I(viewGroup, nvbVar, this);
                I2.q(suaVar2);
                I2.o(true);
                I2.b(2131232116, fg6.M0(2131744083, null), new vzb(this, (byte) 2), false);
                I2.Y(5);
                I2.l0 = true;
                I2.d0((-(this.w1 - min4)) + ul.M(18.0f), this.y0.top);
                I2.c0();
                I2.U(wm0Var, -xibVar.getX(), -xibVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 0 && this.h != null) {
                sua suaVar3 = new sua(getContext(), 0);
                suaVar3.b = 0.0f;
                suaVar3.c = 1.5f;
                suaVar3.c(this.h.i);
                suaVar3.h = new mkc(this) {
                    public final e0c b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        e0c e0cVar = this.b;
                        Float f = (Float) obj;
                        switch (b) {
                            case 0:
                                e0cVar.getClass();
                                e0cVar.W = f.floatValue();
                                yzb yzbVar = e0cVar.a;
                                if (yzbVar != null) {
                                    yzbVar.y(f.floatValue());
                                    return;
                                }
                                return;
                            case 1:
                                e0cVar.getClass();
                                e0cVar.M = f.floatValue();
                                yzb yzbVar2 = e0cVar.a;
                                if (yzbVar2 != null) {
                                    yzbVar2.s(f.floatValue());
                                    return;
                                }
                                return;
                            default:
                                e0cVar.h.i = f.floatValue();
                                yzb yzbVar3 = e0cVar.a;
                                if (yzbVar3 != null) {
                                    yzbVar3.G0(f.floatValue());
                                    return;
                                }
                                return;
                        }
                    }
                };
                sy5 I3 = sy5.I(viewGroup, nvbVar, this);
                I3.q(suaVar3);
                I3.Y(5);
                I3.l0 = true;
                I3.d0(ul.M(18.0f), this.u0.top);
                I3.c0();
                I3.U(wm0Var, -xibVar.getX(), -xibVar.getY());
                performHapticFeedback(0, 1);
            } else if (i2 == 3 && (i = this.l1) >= 0) {
                ArrayList arrayList = this.s;
                if (i < arrayList.size()) {
                    zzb zzbVar = (zzb) arrayList.get(this.l1);
                    sua suaVar4 = new sua(getContext(), 0);
                    suaVar4.b = 0.0f;
                    suaVar4.c = 1.5f;
                    suaVar4.c(zzbVar.i);
                    suaVar4.h = new iy9(this, zzbVar, (byte) 19);
                    sy5 I4 = sy5.I(viewGroup, nvbVar, this);
                    I4.q(suaVar4);
                    I4.Y(5);
                    I4.l0 = true;
                    I4.d0(ul.M(18.0f), zzbVar.j.top);
                    I4.c0();
                    I4.U(wm0Var, -xibVar.getX(), -xibVar.getY());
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
            f = getVideoHeight() + ul.M(4.0f);
        } else {
            f = 0.0f;
        }
        float f5 = f3 + f;
        if (this.s.isEmpty()) {
            collageHeight = 0.0f;
        } else {
            collageHeight = getCollageHeight() + ul.M(4.0f);
        }
        float f6 = f5 + collageHeight;
        if (this.F) {
            f2 = getRoundHeight() + ul.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        float f7 = f6 + f2;
        if (this.O) {
            f4 = ul.M(4.0f) + getAudioHeight();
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
        return ul.W1(this.j0.c, ul.M(28.0f) + this.A1 + this.A1, getContentHeight());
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
        zzb zzbVar = this.h;
        if (zzbVar == null && !this.F) {
            long j7 = this.R;
            long k3 = Utilities.k(j7 + f, 0L, -(this.S - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.R = k3;
            float f5 = (float) (k3 - j7);
            this.T = Utilities.i(this.T - (f5 / ((float) this.S)), 1.0f, 0.0f);
            this.U = Utilities.i(this.U - (f5 / ((float) this.S)), 1.0f, 0.0f);
            yzb yzbVar = this.a;
            if (yzbVar != null) {
                yzbVar.D1(this.T);
                this.a.k1(this.U);
            }
        } else if (this.Q) {
            if (zzbVar != null) {
                float f6 = zzbVar.g;
                long j8 = zzbVar.e;
                f2 = ((float) j8) * f6;
                float f7 = zzbVar.h;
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
                yzb yzbVar2 = this.a;
                if (yzbVar2 != null) {
                    yzbVar2.D1(this.T);
                    this.a.k1(this.U);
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
                yzb yzbVar3 = this.a;
                if (yzbVar3 != null) {
                    yzbVar3.D1(this.T);
                    this.a.k1(this.U);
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
        yzb yzbVar4 = this.a;
        if (yzbVar4 != null) {
            yzbVar4.f2(this.R + (this.T * ((float) this.S)));
        }
        if (!this.n1) {
            yzb yzbVar5 = this.a;
            if (yzbVar5 != null) {
                yzbVar5.u0(true);
                zzb zzbVar2 = this.h;
                if (zzbVar2 != null) {
                    long j20 = this.R + (this.T * ((float) this.S));
                    float f17 = zzbVar2.h;
                    float f18 = (float) zzbVar2.e;
                    k2 = Utilities.k(j20, f17 * f18, zzbVar2.g * f18);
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
                yzb yzbVar6 = this.a;
                this.e = k2;
                yzbVar6.C(k2, false);
                return;
            } else if (!this.s1) {
                return;
            }
        }
        zzb zzbVar3 = this.h;
        if (zzbVar3 != null) {
            long j22 = this.R + (this.T * ((float) this.S));
            float f22 = zzbVar3.h;
            float f23 = (float) zzbVar3.e;
            k = Utilities.k(j22, f22 * f23, zzbVar3.g * f23);
            this.e = k;
        } else if (this.F && zzbVar3 != null) {
            long j23 = this.R + (this.T * ((float) this.S));
            float f24 = this.L;
            float f25 = (float) zzbVar3.e;
            k = Utilities.k(j23, f24 * f25, this.K * f25);
            this.e = k;
        } else {
            float f26 = this.T;
            k = Utilities.k(f26 * ((float) j5), this.S, 0L);
            this.e = k;
        }
        yzb yzbVar7 = this.a;
        if (yzbVar7 != null) {
            yzbVar7.C(k, false);
        }
    }

    public final void i(zzb zzbVar, float f) {
        long j;
        long k;
        long j2;
        long k2;
        long j3;
        long j4;
        long j5;
        long j6;
        if (zzbVar != null) {
            zzb zzbVar2 = this.w;
            if (zzbVar2 != zzbVar && zzbVar2 != null) {
                if (this.n == this.s.indexOf(zzbVar)) {
                    zzb zzbVar3 = this.w;
                    float f2 = (float) zzbVar3.e;
                    float f3 = zzbVar.h;
                    float f4 = (float) zzbVar.e;
                    float f5 = zzbVar.g;
                    long j7 = (f2 * 0.0f) - (f5 * f4);
                    float min = Math.min(f3 - f5, ((zzbVar3.h - zzbVar3.g) * f2) / f4);
                    long j8 = zzbVar.f;
                    long j9 = f;
                    long j10 = j8 + j9;
                    if (j10 > (f2 * 1.0f) - (f3 * f4)) {
                        zzb zzbVar4 = this.w;
                        float i = Utilities.i((((zzbVar4.h * ((float) zzbVar4.e)) - ((float) j8)) - ((float) j9)) / ((float) zzbVar.e), 1.0f, min);
                        zzbVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        zzbVar.g = i2;
                        zzb zzbVar5 = this.w;
                        float f6 = zzbVar5.h;
                        float f7 = (float) zzbVar5.e;
                        float f8 = zzbVar.h;
                        float f9 = (float) zzbVar.e;
                        long j11 = (f6 * f7) - (f8 * f9);
                        long j12 = (zzbVar5.g * f7) - (i2 * f9);
                        if (j11 < j12) {
                            j6 = j12;
                            j5 = j11;
                        } else {
                            j5 = j12;
                            j6 = j11;
                        }
                        zzbVar.f = Utilities.k(zzbVar.f + j9, j6, j5);
                        yzb yzbVar = this.a;
                        if (yzbVar != null) {
                            yzbVar.h1(zzbVar.g, zzbVar.a);
                            this.a.N1(zzbVar.h, zzbVar.a);
                        }
                    } else if (j10 < j7) {
                        zzb zzbVar6 = this.w;
                        float i3 = Utilities.i((((zzbVar6.g * ((float) zzbVar6.e)) - ((float) j8)) - ((float) j9)) / ((float) zzbVar.e), 1.0f - min, 0.0f);
                        zzbVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        zzbVar.h = i4;
                        zzb zzbVar7 = this.w;
                        float f10 = zzbVar7.h;
                        float f11 = (float) zzbVar7.e;
                        float f12 = (float) zzbVar.e;
                        long j13 = (f10 * f11) - (i4 * f12);
                        long j14 = (zzbVar7.g * f11) - (zzbVar.g * f12);
                        if (j13 < j14) {
                            j4 = j14;
                            j3 = j13;
                        } else {
                            j3 = j14;
                            j4 = j13;
                        }
                        zzbVar.f = Utilities.k(zzbVar.f + j9, j4, j3);
                        yzb yzbVar2 = this.a;
                        if (yzbVar2 != null) {
                            yzbVar2.h1(zzbVar.g, zzbVar.a);
                            this.a.N1(zzbVar.h, zzbVar.a);
                        }
                    } else {
                        zzbVar.f = j10;
                    }
                } else {
                    long j15 = zzbVar.f + f;
                    float f13 = (float) zzbVar.e;
                    zzbVar.f = Utilities.k(j15, ((float) getBaseDuration()) - (zzbVar.h * f13), (-zzbVar.g) * f13);
                }
            }
            invalidate();
            yzb yzbVar3 = this.a;
            if (yzbVar3 != null) {
                yzbVar3.a2(zzbVar.a, zzbVar.f);
            }
            if (!this.n1) {
                yzb yzbVar4 = this.a;
                if (yzbVar4 != null) {
                    yzbVar4.u0(true);
                    zzb zzbVar8 = this.w;
                    if (zzbVar8 != zzbVar && zzbVar8 != null) {
                        long j16 = zzbVar.f + (zzbVar.g * ((float) zzbVar.e));
                        float f14 = zzbVar8.h;
                        float f15 = (float) zzbVar8.e;
                        k2 = Utilities.k(j16, f14 * f15, zzbVar8.g * f15);
                    } else {
                        float f16 = zzbVar.g;
                        k2 = Utilities.k(f16 * ((float) j2), zzbVar.e, 0L);
                    }
                    zzb zzbVar9 = this.w;
                    if (zzbVar9 != zzbVar && zzbVar9 != null && Math.abs(this.e - k2) > 400) {
                        this.d1 = this.e;
                        this.c1.e(true, 1.0f);
                    }
                    yzb yzbVar5 = this.a;
                    this.e = k2;
                    yzbVar5.C(k2, false);
                    return;
                } else if (!this.s1) {
                    return;
                }
            }
            zzb zzbVar10 = this.w;
            if (zzbVar10 != zzbVar && zzbVar10 != null) {
                long j17 = zzbVar.f + (zzbVar.g * ((float) zzbVar.e));
                float f17 = zzbVar10.h;
                float f18 = (float) zzbVar10.e;
                k = Utilities.k(j17, f17 * f18, zzbVar10.g * f18);
                this.e = k;
            } else {
                float f19 = zzbVar.g;
                k = Utilities.k(f19 * ((float) j), zzbVar.e, 0L);
                this.e = k;
            }
            yzb yzbVar6 = this.a;
            if (yzbVar6 != null) {
                yzbVar6.C(k, false);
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
        zzb zzbVar = this.h;
        if (zzbVar == null) {
            long j7 = this.J;
            long k3 = Utilities.k(j7 + f, 0L, -(this.I - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.J = k3;
            float f2 = (float) (k3 - j7);
            this.K = Utilities.i(this.K - (f2 / ((float) this.I)), 1.0f, 0.0f);
            this.L = Utilities.i(this.L - (f2 / ((float) this.I)), 1.0f, 0.0f);
            yzb yzbVar = this.a;
            if (yzbVar != null) {
                yzbVar.l0(this.K);
                this.a.Y1(this.L);
            }
        } else if (this.H) {
            float f3 = zzbVar.h;
            float f4 = (float) zzbVar.e;
            float f5 = this.L;
            float f6 = (float) this.I;
            long j8 = (f3 * f4) - (f5 * f6);
            float f7 = zzbVar.g;
            float f8 = this.K;
            long j9 = (f7 * f4) - (f8 * f6);
            float min = Math.min(f5 - f8, ((f3 - f7) * f4) / f6);
            long j10 = this.J;
            long j11 = f;
            long j12 = j10 + j11;
            if (j12 > j8) {
                zzb zzbVar2 = this.h;
                float i = Utilities.i((((zzbVar2.h * ((float) zzbVar2.e)) - ((float) j10)) - ((float) j11)) / ((float) this.I), 1.0f, min);
                this.L = i;
                float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                this.K = i2;
                zzb zzbVar3 = this.h;
                float f9 = zzbVar3.h;
                float f10 = (float) zzbVar3.e;
                float f11 = this.L;
                float f12 = (float) this.I;
                long j13 = (f9 * f10) - (f11 * f12);
                long j14 = (zzbVar3.g * f10) - (i2 * f12);
                if (j13 < j14) {
                    j4 = j14;
                    j3 = j13;
                } else {
                    j3 = j14;
                    j4 = j13;
                }
                this.J = Utilities.k(this.J + j11, j4, j3);
                yzb yzbVar2 = this.a;
                if (yzbVar2 != null) {
                    yzbVar2.l0(this.K);
                    this.a.Y1(this.L);
                }
            } else if (j12 < j9) {
                zzb zzbVar4 = this.h;
                float i3 = Utilities.i((((zzbVar4.g * ((float) zzbVar4.e)) - ((float) j10)) - ((float) j11)) / ((float) this.I), 1.0f - min, 0.0f);
                this.K = i3;
                float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                this.L = i4;
                zzb zzbVar5 = this.h;
                float f13 = zzbVar5.h;
                float f14 = (float) zzbVar5.e;
                float f15 = (float) this.I;
                long j15 = (f13 * f14) - (i4 * f15);
                long j16 = (zzbVar5.g * f14) - (this.K * f15);
                if (j15 < j16) {
                    j2 = j16;
                    j = j15;
                } else {
                    j = j16;
                    j2 = j15;
                }
                this.J = Utilities.k(this.J + j11, j2, j);
                yzb yzbVar3 = this.a;
                if (yzbVar3 != null) {
                    yzbVar3.l0(this.K);
                    this.a.Y1(this.L);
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
        yzb yzbVar4 = this.a;
        if (yzbVar4 != null) {
            yzbVar4.Y0(this.J + (this.K * ((float) this.I)));
        }
        if (!this.n1) {
            yzb yzbVar5 = this.a;
            if (yzbVar5 != null) {
                yzbVar5.u0(true);
                zzb zzbVar6 = this.h;
                if (zzbVar6 != null) {
                    long j18 = this.J + (this.K * ((float) this.I));
                    float f17 = zzbVar6.h;
                    float f18 = (float) zzbVar6.e;
                    k2 = Utilities.k(j18, f17 * f18, zzbVar6.g * f18);
                } else {
                    float f19 = this.K;
                    k2 = Utilities.k(f19 * ((float) j6), this.I, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.d1 = this.e;
                    this.c1.e(true, 1.0f);
                }
                yzb yzbVar6 = this.a;
                this.e = k2;
                yzbVar6.C(k2, false);
                return;
            } else if (!this.s1) {
                return;
            }
        }
        zzb zzbVar7 = this.h;
        if (zzbVar7 != null) {
            long j19 = this.J + (this.K * ((float) this.I));
            float f20 = zzbVar7.h;
            float f21 = (float) zzbVar7.e;
            k = Utilities.k(j19, f20 * f21, zzbVar7.g * f21);
            this.e = k;
        } else {
            float f22 = this.K;
            k = Utilities.k(f22 * ((float) j5), this.I, 0L);
            this.e = k;
        }
        yzb yzbVar7 = this.a;
        if (yzbVar7 != null) {
            yzbVar7.C(k, false);
        }
    }

    public final void k() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        zzb zzbVar = this.h;
        long j = zzbVar.e;
        this.f = Utilities.k((((zzbVar.h + zzbVar.g) / 2.0f) * ((float) j)) - (((float) min) / 2.0f), j - min, 0L);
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
        zzb zzbVar;
        zzb zzbVar2 = this.h;
        ArrayList arrayList = this.s;
        if (zzbVar2 != null || this.O || !arrayList.isEmpty()) {
            long min = Math.min(getBaseDuration(), getMaxScrollDuration());
            float f2 = ((f - this.z1) - this.y1) / this.v1;
            zzb zzbVar3 = this.w;
            if (zzbVar3 != null) {
                j = (zzbVar3.g * ((float) zzbVar3.e)) + ((float) zzbVar3.f);
            } else {
                j = 0;
            }
            float f3 = f2 * ((float) min);
            if (zzbVar3 == null) {
                if (this.h == null) {
                    j = this.R;
                } else {
                    j = 0;
                }
            }
            long i = Utilities.i((f3 - ((float) j)) + ((float) this.f), (float) getBaseDuration(), 0.0f);
            zzb zzbVar4 = this.h;
            if (zzbVar4 != null) {
                float f4 = ((float) i) / ((float) zzbVar4.e);
                if (f4 < zzbVar4.g || f4 > zzbVar4.h) {
                    return false;
                }
            }
            if (this.w == null || (i >= 0 && i < (zzbVar.h - zzbVar.g) * ((float) zzbVar.e))) {
                if (this.O && zzbVar4 == null && arrayList.isEmpty()) {
                    float f5 = ((float) i) / ((float) this.S);
                    if (f5 < this.T || f5 > this.U) {
                        return false;
                    }
                }
                this.e = i;
                invalidate();
                yzb yzbVar = this.a;
                if (yzbVar != null) {
                    yzbVar.C(i, z);
                }
                dya dyaVar = this.e1;
                if (dyaVar != null) {
                    ul.r(dyaVar);
                    this.e1 = null;
                }
                if (z) {
                    dya dyaVar2 = new dya(this, i, (byte) 7);
                    this.e1 = dyaVar2;
                    ul.f3(dyaVar2, 150L);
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
        zzb zzbVar;
        long maxScrollDuration;
        if (TextUtils.equals(this.G, str)) {
            return;
        }
        c0c c0cVar = this.N;
        Long l = null;
        if (c0cVar != null) {
            c0cVar.a();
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
            if (getMeasuredWidth() > 0 && this.N == null && ((zzbVar = this.h) == null || zzbVar.e >= 1)) {
                String str2 = this.G;
                int i = this.w1;
                int i2 = this.z1;
                int i3 = (i - i2) - i2;
                int M = ul.M(38.0f);
                long j5 = this.I;
                if (j5 > 2) {
                    l = Long.valueOf(j5);
                }
                zzb zzbVar2 = this.h;
                if (zzbVar2 != null) {
                    maxScrollDuration = zzbVar2.e;
                } else {
                    maxScrollDuration = getMaxScrollDuration();
                }
                j3 = j4;
                z2 = false;
                z3 = true;
                this.N = new c0c(this, false, str2, i3, M, l, maxScrollDuration, -1L, -1L, new vzb(this, (byte) 0));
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
        zzb zzbVar = this.h;
        if (zzbVar == null) {
            str2 = null;
        } else {
            str2 = zzbVar.d;
        }
        if (TextUtils.equals(str2, str)) {
            return;
        }
        zzb zzbVar2 = this.h;
        if (zzbVar2 != null) {
            c0c c0cVar = zzbVar2.c;
            if (c0cVar != null) {
                c0cVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            zzb zzbVar3 = new zzb(this);
            this.h = zzbVar3;
            zzbVar3.b = z;
            zzbVar3.d = str;
            zzbVar3.e = j;
            zzbVar3.i = f;
            zzbVar3.a(false);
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
        this.M0.setTextSize(ul.M(12.0f));
        this.Q0.setTextSize(ul.M(12.0f));
        int M = ul.M(12.0f);
        this.z1 = M;
        int M2 = ul.M(5.0f);
        this.A1 = M2;
        setPadding(M, M2, ul.M(12.0f), ul.M(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.w1 = size;
        int M3 = ul.M(388.0f);
        this.x1 = M3;
        setMeasuredDimension(size, M3);
        int M4 = ul.M(10.0f);
        this.y1 = M4;
        this.v1 = (this.w1 - (M4 << 1)) - (this.z1 << 1);
        zzb zzbVar = this.h;
        if (zzbVar != null && zzbVar.d != null && zzbVar.c == null) {
            zzbVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                zzb zzbVar2 = (zzb) obj;
                if (zzbVar2.d != null && zzbVar2.c == null) {
                    zzbVar2.a(false);
                    zzbVar2.b();
                }
            }
        }
        if (this.P != null && this.b0 == null) {
            p();
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e0c.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        if (getMeasuredWidth() > 0) {
            if (this.b0 == null || this.a0) {
                this.b0 = new xzb(this, this.P, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.V = false;
                this.h0.e(true, 1.0f);
            }
        }
    }

    public final void q() {
        zzb zzbVar;
        ena enaVar = new ena((byte) 11);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, enaVar);
        if (arrayList.isEmpty()) {
            zzbVar = null;
        } else {
            zzbVar = (zzb) arrayList.get(0);
        }
        this.w = zzbVar;
        if (zzbVar != null) {
            long j = zzbVar.f;
        }
    }

    public void setCollage(ArrayList<ufb> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        c0c c0cVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            zzb zzbVar = (zzb) arrayList2.get(i);
            if (zzbVar != null && (c0cVar = zzbVar.c) != null) {
                c0cVar.a();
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
            xzb xzbVar = (xzb) arrayList3.get(i2);
            if (xzbVar != null) {
                xzbVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.i0.e(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                ufb ufbVar = arrayList.get(i3);
                if (ufbVar.K) {
                    zzb zzbVar2 = new zzb(this);
                    zzbVar2.a = i3;
                    zzbVar2.b = false;
                    zzbVar2.d = ufbVar.L.getAbsolutePath();
                    zzbVar2.e = ufbVar.h0;
                    zzbVar2.f = ufbVar.X;
                    zzbVar2.i = ufbVar.P;
                    zzbVar2.g = ufbVar.V;
                    zzbVar2.h = ufbVar.W;
                    zzbVar2.a(false);
                    zzbVar2.b();
                    arrayList2.add(zzbVar2);
                }
            }
        }
        q();
        this.n = 0;
    }

    public void setDelegate(yzb yzbVar) {
        this.a = yzbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e0c.setProgress(long):void");
    }

    public void setRoundNull(boolean z) {
        n(null, 0L, 0L, 0.0f, 0.0f, 0.0f, z);
    }

    public void setVideoLeft(float f) {
        zzb zzbVar = this.h;
        if (zzbVar == null) {
            return;
        }
        zzbVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        zzb zzbVar = this.h;
        if (zzbVar == null) {
            return;
        }
        zzbVar.h = f;
        invalidate();
    }
}
