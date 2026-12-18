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
import org.telegram.tgnet.TLRPC;
public final class jg2 implements r18 {
    public int H;
    public int I;
    public final ImageReceiver J;
    public TLRPC.Chat K;
    public TLRPC.TL_forumTopic L;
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
    public fq1 c0;
    public float d;
    public long d0;
    public final Paint e;
    public xs1 e0;
    public final TextPaint f;
    public boolean f0;
    public final z13 g0;
    public final TextPaint h;
    public final int[] h0;
    public final int i0;
    public final int j0;
    public final int k0;
    public final long l0;
    public final long m0;
    public final Paint n;
    public final f6c n0;
    public final xpa o0;
    public rm p0;
    public kw4 q0;
    Path r;
    public int r0;
    public StaticLayout s;
    public int s0;
    public float t0;
    public StaticLayout w;
    public StaticLayout x;
    public int y;

    public jg2(int i, View view, long j, int i2, int i3, long j2, f6c f6cVar) {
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
        z13 z13Var = new z13(null, null, true);
        this.g0 = z13Var;
        this.h0 = new int[3];
        this.t0 = 1.0f;
        this.X = view;
        this.i0 = i;
        this.m0 = j;
        this.j0 = i2;
        this.k0 = i3;
        this.l0 = j2;
        this.b0 = ep7.s1(i).v2(j);
        this.n0 = f6cVar;
        this.o0 = new xpa(f6cVar);
        this.J = new ImageReceiver(view);
        paint.setStrokeWidth(cm.O(2.8f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        z13Var.y = 3;
        z13Var.G = (byte) 1;
        z13Var.e = textPaint;
        textPaint.setTextSize(cm.M(13.0f));
        textPaint.setTypeface(cm.o());
        textPaint2.setTextSize(cm.M(14.0f));
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public static TLRPC.Dialog c(long j, int i, int i2, boolean z, int[] iArr) {
        ArrayList W0;
        TLRPC.Dialog c;
        TLRPC.Dialog c2;
        ep7 s1 = ep7.s1(k5.a(ztc.w0).a);
        SparseArray sparseArray = s1.w;
        iArr[0] = 0;
        iArr[1] = i;
        iArr[2] = i2;
        if (i2 != 0) {
            ko7 ko7Var = (ko7) s1.O0.get(i2);
            if (ko7Var != null) {
                W0 = ko7Var.k;
            } else {
                return null;
            }
        } else {
            W0 = s1.W0(i);
        }
        for (int i3 = 0; i3 < W0.size(); i3++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i3);
            TLRPC.Chat M0 = s1.M0(Long.valueOf(-dialog.id));
            if (M0 != null && dialog.id != j && dialog.unread_count > 0 && gl3.x(dialog) && !M0.megagroup && !s1.G2(dialog.id, false) && s1.E1(M0.restriction_reason) == null) {
                return dialog;
            }
        }
        if (z) {
            if (i2 != 0) {
                for (int i4 = 0; i4 < s1.L0.size(); i4++) {
                    int i5 = ((ko7) s1.L0.get(i4)).a;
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

    public final void a(Canvas canvas, xs1 xs1Var, float f, float f2) {
        float f3;
        int i;
        float f4;
        float f5;
        TextPaint textPaint;
        RectF rectF;
        float f6;
        int i2;
        float f7;
        z13 z13Var;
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
        float z;
        int i6;
        int u0;
        TLRPC.TL_forumTopic tL_forumTopic;
        int u02;
        Canvas canvas2 = canvas;
        f6c f6cVar = this.n0;
        z13 z13Var2 = this.g0;
        RectF rectF3 = z13Var2.f;
        if (this.e0 != xs1Var) {
            this.e0 = xs1Var;
            rm rmVar = this.p0;
            if (rmVar != null) {
                rmVar.b(xs1Var);
            }
        }
        z13Var2.F = xs1Var;
        float M = cm.M(110.0f) * f;
        if (M < cm.M(8.0f)) {
            return;
        }
        if (f < 0.2f) {
            f3 = 5.0f * f * f2;
        } else {
            f3 = f2;
        }
        try {
            if (this.q0 != null && (tL_forumTopic = this.L) != null && tL_forumTopic.id == 1 && (u02 = j6c.u0(j6c.ld, f6cVar)) != this.r0) {
                this.r0 = u02;
                this.q0.a(u02);
            }
            if (this.p0 != null && (u0 = j6c.u0(j6c.Tc, f6cVar)) != this.s0) {
                this.s0 = u0;
                this.p0.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (j6c.g1(f6cVar)) {
            i = j6c.Ca;
        } else {
            i = j6c.Tc;
        }
        int u03 = j6c.u0(i, f6cVar);
        TextPaint textPaint3 = this.f;
        textPaint3.setColor(u03);
        Paint paint2 = this.e;
        paint2.setColor(u03);
        this.h.setColor(j6c.u0(j6c.Ge, f6cVar));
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
                    xs1Var.performHapticFeedback(3, 2);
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
        boolean z2 = this.Q;
        if (i8 == 0) {
            if (!z2) {
                this.Q = true;
                this.R = true;
                d(true, xs1Var);
                this.Y = System.currentTimeMillis();
            }
        } else if (z2) {
            this.Q = false;
            d(false, xs1Var);
        }
        float f16 = this.c / 2.0f;
        float f17 = this.P * (-cm.M(4.0f));
        if (this.V) {
            M -= f17;
        }
        float f18 = M;
        float f19 = f18 / 2.0f;
        float z3 = cyb.z(f19 - (cm.M(16.0f) * f), cm.M(4.0f), this.d, 0.0f);
        float max = (f4 - this.O) * ((Math.max(0.0f, Math.min(this.d * f, f19 - (cm.M(8.0f) * f))) * 2.0f) - cm.N(16.0f));
        float f20 = this.O;
        float M2 = (cm.M(56.0f) * f20) + max;
        int i9 = (f20 > f4 ? 1 : (f20 == f4 ? 0 : -1));
        xpa xpaVar = this.o0;
        if (i9 >= 0 && !this.V) {
            f9 = f18;
            z13Var = z13Var2;
            rectF = rectF3;
            f8 = M2;
            i5 = alpha2;
            i4 = i7;
            paint = paint2;
        } else {
            float f21 = -f18;
            rectF = rectF3;
            RectF rectF4 = cm.P;
            rectF4.set(f16 - z3, f21, z3 + f16, (this.O * (cm.M(56.0f) + f21)) + ((f4 - this.O) * (-cm.M(8.0f))));
            if (this.O > 0.0f && !this.V) {
                float M3 = cm.M(16.0f) * this.O;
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
                z13Var = z13Var2;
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
                canvas2.drawPath(this.r, xpaVar.b(this.t0, 1));
            } else {
                i2 = i7;
                f7 = f21;
                z13Var = z13Var2;
                f8 = M2;
                i3 = alpha2;
                float f30 = this.d;
                canvas2.drawRoundRect(rectF4, f30, f30, xpaVar.b(this.t0 * f6, 1));
            }
            float f31 = f4;
            float z4 = nk4.z(f31, f, cm.M(8.0f), f7 + cm.M(24.0f)) - (cm.M(36.0f) * this.O);
            canvas2.save();
            rectF4.inset(cm.M(f31), cm.M(f31));
            canvas2.clipRect(rectF4);
            float f32 = this.O;
            if (f32 > 0.0f) {
                paint2.setAlpha((int) ((f31 - f32) * 255.0f));
            }
            canvas2.save();
            float M4 = (cm.M(24.0f) * f) / cm.O(24.0f);
            canvas2.scale(M4, M4, f16, z4 - cm.M(20.0f));
            canvas2.translate(f16 - cm.N(12.0f), z4 - cm.M(12.0f));
            i4 = i2;
            f9 = f18;
            canvas2.drawLine(cm.O(12.5f), cm.O(4.0f), cm.O(12.5f), cm.O(22.0f), paint2);
            canvas.drawLine(cm.O(3.5f), cm.O(12.0f), cm.O(12.5f), cm.O(3.5f), paint2);
            canvas2 = canvas;
            canvas2.drawLine(cm.O(21.5f), cm.O(12.0f), cm.O(12.5f), cm.O(3.5f), paint2);
            canvas2.restore();
            if (this.V) {
                float i10 = xv2.i(f7 - cm.M(2.0f), this.O, (1.0f - this.O) * (((-cm.M(8.0f)) - (cm.N(8.0f) * f)) - f8), f17);
                i5 = i3;
                paint2.setAlpha(i5);
                canvas2.save();
                canvas2.scale(f, f, f16, cm.M(28.0f) + i10);
                float M5 = i10 + cm.M(28.0f);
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
                    canvas2.translate(f16 - cm.M(24.0f), M5 - cm.M(24.0f));
                    float M6 = cm.M(16.0f);
                    float M7 = cm.M(26.0f);
                    float M8 = cm.M(22.0f);
                    float M9 = cm.M(32.0f);
                    float M10 = cm.M(32.0f);
                    float M11 = cm.M(20.0f);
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
            float M12 = (((1.0f - this.O) * cm.M(20.0f)) - (cm.M(36.0f) * this.O)) + f17;
            RectF rectF5 = cm.P;
            float f38 = (i6 - this.y) / 2.0f;
            rectF5.set(f38, M12, this.c - f38, this.s.getHeight() + M12);
            rectF5.inset(-cm.M(8.0f), -cm.M(4.0f));
            f12 = f5;
            f13 = f16;
            canvas2.drawRoundRect(rectF5, cm.M(15.0f), cm.M(15.0f), xpaVar.b(f12, 1));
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
            float i11 = xv2.i((-f9) + cm.M(4.0f), this.O, (1.0f - this.O) * (((-cm.M(8.0f)) - (cm.N(8.0f) * f)) - f8), f17);
            rm rmVar2 = this.p0;
            if (rmVar2 == null || (imageReceiver = rmVar2.k) == null) {
                imageReceiver = this.J;
            }
            ImageReceiver imageReceiver2 = imageReceiver;
            imageReceiver2.setAlpha(f12);
            float f39 = f8 / 2.0f;
            imageReceiver2.p0((int) f39);
            float f40 = f8;
            imageReceiver2.h0(f13 - f39, i11, f40, f40);
            if (this.b0 && imageReceiver2.s() != null && (imageReceiver2.s() instanceof pq2) && (((pq2) imageReceiver2.s()).b instanceof oe6)) {
                ((oe6) ((pq2) imageReceiver2.s()).b).i = f;
            }
            if (this.O > 0.0f && this.f0) {
                float f41 = imageReceiver2.O0;
                float f42 = imageReceiver2.P0;
                canvas2.saveLayerAlpha(f41, f42, imageReceiver2.Q0 + f41, imageReceiver2.R0 + f42, 255, 31);
                imageReceiver2.g(canvas2);
                float f43 = this.O;
                z13 z13Var3 = z13Var;
                z13Var3.e(z13Var3.r);
                canvas2.scale(f43, f43, (z13Var3.r / 2.0f) + z13Var3.z + f13 + cm.M(12.0f), (i11 - cm.M(6.0f)) + cm.M(14.0f));
                canvas2.translate(f13 + cm.M(12.0f), i11 - cm.M(6.0f));
                float f44 = z13Var3.k;
                if (f44 != 1.0f) {
                    int i12 = z13Var3.c;
                    f14 = 6.0f;
                    if (i12 == 0 || i12 == 1) {
                        f15 = 14.0f;
                        rectF2 = rectF;
                        z13Var3.e(z13Var3.r);
                        float M13 = (z13Var3.w - cm.M(23.0f)) / 2.0f;
                        float f45 = z13Var3.A;
                        rectF2.set(f45, M13, z13Var3.r + f45 + cm.M(11.0f), cm.M(23.0f) + M13);
                    } else {
                        float f46 = f44 * 2.0f;
                        if (f46 > 1.0f) {
                            f46 = 1.0f;
                        }
                        float M14 = (z13Var3.w - cm.M(23.0f)) / 2.0f;
                        int i13 = z13Var3.r;
                        int i14 = z13Var3.q;
                        if (i13 == i14) {
                            z = i13;
                            f15 = 14.0f;
                        } else {
                            f15 = 14.0f;
                            z = nk4.z(1.0f, f46, i14, i13 * f46);
                        }
                        z13Var3.e(z);
                        float f47 = z13Var3.A;
                        rectF2 = rectF;
                        rectF2.set(f47, M14, z + f47 + cm.M(11.0f), cm.M(23.0f) + M14);
                    }
                } else {
                    f14 = 6.0f;
                    f15 = 14.0f;
                    rectF2 = rectF;
                    z13Var3.e(z13Var3.r);
                    float M15 = (z13Var3.w - cm.M(23.0f)) / 2.0f;
                    float f48 = z13Var3.A;
                    rectF2.set(f48, M15, z13Var3.r + f48 + cm.M(11.0f), cm.M(23.0f) + M15);
                }
                rectF2.inset(-cm.M(2.0f), -cm.M(2.0f));
                canvas2.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.n);
                canvas2.restore();
                canvas2.save();
                float f49 = this.O;
                z13Var3.e(z13Var3.r);
                canvas2.scale(f49, f49, (z13Var3.r / 2.0f) + z13Var3.z + f13 + cm.M(12.0f), (i11 - cm.M(f14)) + cm.M(f15));
                canvas2.translate(f13 + cm.M(12.0f), i11 - cm.M(f14));
                z13Var3.d = xpaVar.b(f12, 1);
                z13Var3.a(canvas2);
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
        int i3 = j6c.Gl;
        f6c f6cVar = this.n0;
        int u0 = j6c.u0(i3, f6cVar);
        TextPaint textPaint = this.h;
        textPaint.setColor(u0);
        if (f6cVar != null) {
            paint = f6cVar.c("paintChatComposeBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = j6c.U0("paintChatComposeBackground");
        }
        int alpha = paint.getAlpha();
        int alpha2 = textPaint.getAlpha();
        paint.setAlpha((int) (alpha * this.W));
        if (this.w != null) {
            float f = this.O;
            if (f < 1.0f) {
                textPaint.setAlpha((int) ((1.0f - f) * alpha2 * this.W));
                float height = ((((i2 - i) - this.w.getHeight()) / 2.0f) + i) - (cm.M(10.0f) * this.O);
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
                float M = ((1.0f - this.O) * cm.M(10.0f)) + (((i2 - i) - this.x.getHeight()) / 2.0f) + i;
                canvas.save();
                canvas.translate((this.c - this.I) / 2.0f, M);
                this.x.draw(canvas);
                canvas.restore();
            }
        }
        textPaint.setAlpha(alpha2);
        paint.setAlpha(alpha);
    }

    public final void d(boolean z, final xs1 xs1Var) {
        AnimatorSet animatorSet = this.N;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.N.cancel();
        }
        float f = this.O;
        if (z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final jg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    xs1 xs1Var2 = xs1Var;
                    jg2 jg2Var = this.b;
                    switch (b) {
                        case 0:
                            jg2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            xs1Var2.invalidate();
                            jg2Var.X.invalidate();
                            return;
                        case 1:
                            jg2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            xs1Var2.invalidate();
                            return;
                        case 2:
                            jg2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            xs1Var2.invalidate();
                            return;
                        case 3:
                            jg2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            xs1Var2.invalidate();
                            return;
                        default:
                            jg2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jg2Var.X.invalidate();
                            xs1Var2.invalidate();
                            return;
                    }
                }
            });
            ofFloat.setInterpolator(i83.h);
            ofFloat.setDuration(250L);
            this.P = 0.0f;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final jg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    xs1 xs1Var2 = xs1Var;
                    jg2 jg2Var = this.b;
                    switch (b) {
                        case 0:
                            jg2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            xs1Var2.invalidate();
                            jg2Var.X.invalidate();
                            return;
                        case 1:
                            jg2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            xs1Var2.invalidate();
                            return;
                        case 2:
                            jg2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            xs1Var2.invalidate();
                            return;
                        case 3:
                            jg2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            xs1Var2.invalidate();
                            return;
                        default:
                            jg2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jg2Var.X.invalidate();
                            xs1Var2.invalidate();
                            return;
                    }
                }
            });
            i83 i83Var = i83.j;
            ofFloat2.setInterpolator(i83Var);
            ofFloat2.setDuration(180L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, -0.5f);
            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final jg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    xs1 xs1Var2 = xs1Var;
                    jg2 jg2Var = this.b;
                    switch (b) {
                        case 0:
                            jg2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            xs1Var2.invalidate();
                            jg2Var.X.invalidate();
                            return;
                        case 1:
                            jg2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            xs1Var2.invalidate();
                            return;
                        case 2:
                            jg2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            xs1Var2.invalidate();
                            return;
                        case 3:
                            jg2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            xs1Var2.invalidate();
                            return;
                        default:
                            jg2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jg2Var.X.invalidate();
                            xs1Var2.invalidate();
                            return;
                    }
                }
            });
            ofFloat3.setInterpolator(i83Var);
            ofFloat3.setDuration(120L);
            ValueAnimator ofFloat4 = ValueAnimator.ofFloat(-0.5f, 0.0f);
            ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final jg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    xs1 xs1Var2 = xs1Var;
                    jg2 jg2Var = this.b;
                    switch (b) {
                        case 0:
                            jg2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            xs1Var2.invalidate();
                            jg2Var.X.invalidate();
                            return;
                        case 1:
                            jg2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            xs1Var2.invalidate();
                            return;
                        case 2:
                            jg2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            xs1Var2.invalidate();
                            return;
                        case 3:
                            jg2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            xs1Var2.invalidate();
                            return;
                        default:
                            jg2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jg2Var.X.invalidate();
                            xs1Var2.invalidate();
                            return;
                    }
                }
            });
            ofFloat4.setInterpolator(i83Var);
            ofFloat4.setDuration(100L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.N = animatorSet2;
            animatorSet2.addListener(new v5(this, xs1Var, (byte) 17));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(ofFloat2, ofFloat3, ofFloat4);
            this.N.playTogether(ofFloat, animatorSet3);
            this.N.start();
            return;
        }
        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(f, 0.0f);
        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final jg2 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                xs1 xs1Var2 = xs1Var;
                jg2 jg2Var = this.b;
                switch (b) {
                    case 0:
                        jg2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        xs1Var2.invalidate();
                        jg2Var.X.invalidate();
                        return;
                    case 1:
                        jg2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        xs1Var2.invalidate();
                        return;
                    case 2:
                        jg2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        xs1Var2.invalidate();
                        return;
                    case 3:
                        jg2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        xs1Var2.invalidate();
                        return;
                    default:
                        jg2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jg2Var.X.invalidate();
                        xs1Var2.invalidate();
                        return;
                }
            }
        });
        ofFloat5.setInterpolator(i83.f);
        ofFloat5.setDuration(220L);
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.N = animatorSet4;
        animatorSet4.playTogether(ofFloat5);
        this.N.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.Dialog dialog;
        if (this.d0 != 0 && (dialog = (TLRPC.Dialog) ep7.s1(this.i0).W.f(this.d0)) != null) {
            int i3 = dialog.unread_count;
            boolean z = true;
            this.g0.c(i3, true);
            if (i3 <= 0) {
                z = false;
            }
            this.f0 = z;
            xs1 xs1Var = this.e0;
            if (xs1Var != null) {
                xs1Var.invalidate();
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
        TLRPC.Dialog c = c(j, i, i2, true, iArr);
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
            TLRPC.Chat M0 = ep7.s1(i3).M0(Long.valueOf(-c.id));
            this.K = M0;
            if (M0 == null) {
                this.K = ep7.s1(i3).M0(Long.valueOf(c.id));
            }
            ld0 ld0Var = new ld0((f6c) null);
            ld0Var.p(this.K);
            this.J.c0(qy5.a(1, this.K), "50_50", ld0Var, null, ztc.h(0).f(), 0);
            ep7.s1(i3).r0(c.id, 0, null);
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

    public final void f(TLRPC.Chat chat) {
        boolean z;
        int i;
        if (chat == null) {
            e();
            return;
        }
        this.d0 = -chat.id;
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
        this.K = chat;
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.p(this.K);
        this.J.c0(qy5.a(1, this.K), "50_50", ld0Var, null, ztc.h(0).f(), 0);
        int i2 = this.i0;
        ep7.s1(i2).r0(-chat.id, 0, null);
        TLRPC.Dialog S0 = ep7.s1(i2).S0(-chat.id);
        if (S0 == null) {
            i = 0;
        } else {
            i = S0.unread_count;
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
        TLRPC.TL_forumTopic tL_forumTopic;
        rm rmVar;
        xs1 xs1Var;
        xs1 xs1Var2;
        rm rmVar2;
        TLRPC.Message message;
        TLRPC.Message message2;
        boolean z = false;
        this.Z = false;
        this.a0 = false;
        kw4 kw4Var = null;
        this.K = null;
        this.d0 = 0L;
        ImageReceiver imageReceiver = this.J;
        imageReceiver.f();
        int i = this.i0;
        ArrayList l = ep7.s1(i).m4.l(-this.m0);
        if (l != null && l.size() > 1) {
            tL_forumTopic = null;
            for (int i2 = 0; i2 < l.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) l.get(i2);
                if (tL_forumTopic2.id != this.l0 && !tL_forumTopic2.hidden && tL_forumTopic2.unread_count > 0 && (tL_forumTopic == null || ((message = tL_forumTopic2.topMessage) != null && (message2 = tL_forumTopic.topMessage) != null && message.date > message2.date))) {
                    tL_forumTopic = tL_forumTopic2;
                }
            }
        } else {
            tL_forumTopic = null;
        }
        if (tL_forumTopic != null) {
            this.V = false;
            this.L = tL_forumTopic;
            int i3 = tL_forumTopic.id;
            f6c f6cVar = this.n0;
            if (i3 == 1) {
                xs1 xs1Var3 = this.e0;
                if (xs1Var3 != null && (rmVar2 = this.p0) != null) {
                    rmVar2.o(xs1Var3);
                }
                this.p0 = null;
                Context context = this.X.getContext();
                int i4 = j6c.ld;
                kw4 c = lw4.c(context, 1.0f, j6c.u0(i4, f6cVar), true);
                if (c != null) {
                    kw4Var = c;
                }
                this.q0 = kw4Var;
                this.r0 = j6c.u0(i4, f6cVar);
                imageReceiver.f0(c);
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                rm rmVar3 = this.p0;
                if (rmVar3 == null || rmVar3.h() != tL_forumTopic.icon_emoji_id) {
                    rm rmVar4 = this.p0;
                    if (rmVar4 != null && (xs1Var = this.e0) != null) {
                        rmVar4.o(xs1Var);
                    }
                    rm rmVar5 = new rm(22, i, tL_forumTopic.icon_emoji_id);
                    this.p0 = rmVar5;
                    int u0 = j6c.u0(j6c.Tc, f6cVar);
                    this.s0 = u0;
                    rmVar5.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                rm rmVar6 = this.p0;
                if (rmVar6 != null && (xs1Var2 = this.e0) != null) {
                    rmVar6.b(xs1Var2);
                }
                imageReceiver.f0(null);
            } else {
                xs1 xs1Var4 = this.e0;
                if (xs1Var4 != null && (rmVar = this.p0) != null) {
                    rmVar.o(xs1Var4);
                }
                this.p0 = null;
                imageReceiver.f0(lw4.e(tL_forumTopic));
            }
            int i5 = tL_forumTopic.unread_count;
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
