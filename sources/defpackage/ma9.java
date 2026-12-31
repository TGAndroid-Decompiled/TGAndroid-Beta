package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Array;
import org.telegram.messenger.Utilities;
public final class ma9 extends View {
    public final float[] A0;
    public final un B0;
    public final un C0;
    public final un D0;
    public float E0;
    public float F0;
    public float G0;
    public final RectF H;
    public float H0;
    public final RectF I;
    public final RectF I0;
    public final RectF J;
    public float[] J0;
    private final Path K;
    public final oya K0;
    public final RectF L;
    public final oya L0;
    public final RectF M;
    public final int[] M0;
    public final RectF N;
    public final float[][] N0;
    public int O;
    public final Paint O0;
    public byte[] P;
    public int P0;
    private final Path Q;
    public float[] Q0;
    public final un R;
    public float[] R0;
    public final un S;
    public int S0;
    public final RectF T;
    public byte[] T0;
    public float U;
    public long U0;
    public boolean V;
    public Bitmap V0;
    public boolean W;
    public int W0;
    public long X0;
    public jx1 Y0;
    public boolean Z0;
    public final wue a;
    public boolean a0;
    public final Paint a1;
    public final Paint b;
    public boolean b0;
    public boolean b1;
    public final Paint c;
    public boolean c0;
    public boolean c1;
    public final Paint d;
    public boolean d0;
    public float d1;
    public final Paint e;
    public boolean e0;
    public boolean e1;
    public final vk8 f;
    public float f0;
    public boolean f1;
    public boolean g0;
    public int g1;
    public final wo h;
    public la9 h0;
    public float h1;
    public final RectF i0;
    public boolean i1;
    public final RectF j0;
    public final RectF k0;
    public final Paint l0;
    public final Paint m0;
    public bof n;
    public final Paint n0;
    public final Paint o0;
    public final un p0;
    public final un q0;
    public float r;
    public final un r0;
    public float s;
    public boolean s0;
    public float t0;
    public float u0;
    public float v0;
    public float w;
    private final Path w0;
    public boolean x;
    private final Path x0;
    public final nv8 y;
    private Path y0;
    public final Paint z0;

