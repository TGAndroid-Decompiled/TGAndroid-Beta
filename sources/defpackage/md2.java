package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class md2 implements ss7 {
    public int H;
    public int I;
    public final ImageReceiver J;
    public iqb K;
    public fyb L;
    public long M;
    public AnimatorSet N;
    public float O;
    public float P;
    public boolean Q;
    public boolean R;
    public float S;
    public long T;
    public float U;
    public boolean V;
    public float W;
    public final View X;
    public long Y;
    public boolean Z;
    public int a;
    public boolean a0;
    public int b;
    public final boolean b0;
    public int c;
    public ro1 c0;
    public float d;
    public long d0;
    public final Paint e;
    public jr1 e0;
    public final TextPaint f;
    public boolean f0;
    public final ly2 g0;
    public final TextPaint h;
    public final int[] h0;
    public final int i0;
    public final int j0;
    public final int k0;
    public final long l0;
    public final long m0;
    public final Paint n;
    public final wue n0;
    public final qca o0;
    public en p0;
    public wq4 q0;
    Path r;
    public int r0;
    public StaticLayout s;
    public int s0;
    public float t0;
    public StaticLayout w;
    public StaticLayout x;
    public int y;

    public md2(int i, View view, long j, int i2, int i3, long j2, wue wueVar) {
        Paint paint = new Paint(1);
        this.e = paint;
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.h = textPaint2;
        Paint paint2 = new Paint(1);
        this.n = paint2;
        this.r = new Path();
        this.M = 0L;
        this.f0 = true;
        ly2 ly2Var = new ly2(null, null, true);
        this.g0 = ly2Var;
        this.h0 = new int[3];
        this.t0 = 1.0f;
        this.X = view;
        this.i0 = i;
        this.m0 = j;
        this.j0 = i2;
        this.k0 = i3;
        this.l0 = j2;
        this.b0 = gg7.w1(i).z2(j);
        this.n0 = wueVar;
        this.o0 = new qca(wueVar);
        this.J = new ImageReceiver(view);
        paint.setStrokeWidth(pm.O(2.8f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        ly2Var.y = 3;
        ly2Var.G = (byte) 1;
        ly2Var.e = textPaint;
        textPaint.setTextSize(pm.M(13.0f));
        textPaint.setTypeface(pm.o());
        textPaint2.setTextSize(pm.M(14.0f));
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public static qub c(long j, int i, int i2, boolean z, int[] iArr) {
        ArrayList Y0;
        qub c;
        qub c2;
        gg7 w1 = gg7.w1(l5.a(zhf.w0).a);
        SparseArray sparseArray = w1.w;
        iArr[0] = 0;
        iArr[1] = i;
        iArr[2] = i2;
        if (i2 != 0) {
            mf7 mf7Var = (mf7) w1.O0.get(i2);
            if (mf7Var != null) {
                Y0 = mf7Var.k;
            } else {
                return null;
            }
        } else {
            Y0 = w1.Y0(i);
        }
        for (int i3 = 0; i3 < Y0.size(); i3++) {
            qub qubVar = (qub) Y0.get(i3);
            iqb O0 = w1.O0(Long.valueOf(-qubVar.id));
            if (O0 != null && qubVar.id != j && qubVar.unread_count > 0 && nth.x(qubVar) && !O0.megagroup && !w1.K2(qubVar.id, false) && w1.I1(O0.restriction_reason) == null) {
                return qubVar;
            }
        }
        if (z) {
            if (i2 != 0) {
                for (int i4 = 0; i4 < w1.L0.size(); i4++) {
                    int i5 = ((mf7) w1.L0.get(i4)).a;
                    if (i2 != i5 && (c2 = c(j, i, i5, false, iArr)) != null) {
                        iArr[0] = 1;
                        return c2;
                    }
                }
            }
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                int keyAt = sparseArray.keyAt(i6);
                if (i != keyAt && (c = c(j, keyAt, 0, false, iArr)) != null) {
                    iArr[0] = 1;
                    return c;
                }
            }
            return null;
        }
        return null;
    }

    public final void a(Canvas canvas, jr1 jr1Var, float f, float f2) {
        float f3;
        int i;
        float f4;
        float f5;
        TextPaint textPaint;
        RectF rectF;
        float f6;
        int i2;
        float f7;
        ly2 ly2Var;
        float f8;
        int i3;
        int i4;
        float f9;
        Paint paint;
        int i5;
        float f10;
        float f11;
        float f12;
        float f13;
        TextPaint textPaint2;
        ImageReceiver imageReceiver;
        float f14;
        float f15;
        RectF rectF2;
        float A;
        int i6;
        int u0;
        fyb fybVar;
        int u02;
        Canvas canvas2 = canvas;
        wue wueVar = this.n0;
        ly2 ly2Var2 = this.g0;
        RectF rectF3 = ly2Var2.f;
        if (this.e0 != jr1Var) {
            this.e0 = jr1Var;
            en enVar = this.p0;
            if (enVar != null) {
                enVar.b(jr1Var);
            }
        }
        ly2Var2.F = jr1Var;
        float M = pm.M(110.0f) * f;
        if (M < pm.M(8.0f)) {
            return;
        }
        if (f < 0.2f) {
            f3 = 5.0f * f * f2;
        } else {
            f3 = f2;
        }
        try {
            if (this.q0 != null && (fybVar = this.L) != null && fybVar.id == 1 && (u02 = ave.u0(ave.ld, wueVar)) != this.r0) {
                this.r0 = u02;
                this.q0.a(u02);
            }
            if (this.p0 != null && (u0 = ave.u0(ave.Tc, wueVar)) != this.s0) {
                this.s0 = u0;
                this.p0.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (ave.h1(wueVar)) {
            i = ave.Ca;
        } else {
            i = ave.Tc;
        }
        int u03 = ave.u0(i, wueVar);
        TextPaint textPaint3 = this.f;
        textPaint3.setColor(u03);
        Paint paint2 = this.e;
        paint2.setColor(u03);
        this.h.setColor(ave.u0(ave.Ge, wueVar));
        int alpha = textPaint3.getAlpha();
        int alpha2 = paint2.getAlpha();
        this.t0 = f3;
        int i7 = (int) (alpha * f3);
        textPaint3.setAlpha(i7);
        int i8 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if ((i8 >= 0 && this.U < 1.0f) || (f < 1.0f && this.U == 1.0f)) {
            f4 = 1.0f;
            f5 = f3;
            long currentTimeMillis = System.currentTimeMillis();
            textPaint = textPaint3;
            if (currentTimeMillis - this.T > 100) {
                try {
                    jr1Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                this.T = currentTimeMillis;
            }
            this.U = f;
        } else {
            f4 = 1.0f;
            f5 = f3;
            textPaint = textPaint3;
        }
        boolean z = this.Q;
        if (i8 == 0) {
            if (!z) {
                this.Q = true;
                this.R = true;
                d(true, jr1Var);
                this.Y = System.currentTimeMillis();
            }
        } else if (z) {
            this.Q = false;
            d(false, jr1Var);
        }
        float f16 = this.c / 2.0f;
        float f17 = this.P * (-pm.M(4.0f));
        if (this.V) {
            M -= f17;
        }
        float f18 = M;
        float f19 = f18 / 2.0f;
        float z2 = loa.z(f19 - (pm.M(16.0f) * f), pm.M(4.0f), this.d, 0.0f);
        float max = (f4 - this.O) * ((Math.max(0.0f, Math.min(this.d * f, f19 - (pm.M(8.0f) * f))) * 2.0f) - pm.N(16.0f));
        float f20 = this.O;
        float M2 = (pm.M(56.0f) * f20) + max;
        int i9 = (f20 > f4 ? 1 : (f20 == f4 ? 0 : -1));
        qca qcaVar = this.o0;
        if (i9 >= 0 && !this.V) {
            f9 = f18;
            ly2Var = ly2Var2;
            rectF = rectF3;
            f8 = M2;
            i5 = alpha2;
            i4 = i7;
            paint = paint2;
        } else {
            float f21 = -f18;
            rectF = rectF3;
            RectF rectF4 = pm.P;
            rectF4.set(f16 - z2, f21, z2 + f16, (this.O * (pm.M(56.0f) + f21)) + ((f4 - this.O) * (-pm.M(8.0f))));
            if (this.O > 0.0f && !this.V) {
                float M3 = pm.M(16.0f) * this.O;
                rectF4.inset(M3, M3);
                f6 = f4 - this.O;
            } else {
                f6 = f4;
            }
            if (this.a0) {
                this.r.reset();
                float width = rectF4.width() * 0.2f;
                float width2 = rectF4.width() * 0.1f;
                float width3 = rectF4.width() * 0.03f;
                i2 = i7;
                float f22 = width2 / 2.0f;
                float height = rectF4.height() - width2;
                f7 = f21;
                ly2Var = ly2Var2;
                this.r.moveTo(rectF4.right, rectF4.top + width + width2);
                float f23 = -width;
                this.r.rQuadTo(0.0f, f23, f23, f23);
                float f24 = width * 2.0f;
                float f25 = f22 * 2.0f;
                f8 = M2;
                this.r.rLineTo((((-(rectF4.width() - f24)) / 2.0f) + f25) - width3, 0.0f);
                float f26 = -f22;
                float f27 = f26 / 2.0f;
                float f28 = f26 * 2.0f;
                i3 = alpha2;
                float f29 = (-width2) / 2.0f;
                this.r.rQuadTo(f27, 0.0f, f28, f29);
                this.r.rQuadTo(f27, f29, f28, f29);
                this.r.rLineTo(((-(rectF4.width() - f24)) / 2.0f) + f25 + width3, 0.0f);
                this.r.rQuadTo(f23, 0.0f, f23, width);
                this.r.rLineTo(0.0f, (height + width2) - f24);
                this.r.rQuadTo(0.0f, width, width, width);
                this.r.rLineTo(rectF4.width() - f24, 0.0f);
                this.r.rQuadTo(width, 0.0f, width, f23);
                this.r.rLineTo(0.0f, -(height - f24));
                this.r.close();
                canvas2.drawPath(this.r, qcaVar.b(this.t0, 1));
            } else {
                i2 = i7;
                f7 = f21;
                ly2Var = ly2Var2;
                f8 = M2;
                i3 = alpha2;
                float f30 = this.d;
                canvas2.drawRoundRect(rectF4, f30, f30, qcaVar.b(this.t0 * f6, 1));
            }
            float f31 = f4;
            float A2 = of4.A(f31, f, pm.M(8.0f), f7 + pm.M(24.0f)) - (pm.M(36.0f) * this.O);
            canvas2.save();
            rectF4.inset(pm.M(f31), pm.M(f31));
            canvas2.clipRect(rectF4);
            float f32 = this.O;
            if (f32 > 0.0f) {
                paint2.setAlpha((int) ((f31 - f32) * 255.0f));
            }
            canvas2.save();
            float M4 = (pm.M(24.0f) * f) / pm.O(24.0f);
            canvas2.scale(M4, M4, f16, A2 - pm.M(20.0f));
            canvas2.translate(f16 - pm.N(12.0f), A2 - pm.M(12.0f));
            i4 = i2;
            f9 = f18;
            canvas2.drawLine(pm.O(12.5f), pm.O(4.0f), pm.O(12.5f), pm.O(22.0f), paint2);
            canvas.drawLine(pm.O(3.5f), pm.O(12.0f), pm.O(12.5f), pm.O(3.5f), paint2);
            canvas2 = canvas;
            canvas2.drawLine(pm.O(21.5f), pm.O(12.0f), pm.O(12.5f), pm.O(3.5f), paint2);
            canvas2.restore();
            if (this.V) {
                float i10 = os2.i(f7 - pm.M(2.0f), this.O, (1.0f - this.O) * (((-pm.M(8.0f)) - (pm.N(8.0f) * f)) - f8), f17);
                i5 = i3;
                paint2.setAlpha(i5);
                canvas2.save();
                canvas2.scale(f, f, f16, pm.M(28.0f) + i10);
                float M5 = i10 + pm.M(28.0f);
                if (!this.R) {
                    paint = paint2;
                } else {
                    float f33 = this.S;
                    if (f33 < 1.0f) {
                        f33 += 0.07272727f;
                        this.S = f33;
                        if (f33 > 1.0f) {
                            this.S = 1.0f;
                            f33 = 1.0f;
                        }
                    }
                    if (f33 > 0.5f) {
                        f10 = 1.0f;
                    } else {
                        f10 = f33 / 0.5f;
                    }
                    if (f33 < 0.5f) {
                        f11 = 0.0f;
                    } else {
                        f11 = (f33 - 0.5f) / 0.5f;
                    }
                    canvas2.save();
                    canvas2.clipRect(rectF4);
                    canvas2.translate(f16 - pm.M(24.0f), M5 - pm.M(24.0f));
                    float M6 = pm.M(16.0f);
                    float M7 = pm.M(26.0f);
                    float M8 = pm.M(22.0f);
                    float M9 = pm.M(32.0f);
                    float M10 = pm.M(32.0f);
                    float M11 = pm.M(20.0f);
                    float f34 = 1.0f - f10;
                    canvas.drawLine(M6, M7, (M8 * f10) + (M6 * f34), (f10 * M9) + (f34 * M7), paint2);
                    if (f11 > 0.0f) {
                        float f35 = 1.0f - f11;
                        float f36 = (M10 * f11) + (M8 * f35);
                        float f37 = (M11 * f11) + (f35 * M9);
                        canvas2 = canvas;
                        canvas2.drawLine(M8, M9, f36, f37, paint2);
                    } else {
                        canvas2 = canvas;
                    }
                    paint = paint2;
                    canvas2.restore();
                }
                canvas2.restore();
            } else {
                paint = paint2;
                i5 = i3;
            }
            canvas2.restore();
        }
        if (this.s != null && this.O > 0.0f) {
            textPaint2 = textPaint;
            textPaint2.setAlpha(i4);
            float M12 = (((1.0f - this.O) * pm.M(20.0f)) - (pm.M(36.0f) * this.O)) + f17;
            RectF rectF5 = pm.P;
            float f38 = (i6 - this.y) / 2.0f;
            rectF5.set(f38, M12, this.c - f38, this.s.getHeight() + M12);
            rectF5.inset(-pm.M(8.0f), -pm.M(4.0f));
            f12 = f5;
            f13 = f16;
            canvas2.drawRoundRect(rectF5, pm.M(15.0f), pm.M(15.0f), qcaVar.b(f12, 1));
            canvas2.save();
            canvas2.translate((this.c - this.y) / 2.0f, M12);
            this.s.draw(canvas2);
            canvas2.restore();
        } else {
            f12 = f5;
            f13 = f16;
            textPaint2 = textPaint;
        }
        if (!this.V && f8 > 0.0f) {
            float i11 = os2.i((-f9) + pm.M(4.0f), this.O, (1.0f - this.O) * (((-pm.M(8.0f)) - (pm.N(8.0f) * f)) - f8), f17);
            en enVar2 = this.p0;
            if (enVar2 == null || (imageReceiver = enVar2.k) == null) {
                imageReceiver = this.J;
            }
            ImageReceiver imageReceiver2 = imageReceiver;
            imageReceiver2.setAlpha(f12);
            float f39 = f8 / 2.0f;
            imageReceiver2.o0((int) f39);
            float f40 = f8;
            imageReceiver2.g0(f13 - f39, i11, f40, f40);
            if (this.b0 && imageReceiver2.s() != null && (imageReceiver2.s() instanceof in2) && (((in2) imageReceiver2.s()).b instanceof g66)) {
                ((g66) ((in2) imageReceiver2.s()).b).i = f;
            }
            if (this.O > 0.0f && this.f0) {
                float f41 = imageReceiver2.O0;
                float f42 = imageReceiver2.P0;
                canvas2.saveLayerAlpha(f41, f42, imageReceiver2.Q0 + f41, imageReceiver2.R0 + f42, 255, 31);
                imageReceiver2.g(canvas2);
                float f43 = this.O;
                ly2 ly2Var3 = ly2Var;
                ly2Var3.e(ly2Var3.r);
                canvas2.scale(f43, f43, (ly2Var3.r / 2.0f) + ly2Var3.z + f13 + pm.M(12.0f), (i11 - pm.M(6.0f)) + pm.M(14.0f));
                canvas2.translate(f13 + pm.M(12.0f), i11 - pm.M(6.0f));
                float f44 = ly2Var3.k;
                if (f44 != 1.0f) {
                    int i12 = ly2Var3.c;
                    f14 = 6.0f;
                    if (i12 == 0 || i12 == 1) {
                        f15 = 14.0f;
                        rectF2 = rectF;
                        ly2Var3.e(ly2Var3.r);
                        float M13 = (ly2Var3.w - pm.M(23.0f)) / 2.0f;
                        float f45 = ly2Var3.A;
                        rectF2.set(f45, M13, ly2Var3.r + f45 + pm.M(11.0f), pm.M(23.0f) + M13);
                    } else {
                        float f46 = f44 * 2.0f;
                        if (f46 > 1.0f) {
                            f46 = 1.0f;
                        }
                        float M14 = (ly2Var3.w - pm.M(23.0f)) / 2.0f;
                        int i13 = ly2Var3.r;
                        int i14 = ly2Var3.q;
                        if (i13 == i14) {
                            A = i13;
                            f15 = 14.0f;
                        } else {
                            f15 = 14.0f;
                            A = of4.A(1.0f, f46, i14, i13 * f46);
                        }
                        ly2Var3.e(A);
                        float f47 = ly2Var3.A;
                        rectF2 = rectF;
                        rectF2.set(f47, M14, A + f47 + pm.M(11.0f), pm.M(23.0f) + M14);
                    }
                } else {
                    f14 = 6.0f;
                    f15 = 14.0f;
                    rectF2 = rectF;
                    ly2Var3.e(ly2Var3.r);
                    float M15 = (ly2Var3.w - pm.M(23.0f)) / 2.0f;
                    float f48 = ly2Var3.A;
                    rectF2.set(f48, M15, ly2Var3.r + f48 + pm.M(11.0f), pm.M(23.0f) + M15);
                }
                rectF2.inset(-pm.M(2.0f), -pm.M(2.0f));
                canvas2.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.n);
                canvas2.restore();
                canvas2.save();
                float f49 = this.O;
                ly2Var3.e(ly2Var3.r);
                canvas2.scale(f49, f49, (ly2Var3.r / 2.0f) + ly2Var3.z + f13 + pm.M(12.0f), (i11 - pm.M(f14)) + pm.M(f15));
                canvas2.translate(f13 + pm.M(12.0f), i11 - pm.M(f14));
                ly2Var3.d = qcaVar.b(f12, 1);
                ly2Var3.a(canvas2);
                canvas2.restore();
            } else {
                imageReceiver2.g(canvas2);
            }
            imageReceiver2.setAlpha(1.0f);
        }
        textPaint2.setAlpha(alpha);
        paint.setAlpha(i5);
    }

    public final void b(Canvas canvas, int i, int i2) {
        Paint paint;
        int i3 = ave.Gl;
        wue wueVar = this.n0;
        int u0 = ave.u0(i3, wueVar);
        TextPaint textPaint = this.h;
        textPaint.setColor(u0);
        if (wueVar != null) {
            paint = wueVar.c("paintChatComposeBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = ave.W0("paintChatComposeBackground");
        }
        int alpha = paint.getAlpha();
        int alpha2 = textPaint.getAlpha();
        paint.setAlpha((int) (alpha * this.W));
        if (this.w != null) {
            float f = this.O;
            if (f < 1.0f) {
                textPaint.setAlpha((int) ((1.0f - f) * alpha2 * this.W));
                float height = ((((i2 - i) - this.w.getHeight()) / 2.0f) + i) - (pm.M(10.0f) * this.O);
                canvas.save();
                canvas.translate((this.c - this.H) / 2.0f, height);
                this.w.draw(canvas);
                canvas.restore();
            }
        }
        if (this.x != null) {
            float f2 = this.O;
            if (f2 > 0.0f) {
                textPaint.setAlpha((int) (alpha2 * f2 * this.W));
                float M = ((1.0f - this.O) * pm.M(10.0f)) + (((i2 - i) - this.x.getHeight()) / 2.0f) + i;
                canvas.save();
                canvas.translate((this.c - this.I) / 2.0f, M);
                this.x.draw(canvas);
                canvas.restore();
            }
        }
        textPaint.setAlpha(alpha2);
        paint.setAlpha(alpha);
    }

    public final void d(boolean z, final jr1 jr1Var) {
        AnimatorSet animatorSet = this.N;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.N.cancel();
        }
        float f = this.O;
        if (z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final md2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    jr1 jr1Var2 = jr1Var;
                    md2 md2Var = this.b;
                    switch (b) {
                        case 0:
                            md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            md2Var.X.invalidate();
                            return;
                        case 1:
                            md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            return;
                        case 2:
                            md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            return;
                        case 3:
                            md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            return;
                        default:
                            md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            md2Var.X.invalidate();
                            jr1Var2.invalidate();
                            return;
                    }
                }
            });
            ofFloat.setInterpolator(t43.h);
            ofFloat.setDuration(250L);
            this.P = 0.0f;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final md2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    jr1 jr1Var2 = jr1Var;
                    md2 md2Var = this.b;
                    switch (b) {
                        case 0:
                            md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            md2Var.X.invalidate();
                            return;
                        case 1:
                            md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            return;
                        case 2:
                            md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            return;
                        case 3:
                            md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            return;
                        default:
                            md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            md2Var.X.invalidate();
                            jr1Var2.invalidate();
                            return;
                    }
                }
            });
            t43 t43Var = t43.j;
            ofFloat2.setInterpolator(t43Var);
            ofFloat2.setDuration(180L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, -0.5f);
            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final md2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    jr1 jr1Var2 = jr1Var;
                    md2 md2Var = this.b;
                    switch (b) {
                        case 0:
                            md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            md2Var.X.invalidate();
                            return;
                        case 1:
                            md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            return;
                        case 2:
                            md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            return;
                        case 3:
                            md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            return;
                        default:
                            md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            md2Var.X.invalidate();
                            jr1Var2.invalidate();
                            return;
                    }
                }
            });
            ofFloat3.setInterpolator(t43Var);
            ofFloat3.setDuration(120L);
            ValueAnimator ofFloat4 = ValueAnimator.ofFloat(-0.5f, 0.0f);
            ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final md2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    jr1 jr1Var2 = jr1Var;
                    md2 md2Var = this.b;
                    switch (b) {
                        case 0:
                            md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            md2Var.X.invalidate();
                            return;
                        case 1:
                            md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            return;
                        case 2:
                            md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            return;
                        case 3:
                            md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            return;
                        default:
                            md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            md2Var.X.invalidate();
                            jr1Var2.invalidate();
                            return;
                    }
                }
            });
            ofFloat4.setInterpolator(t43Var);
            ofFloat4.setDuration(100L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.N = animatorSet2;
            animatorSet2.addListener(new w5(this, jr1Var, (byte) 17));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(ofFloat2, ofFloat3, ofFloat4);
            this.N.playTogether(ofFloat, animatorSet3);
            this.N.start();
            return;
        }
        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(f, 0.0f);
        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final md2 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                jr1 jr1Var2 = jr1Var;
                md2 md2Var = this.b;
                switch (b) {
                    case 0:
                        md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        md2Var.X.invalidate();
                        return;
                    case 1:
                        md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        return;
                    case 2:
                        md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        return;
                    case 3:
                        md2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        return;
                    default:
                        md2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        md2Var.X.invalidate();
                        jr1Var2.invalidate();
                        return;
                }
            }
        });
        ofFloat5.setInterpolator(t43.f);
        ofFloat5.setDuration(220L);
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.N = animatorSet4;
        animatorSet4.playTogether(ofFloat5);
        this.N.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qub qubVar;
        if (this.d0 != 0 && (qubVar = (qub) gg7.w1(this.i0).W.f(this.d0)) != null) {
            int i3 = qubVar.unread_count;
            boolean z = true;
            this.g0.c(i3, true);
            if (i3 <= 0) {
                z = false;
            }
            this.f0 = z;
            jr1 jr1Var = this.e0;
            if (jr1Var != null) {
                jr1Var.invalidate();
            }
        }
    }

    public final void e() {
        boolean z;
        boolean z2 = false;
        this.Z = false;
        this.L = null;
        long j = this.m0;
        int i = this.j0;
        int i2 = this.k0;
        int[] iArr = this.h0;
        qub c = c(j, i, i2, true, iArr);
        if (c != null) {
            this.d0 = c.id;
            if (iArr[0] == 1) {
                z = true;
            } else {
                z = false;
            }
            this.a0 = z;
            this.a = iArr[1];
            this.b = iArr[2];
            this.V = false;
            int i3 = this.i0;
            iqb O0 = gg7.w1(i3).O0(Long.valueOf(-c.id));
            this.K = O0;
            if (O0 == null) {
                this.K = gg7.w1(i3).O0(Long.valueOf(c.id));
            }
            nd0 nd0Var = new nd0((wue) null);
            nd0Var.o(this.K);
            this.J.b0(tq5.a(1, this.K), "50_50", nd0Var, null, zhf.h(0).f(), 0);
            gg7.w1(i3).s0(c.id, 0, null);
            int i4 = c.unread_count;
            this.g0.c(i4, false);
            if (i4 > 0) {
                z2 = true;
            }
            this.f0 = z2;
            return;
        }
        this.K = null;
        this.a0 = false;
        this.V = true;
    }

    public final void f(iqb iqbVar) {
        boolean z;
        int i;
        if (iqbVar == null) {
            e();
            return;
        }
        this.d0 = -iqbVar.id;
        int[] iArr = this.h0;
        boolean z2 = false;
        if (iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        this.a0 = z;
        this.a = iArr[1];
        this.b = iArr[2];
        this.V = false;
        this.K = iqbVar;
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.o(this.K);
        this.J.b0(tq5.a(1, this.K), "50_50", nd0Var, null, zhf.h(0).f(), 0);
        int i2 = this.i0;
        gg7.w1(i2).s0(-iqbVar.id, 0, null);
        qub U0 = gg7.w1(i2).U0(-iqbVar.id);
        if (U0 == null) {
            i = 0;
        } else {
            i = U0.unread_count;
        }
        this.g0.c(i, false);
        if (i > 0) {
            z2 = true;
        }
        this.f0 = z2;
        this.Z = true;
        this.L = null;
    }

    public final void g() {
        fyb fybVar;
        en enVar;
        jr1 jr1Var;
        jr1 jr1Var2;
        en enVar2;
        fac facVar;
        fac facVar2;
        boolean z = false;
        this.Z = false;
        this.a0 = false;
        wq4 wq4Var = null;
        this.K = null;
        this.d0 = 0L;
        ImageReceiver imageReceiver = this.J;
        imageReceiver.f();
        int i = this.i0;
        ArrayList m = gg7.w1(i).m4.m(-this.m0);
        if (m != null && m.size() > 1) {
            fybVar = null;
            for (int i2 = 0; i2 < m.size(); i2++) {
                fyb fybVar2 = (fyb) m.get(i2);
                if (fybVar2.id != this.l0 && !fybVar2.hidden && fybVar2.unread_count > 0 && (fybVar == null || ((facVar = fybVar2.topMessage) != null && (facVar2 = fybVar.topMessage) != null && facVar.date > facVar2.date))) {
                    fybVar = fybVar2;
                }
            }
        } else {
            fybVar = null;
        }
        if (fybVar != null) {
            this.V = false;
            this.L = fybVar;
            int i3 = fybVar.id;
            wue wueVar = this.n0;
            if (i3 == 1) {
                jr1 jr1Var3 = this.e0;
                if (jr1Var3 != null && (enVar2 = this.p0) != null) {
                    enVar2.o(jr1Var3);
                }
                this.p0 = null;
                Context context = this.X.getContext();
                int i4 = ave.ld;
                wq4 c = xq4.c(context, 1.0f, ave.u0(i4, wueVar), true);
                if (c != null) {
                    wq4Var = c;
                }
                this.q0 = wq4Var;
                this.r0 = ave.u0(i4, wueVar);
                imageReceiver.e0(c);
            } else if (fybVar.icon_emoji_id != 0) {
                en enVar3 = this.p0;
                if (enVar3 == null || enVar3.h() != fybVar.icon_emoji_id) {
                    en enVar4 = this.p0;
                    if (enVar4 != null && (jr1Var = this.e0) != null) {
                        enVar4.o(jr1Var);
                    }
                    en enVar5 = new en(22, i, fybVar.icon_emoji_id);
                    this.p0 = enVar5;
                    int u0 = ave.u0(ave.Tc, wueVar);
                    this.s0 = u0;
                    enVar5.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                en enVar6 = this.p0;
                if (enVar6 != null && (jr1Var2 = this.e0) != null) {
                    enVar6.b(jr1Var2);
                }
                imageReceiver.e0(null);
            } else {
                jr1 jr1Var4 = this.e0;
                if (jr1Var4 != null && (enVar = this.p0) != null) {
                    enVar.o(jr1Var4);
                }
                this.p0 = null;
                imageReceiver.e0(xq4.e(fybVar));
            }
            int i5 = fybVar.unread_count;
            this.g0.c(i5, false);
            if (i5 > 0) {
                z = true;
            }
            this.f0 = z;
            return;
        }
        this.L = null;
        this.V = true;
    }
}