    public ma9(Context context, wue wueVar) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.s = 0.0f;
        this.w = 1.0f;
        this.x = false;
        this.y = new nv8(this, (byte) 22);
        this.H = new RectF();
        this.I = new RectF();
        this.J = new RectF();
        this.K = new Path();
        this.L = new RectF();
        this.M = new RectF();
        this.N = new RectF();
        this.Q = new Path();
        t43 t43Var = t43.h;
        this.R = new un(this, 0L, 340L, t43Var);
        this.S = new un(this, 0L, 340L, t43Var);
        this.T = new RectF();
        this.U = -1.0f;
        this.V = true;
        this.i0 = new RectF();
        this.j0 = new RectF();
        this.k0 = new RectF();
        this.l0 = new Paint(1);
        this.m0 = new Paint(1);
        this.n0 = new Paint(1);
        this.o0 = new Paint(1);
        this.p0 = new un(this, 0L, 340L, t43Var);
        this.q0 = new un(this, 0L, 220L, t43Var);
        this.r0 = new un(this, 0L, 260L, t43Var);
        this.v0 = 1.0f;
        this.w0 = new Path();
        this.x0 = new Path();
        this.z0 = new Paint(1);
        this.A0 = new float[8];
        this.B0 = new un(this, 0L, 160L, t43.g);
        this.C0 = new un(this, 0L, 260L, t43Var);
        this.D0 = new un(this, 0L, 200L, t43Var);
        this.I0 = new RectF();
        new Paint(1);
        this.J0 = new float[0];
        this.K0 = new oya(2400);
        this.L0 = new oya(2200);
        this.M0 = new int[6];
        this.N0 = (float[][]) Array.newInstance(Float.TYPE, 6, 0);
        this.O0 = new Paint(1);
        this.P0 = 625341585;
        this.Q0 = new float[0];
        this.R0 = new float[0];
        this.S0 = -1;
        this.a1 = new Paint(2);
        this.g1 = -1;
        this.a = wueVar;
        vk8 vk8Var = new vk8(12);
        this.f = vk8Var;
        vk8Var.f = this;
        vk8Var.setCallback(this);
        wo woVar = new wo(false, false, false);
        this.h = woVar;
        woVar.n(0.5f, 200L, t43Var);
        woVar.setCallback(this);
        woVar.w(pm.M(12.0f));
        woVar.x(pm.o());
        woVar.N = pm.q.x;
    }

    public static float c(int i) {
        int i2 = i * (-1640531535);
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144777);
        int i4 = (i3 ^ (i3 >>> 13)) * (-1028477379);
        return ((i4 ^ (i4 >>> 16)) >>> 8) / 1.6777216E7f;
    }

    public final void a(Canvas canvas, RectF rectF, float f) {
        Paint paint;
        Paint paint2;
        wo woVar;
        vk8 vk8Var;
        Paint paint3;
        byte b;
        byte b2;
        Paint paint4;
        int i;
        byte b3;
        float f2;
        float i2;
        boolean z;
        if (this.g0) {
            b(canvas, rectF, f);
            return;
        }
        int i3 = ave.Vf;
        wue wueVar = this.a;
        int u0 = ave.u0(i3, wueVar);
        Paint paint5 = this.b;
        paint5.setColor(u0);
        int u02 = ave.u0(ave.Wf, wueVar);
        Paint paint6 = this.c;
        paint6.setColor(u02);
        int i4 = ave.Tf;
        int u03 = ave.u0(i4, wueVar);
        wo woVar2 = this.h;
        woVar2.u(u03);
        int u04 = ave.u0(ave.Rf, wueVar);
        vk8 vk8Var2 = this.f;
        vk8Var2.a.setColor(u04);
        int u05 = ave.u0(ave.Sf, wueVar);
        Paint paint7 = this.d;
        paint7.setColor(u05);
        int u06 = ave.u0(i4, wueVar);
        Paint paint8 = this.e;
        paint8.setColor(u06);
        int V1 = (int) pm.V1(rectF.left + pm.M(11.33f), rectF.right - pm.M(11.33f), Utilities.l(this.s));
        int V12 = (int) pm.V1(rectF.left + pm.M(11.33f), rectF.right - pm.M(11.33f), Utilities.l(this.w));
        int measuredWidth = getMeasuredWidth() - pm.M(27.0f);
        if (this.O == measuredWidth) {
            paint = paint6;
            paint2 = paint5;
            woVar = woVar2;
            vk8Var = vk8Var2;
            paint3 = paint8;
        } else {
            int M = measuredWidth / pm.M(3.0f);
            int M2 = pm.M(2.0f);
            int M3 = pm.M(12.0f);
            paint = paint6;
            byte b4 = Byte.MAX_VALUE;
            paint2 = paint5;
            byte b5 = Byte.MIN_VALUE;
            woVar = woVar2;
            int i5 = 0;
            while (true) {
                vk8Var = vk8Var2;
                if (i5 >= M) {
                    break;
                }
                byte[] bArr = this.P;
                if (bArr == null) {
                    i = i5;
                    paint4 = paint8;
                    b3 = 0;
                } else {
                    paint4 = paint8;
                    i = i5;
                    b3 = bArr[(int) ((i5 / M) * bArr.length)];
                }
                b4 = (byte) Math.min((int) b4, (int) b3);
                b5 = (byte) Math.max((int) b5, (int) b3);
                i5 = i + 1;
                vk8Var2 = vk8Var;
                paint8 = paint4;
            }
            paint3 = paint8;
            this.Q.rewind();
            int i6 = 0;
            while (i6 < M) {
                byte[] bArr2 = this.P;
                if (bArr2 == null) {
                    b = b4;
                    b2 = 0;
                } else {
                    b = b4;
                    b2 = bArr2[(int) ((i6 / M) * bArr2.length)];
                }
                float Y1 = pm.Y1(Utilities.l((b2 - b) / (b5 - b)), M2, M3);
                float M4 = pm.M(3.0f) * i6;
                RectF rectF2 = pm.P;
                rectF2.set(M4, (-Y1) / 2.0f, pm.M(2.0f) + M4, Y1 / 2.0f);
                this.Q.addRoundRect(rectF2, pm.M(1.0f), pm.M(1.0f), Path.Direction.CW);
                i6++;
                b4 = b;
                M2 = M2;
                M3 = M3;
            }
            this.O = measuredWidth;
        }
        canvas.save();
        this.K.rewind();
        this.K.addRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.K);
        Paint paint9 = paint;
        canvas.drawRect(rectF.left, rectF.top, V1 - pm.M(1.33f), rectF.bottom, paint9);
        canvas.drawRect(pm.M(1.33f) + V12, rectF.top, rectF.right, rectF.bottom, paint9);
        canvas.save();
        canvas.translate(rectF.left + pm.M(14.0f), rectF.centerY());
        int i7 = ave.Sf;
        paint7.setColor(ave.q1(0.3f, ave.u0(i7, wueVar)));
        canvas.drawPath(this.Q, paint7);
        canvas.restore();
        float f3 = V1;
        float f4 = V12;
        canvas.drawRect(f3, rectF.top, f4, rectF.bottom, paint2);
        if (this.d0) {
            i2 = this.f0;
        } else {
            bof bofVar = this.n;
            if (bofVar != null) {
                f2 = ((float) bofVar.S()) / ((float) this.n.U());
            } else {
                f2 = 1.0f;
            }
            i2 = Utilities.i(f2, this.w, this.s);
        }
        float i8 = Utilities.i(pm.V1(rectF.left + pm.M(13.0f), rectF.right - pm.M(14.0f), i2), f4, f3);
        if (i8 < f4) {
            canvas.save();
            canvas.clipRect(i8, rectF.top, f4, rectF.bottom);
            canvas.translate(rectF.left + pm.M(14.0f), rectF.centerY());
            if (this.x && i2 < this.s && !this.d0) {
                paint7.setColor(ave.u0(ave.Tf, wueVar));
            } else {
                paint7.setColor(ave.u0(i7, wueVar));
            }
            canvas.drawPath(this.Q, paint7);
            canvas.restore();
        }
        if (i8 > f3) {
            canvas.save();
            canvas.clipRect(f3, rectF.top, i8, rectF.bottom);
            canvas.translate(rectF.left + pm.M(14.0f), rectF.centerY());
            if (!g() && !this.x && !this.d0) {
                paint7.setColor(ave.u0(i7, wueVar));
            } else {
                paint7.setColor(ave.u0(ave.Tf, wueVar));
            }
            canvas.drawPath(this.Q, paint7);
            canvas.restore();
        }
        float centerY = rectF.centerY() + pm.M(5.33f);
        RectF rectF3 = this.J;
        rectF3.set(V1 - pm.M(7.0f), rectF.centerY() - pm.M(5.33f), V1 - pm.M(5.33f), centerY);
        Paint paint10 = paint3;
        canvas.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.width() / 2.0f, paint10);
        rectF3.set(pm.M(5.33f) + V12, rectF.centerY() - pm.M(5.33f), pm.M(7.0f) + V12, rectF.centerY() + pm.M(5.33f));
        canvas.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.width() / 2.0f, paint10);
        this.M.set(V1 - pm.M(24.0f), 0.0f, pm.M(6.0f) + V1, getHeight());
        this.N.set(V12 - pm.M(6.0f), 0.0f, pm.M(24.0f) + V12, getHeight());
        float e = this.S.e(!this.d0);
        if (e > 0.0f) {
            float c = (int) (woVar.c() + pm.M(30.0f));
            if (c <= (V12 - V1) - pm.M(8.0f)) {
                z = true;
            } else {
                z = false;
            }
            float e2 = this.R.e(z);
            float V13 = pm.V1(pm.M(24.0f), c, e2);
            float f5 = V1 + V12;
            float M5 = pm.M(20.0f) / 2.0f;
            float centerY2 = rectF.centerY() + M5;
            RectF rectF4 = this.I;
            rectF4.set((f5 - V13) / 2.0f, rectF.centerY() - M5, (f5 + V13) / 2.0f, centerY2);
            int alpha = paint9.getAlpha();
            paint9.setAlpha((int) (alpha * e));
            canvas.drawRoundRect(rectF4, rectF4.height() / 2.0f, rectF4.height() / 2.0f, paint9);
            paint9.setAlpha(alpha);
            RectF rectF5 = this.L;
            rectF5.set(rectF4);
            rectF5.inset(-pm.M(6.0f), -pm.M(6.0f));
            canvas.save();
            int M6 = pm.M(12.0f);
            canvas.translate(pm.V1(rectF4.centerX() - (M6 / 2.0f), rectF4.left + pm.M(6.0f), e2), rectF4.centerY());
            vk8 vk8Var3 = vk8Var;
            vk8Var3.setBounds(0, (-M6) / 2, M6, M6 / 2);
            vk8Var3.g = (int) (e * 255.0f);
            vk8Var3.draw(canvas);
            canvas.restore();
            if (e2 > 0.0f) {
                canvas.save();
                canvas.translate(rectF4.left + pm.M(21.66f), rectF4.centerY() - pm.M(1.0f));
                wo woVar3 = woVar;
                woVar3.setBounds(-1, -1, 1, 1);
                woVar3.C = (int) (e2 * 255.0f * e);
                woVar3.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
    }

    public final void b(android.graphics.Canvas r85, android.graphics.RectF r86, float r87) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma9.b(android.graphics.Canvas, android.graphics.RectF, float):void");
    }

    public final void d(int i) {
        for (int i2 = 0; i2 < 18; i2++) {
            int i3 = ((18 * i) + i2) * 10;
            this.J0[i3 + 9] = h() - 0.5f;
            float[] fArr = this.J0;
            fArr[i3 + 5] = 0.0f;
            fArr[i3 + 4] = 1.0f;
            fArr[i3 + 6] = Float.NaN;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        boolean z = this.g0;
        if (z && !this.V) {
            float f = this.U;
            if (f >= 0.0f) {
                a(canvas, this.T, f);
                return;
            }
        }
        if (this.V) {
            if (z) {
                RectF rectF = this.i0;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                a(canvas, rectF, 1.0f);
                return;
            }
            a(canvas, this.H, 1.0f);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        float i;
        bof bofVar;
        bof bofVar2;
        bof bofVar3;
        int i2;
        float f;
        float f2 = 1.0f;
        if (this.g0) {
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.V0 == null && !this.Z0) {
                if (actionMasked == 0) {
                    RectF rectF = this.j0;
                    if (y >= rectF.top - pm.M(10.0f) && y <= rectF.bottom + pm.M(10.0f) && x >= rectF.left - pm.M(8.0f) && x <= rectF.right + pm.M(8.0f)) {
                        this.d1 = x;
                        this.f1 = false;
                        this.g1 = -1;
                        float M = pm.M(10.0f) / 2.0f;
                        float f3 = this.F0 + M;
                        float abs = Math.abs(x - (this.E0 - M));
                        float abs2 = Math.abs(x - f3);
                        if (Math.min(abs, abs2) < pm.M(22.0f) && !this.I0.contains(x, y)) {
                            if (abs <= abs2) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            this.g1 = i2;
                            if (i2 == 0) {
                                f = this.E0;
                            } else {
                                f = this.F0;
                            }
                            this.h1 = x - f;
                            this.s0 = true;
                            this.i1 = g();
                            setPlaying(false);
                            la9 la9Var = this.h0;
                            if (la9Var != null) {
                                ((hx1) la9Var).a(true);
                            }
                            try {
                                performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        } else {
                            this.c0 = true;
                        }
                        this.e1 = true;
                        if (getParent() != null) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        invalidate();
                        return true;
                    }
                } else if (actionMasked == 2) {
                    if (this.e1) {
                        float max = Math.max(1.0f, this.H0 - this.G0);
                        if (this.s0) {
                            float max2 = Math.max(1.0f / Math.max(1.0f, this.r), pm.M(40.0f) / max);
                            float f4 = x - this.h1;
                            if (this.g1 == 0) {
                                this.s = Utilities.i(((f4 + pm.M(4.0f)) - this.G0) / max, this.w - max2, 0.0f);
                            } else {
                                this.w = Utilities.i(((f4 - pm.M(4.0f)) - this.G0) / max, 1.0f, this.s + max2);
                            }
                            i(true);
                            invalidate();
                            return true;
                        }
                        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                        if (!this.f1 && Math.abs(x - this.d1) > scaledTouchSlop) {
                            this.c0 = false;
                            this.f1 = true;
                            this.d0 = true;
                            this.e0 = g();
                            bof bofVar4 = this.n;
                            if (bofVar4 != null) {
                                bofVar4.t0(false);
                            }
                        }
                        if (this.f1) {
                            this.f0 = Utilities.i((x - this.G0) / max, this.w, this.s);
                            bof bofVar5 = this.n;
                            if (bofVar5 != null && bofVar5.U() > 0) {
                                this.n.p0(this.f0 * ((float) bofVar3.U()), false);
                            }
                            this.x = true;
                            invalidate();
                            return true;
                        }
                        return true;
                    }
                } else if (actionMasked != 1 && actionMasked != 3) {
                    return this.e1;
                } else {
                    if (this.e1) {
                        if (this.s0) {
                            this.s0 = false;
                            bof bofVar6 = this.n;
                            if (bofVar6 != null && bofVar6.U() > 0) {
                                this.n.p0(this.s * ((float) bofVar2.U()), false);
                            }
                            if (this.i1) {
                                setPlaying(true);
                            }
                            la9 la9Var2 = this.h0;
                            if (la9Var2 != null) {
                                ((hx1) la9Var2).a(false);
                            }
                        } else if (this.f1) {
                            this.d0 = false;
                            if (this.e0 && (bofVar = this.n) != null) {
                                bofVar.t0(true);
                                nv8 nv8Var = this.y;
                                pm.r(nv8Var);
                                pm.i3(nv8Var, 16L);
                            }
                        } else if (actionMasked == 1) {
                            setPlaying(!g());
                        }
                        i(true);
                        this.e1 = false;
                        this.f1 = false;
                        this.c0 = false;
                        invalidate();
                        return true;
                    }
                }
            } else if (actionMasked != 0) {
                return this.e1;
            }
            return false;
        }
        boolean contains = this.L.contains(motionEvent.getX(), motionEvent.getY());
        RectF rectF2 = this.M;
        if (!contains && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
            z = true;
        } else {
            z = false;
        }
        RectF rectF3 = this.N;
        if (!contains && rectF3.contains(motionEvent.getX(), motionEvent.getY())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!contains && !z && !z2 && motionEvent.getX() > rectF2.right && motionEvent.getX() < rectF3.left) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (motionEvent.getAction() == 0) {
            this.c0 = contains;
            this.a0 = z;
            this.b0 = z2;
            if (z || z2) {
                this.e0 = g();
                setPlaying(false);
            }
            this.d0 = z3;
            if (z3) {
                this.e0 = g();
                bof bofVar7 = this.n;
                if (bofVar7 != null) {
                    f2 = ((float) bofVar7.S()) / ((float) this.n.U());
                }
                this.f0 = f2;
                setPlaying(false);
            }
            if (getParent() != null && (this.c0 || this.a0 || this.b0 || this.d0)) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        } else if (motionEvent.getAction() == 2) {
            boolean z4 = this.a0;
            RectF rectF4 = this.H;
            if (z4) {
                this.s = Utilities.i(pm.B1(motionEvent.getX(), rectF4.left + pm.M(11.33f), rectF4.right - pm.M(11.33f)), Utilities.l(this.w - Math.max(1.0f / this.r, pm.M(30.0f) / (rectF4.width() - pm.M(22.66f)))), 0.0f);
                invalidate();
            } else if (this.b0) {
                this.w = Utilities.i(pm.B1(motionEvent.getX(), rectF4.left + pm.M(11.33f), rectF4.right - pm.M(11.33f)), 1.0f, Utilities.l(Math.max(1.0f / this.r, pm.M(30.0f) / (rectF4.width() - pm.M(22.66f))) + this.s));
                invalidate();
            } else if (this.d0) {
                bof bofVar8 = this.n;
                if (bofVar8 != null) {
                    this.f0 = Utilities.i(pm.B1(motionEvent.getX(), rectF4.left + pm.M(11.33f), rectF4.right - pm.M(11.33f)), this.w, this.s);
                    bofVar8.p0(i * ((float) this.n.U()), false);
                }
                invalidate();
            }
            this.h.t(pm.h0(Math.round(Math.max(1.0f, (this.w - this.s) * this.r)), false, false), false, true);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && this.c0) {
                setPlaying(!g());
            } else if (this.a0 && this.x) {
                bof bofVar9 = this.n;
                if (bofVar9 != null) {
                    bofVar9.p0(this.s * ((float) bofVar9.U()), false);
                }
                setPlaying(true);
            } else if (this.b0 && this.x) {
                bof bofVar10 = this.n;
                if (bofVar10 != null) {
                    bofVar10.p0(Math.max(this.s * ((float) bofVar10.U()), (this.w * ((float) this.n.U())) - 1500), false);
                }
                setPlaying(true);
            } else if (this.d0 && !g()) {
                setPlaying(true);
            }
            this.c0 = false;
            this.a0 = false;
            this.b0 = false;
            this.d0 = false;
        }
        if (this.c0 || this.a0 || this.b0 || this.d0 || super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final boolean e(int i) {
        int u0 = ave.u0(ave.Je, this.a);
        int green = Color.green(i) * 6;
        int blue = (Color.blue(i) + (green + (Color.red(i) * 3))) / 10;
        int green2 = Color.green(u0) * 6;
        if (blue > ((Color.blue(u0) + (green2 + (Color.red(u0) * 3))) / 10) + 40) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        if (pm.B(ave.u0(ave.X5, this.a)) < 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        bof bofVar = this.n;
        if (bofVar != null && bofVar.c0()) {
            return true;
        }
        return false;
    }

    public float getAudioLeft() {
        return this.s;
    }

    public long getAudioLeftMs() {
        return this.s * ((float) getDuration());
    }

    public float getAudioRight() {
        return this.w;
    }

    public long getAudioRightMs() {
        return this.w * ((float) getDuration());
    }

    public long getDuration() {
        bof bofVar = this.n;
        if (bofVar == null) {
            return 0L;
        }
        return bofVar.U();
    }

    public double getNewDuration() {
        return ((this.w - this.s) * ((float) getDuration())) / 1000.0d;
    }

    public String getTrimBubbleText() {
        float f = this.r;
        return pm.h0((int) Math.floor(this.s * f), false, false) + " - " + pm.h0(Math.round(f * this.w), false, false);
    }

    public float getTrimHandleX() {
        float M = pm.M(10.0f);
        if (this.g1 == 1) {
            return (M / 2.0f) + this.F0;
        }
        return this.E0 - (M / 2.0f);
    }

    public float getTrimProgress() {
        return this.p0.c;
    }

    public float getTrimWindowCenterX() {
        return this.t0;
    }

    public float getTrimWindowTop() {
        return this.u0;
    }

    public final float h() {
        int i = this.P0;
        int i2 = i ^ (i << 13);
        int i3 = i2 ^ (i2 >>> 17);
        int i4 = i3 ^ (i3 << 5);
        this.P0 = i4;
        return (i4 >>> 8) / 1.6777216E7f;
    }

    public final void i(boolean z) {
        int round;
        if (!this.g0) {
            return;
        }
        if (this.n != null && (g() || (this.x && this.f != null && ((float) this.n.S()) > (this.s * ((float) this.n.U())) + 30.0f && ((float) this.n.S()) < (this.w * ((float) this.n.U())) - 60.0f))) {
            round = (int) Math.floor(Math.max(0.0f, ((float) this.n.S()) - (this.s * ((float) this.n.U()))) / 1000.0f);
        } else {
            round = Math.round(Math.max(1.0f, (this.w - this.s) * this.r));
        }
        boolean z2 = false;
        String h0 = pm.h0(round, false, false);
        if (z && !rf6.a0) {
            z2 = true;
        }
        this.h.t(h0, z2, true);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = pm.M(32.0f);
        this.H.set(0.0f, (getHeight() - M) / 2.0f, getWidth(), (getHeight() + M) / 2.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float M = pm.M(32.0f);
        this.H.set(0.0f, (getMeasuredHeight() - M) / 2.0f, getMeasuredWidth(), (getMeasuredHeight() + M) / 2.0f);
    }

    public void setAllowDraw(boolean z) {
        this.U = -1.0f;
        if (this.V != z) {
            this.V = z;
            invalidate();
        }
    }

    public void setNewContentAlpha(float f) {
        if (this.v0 != f) {
            this.v0 = f;
            invalidate();
        }
    }

    public void setNewStyle(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        if (z) {
            wo woVar = this.h;
            woVar.w(pm.M(14.0f));
            woVar.x(pm.o());
            woVar.n(0.35f, 260L, t43.h);
            this.f.h = 260.0f;
        }
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.n0;
        paint.setStyle(style);
        paint.setStrokeWidth(pm.M(2.0f));
        Paint paint2 = this.o0;
        paint2.setStyle(style);
        paint2.setStrokeWidth(pm.M(1.5f));
        paint2.setColor(-1);
        invalidate();
    }

    public void setNewStyleDelegate(la9 la9Var) {
        this.h0 = la9Var;
    }

    public void setPlaying(boolean z) {
        bof bofVar;
        if (this.W) {
            z = false;
        }
        bof bofVar2 = this.n;
        if (bofVar2 != null) {
            float S = ((float) bofVar2.S()) / ((float) this.n.U());
            if (S < this.s || S > this.w || (this.g0 && z && this.n.S() >= (this.w * ((float) this.n.U())) - 60)) {
                this.n.p0(this.s * ((float) bofVar.U()), false);
            }
            this.n.t0(z);
        }
        this.f.a(z, true);
        if (this.g0) {
            if (z) {
                this.x = true;
            }
            i(true);
        }
        nv8 nv8Var = this.y;
        pm.r(nv8Var);
        if (z) {
            pm.i3(nv8Var, 16L);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.h != drawable && this.f != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
