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
public final class lh2 implements r28 {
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
    public xq1 c0;
    public float d;
    public long d0;
    public final Paint e;
    public tt1 e0;
    public final TextPaint f;
    public boolean f0;
    public final z23 g0;
    public final TextPaint h;
    public final int[] h0;
    public final int i0;
    public final int j0;
    public final int k0;
    public final long l0;
    public final long m0;
    public final Paint n;
    public final z6c n0;
    public final oqa o0;
    public rn p0;
    public mx4 q0;
    Path r;
    public int r0;
    public StaticLayout s;
    public int s0;
    public float t0;
    public StaticLayout w;
    public StaticLayout x;
    public int y;

    public lh2(int i, View view, long j, int i2, int i3, long j2, z6c z6cVar) {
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
        z23 z23Var = new z23(null, null, true);
        this.g0 = z23Var;
        this.h0 = new int[3];
        this.t0 = 1.0f;
        this.X = view;
        this.i0 = i;
        this.m0 = j;
        this.j0 = i2;
        this.k0 = i3;
        this.l0 = j2;
        this.b0 = cq7.w1(i).z2(j);
        this.n0 = z6cVar;
        this.o0 = new oqa(z6cVar);
        this.J = new ImageReceiver(view);
        paint.setStrokeWidth(cn.O(2.8f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        z23Var.y = 3;
        z23Var.G = (byte) 1;
        z23Var.e = textPaint;
        textPaint.setTextSize(cn.M(13.0f));
        textPaint.setTypeface(cn.o());
        textPaint2.setTextSize(cn.M(14.0f));
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public static TLRPC.Dialog c(long j, int i, int i2, boolean z, int[] iArr) {
        ArrayList Y0;
        TLRPC.Dialog c;
        TLRPC.Dialog c2;
        cq7 w1 = cq7.w1(k5.a(yuc.w0).a);
        SparseArray sparseArray = w1.w;
        iArr[0] = 0;
        iArr[1] = i;
        iArr[2] = i2;
        if (i2 != 0) {
            ip7 ip7Var = (ip7) w1.O0.get(i2);
            if (ip7Var != null) {
                Y0 = ip7Var.k;
            } else {
                return null;
            }
        } else {
            Y0 = w1.Y0(i);
        }
        for (int i3 = 0; i3 < Y0.size(); i3++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) Y0.get(i3);
            TLRPC.Chat O0 = w1.O0(Long.valueOf(-dialog.id));
            if (O0 != null && dialog.id != j && dialog.unread_count > 0 && im3.x(dialog) && !O0.megagroup && !w1.K2(dialog.id, false) && w1.I1(O0.restriction_reason) == null) {
                return dialog;
            }
        }
        if (z) {
            if (i2 != 0) {
                for (int i4 = 0; i4 < w1.L0.size(); i4++) {
                    int i5 = ((ip7) w1.L0.get(i4)).a;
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

    public final void a(Canvas canvas, tt1 tt1Var, float f, float f2) {
        float f3;
        int i;
        float f4;
        float f5;
        TextPaint textPaint;
        RectF rectF;
        float f6;
        int i2;
        float f7;
        z23 z23Var;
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
        z6c z6cVar = this.n0;
        z23 z23Var2 = this.g0;
        RectF rectF3 = z23Var2.f;
        if (this.e0 != tt1Var) {
            this.e0 = tt1Var;
            rn rnVar = this.p0;
            if (rnVar != null) {
                rnVar.b(tt1Var);
            }
        }
        z23Var2.F = tt1Var;
        float M = cn.M(110.0f) * f;
        if (M < cn.M(8.0f)) {
            return;
        }
        if (f < 0.2f) {
            f3 = 5.0f * f * f2;
        } else {
            f3 = f2;
        }
        try {
            if (this.q0 != null && (tL_forumTopic = this.L) != null && tL_forumTopic.id == 1 && (u02 = d7c.u0(d7c.ld, z6cVar)) != this.r0) {
                this.r0 = u02;
                this.q0.a(u02);
            }
            if (this.p0 != null && (u0 = d7c.u0(d7c.Tc, z6cVar)) != this.s0) {
                this.s0 = u0;
                this.p0.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (d7c.h1(z6cVar)) {
            i = d7c.Ca;
        } else {
            i = d7c.Tc;
        }
        int u03 = d7c.u0(i, z6cVar);
        TextPaint textPaint3 = this.f;
        textPaint3.setColor(u03);
        Paint paint2 = this.e;
        paint2.setColor(u03);
        this.h.setColor(d7c.u0(d7c.Ge, z6cVar));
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
                    tt1Var.performHapticFeedback(3, 2);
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
                e(true, tt1Var);
                this.Y = System.currentTimeMillis();
            }
        } else if (z2) {
            this.Q = false;
            e(false, tt1Var);
        }
        float f16 = this.c / 2.0f;
        float f17 = this.P * (-cn.M(4.0f));
        if (this.V) {
            M -= f17;
        }
        float f18 = M;
        float f19 = f18 / 2.0f;
        float z3 = bxb.z(f19 - (cn.M(16.0f) * f), cn.M(4.0f), this.d, 0.0f);
        float max = (f4 - this.O) * ((Math.max(0.0f, Math.min(this.d * f, f19 - (cn.M(8.0f) * f))) * 2.0f) - cn.N(16.0f));
        float f20 = this.O;
        float M2 = (cn.M(56.0f) * f20) + max;
        int i9 = (f20 > f4 ? 1 : (f20 == f4 ? 0 : -1));
        oqa oqaVar = this.o0;
        if (i9 >= 0 && !this.V) {
            f9 = f18;
            z23Var = z23Var2;
            rectF = rectF3;
            f8 = M2;
            i5 = alpha2;
            i4 = i7;
            paint = paint2;
        } else {
            float f21 = -f18;
            rectF = rectF3;
            RectF rectF4 = cn.P;
            rectF4.set(f16 - z3, f21, z3 + f16, (this.O * (cn.M(56.0f) + f21)) + ((f4 - this.O) * (-cn.M(8.0f))));
            if (this.O > 0.0f && !this.V) {
                float M3 = cn.M(16.0f) * this.O;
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
                z23Var = z23Var2;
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
                canvas2.drawPath(this.r, oqaVar.b(this.t0, 1));
            } else {
                i2 = i7;
                f7 = f21;
                z23Var = z23Var2;
                f8 = M2;
                i3 = alpha2;
                float f30 = this.d;
                canvas2.drawRoundRect(rectF4, f30, f30, oqaVar.b(this.t0 * f6, 1));
            }
            float f31 = f4;
            float z4 = pl4.z(f31, f, cn.M(8.0f), f7 + cn.M(24.0f)) - (cn.M(36.0f) * this.O);
            canvas2.save();
            rectF4.inset(cn.M(f31), cn.M(f31));
            canvas2.clipRect(rectF4);
            float f32 = this.O;
            if (f32 > 0.0f) {
                paint2.setAlpha((int) ((f31 - f32) * 255.0f));
            }
            canvas2.save();
            float M4 = (cn.M(24.0f) * f) / cn.O(24.0f);
            canvas2.scale(M4, M4, f16, z4 - cn.M(20.0f));
            canvas2.translate(f16 - cn.N(12.0f), z4 - cn.M(12.0f));
            i4 = i2;
            f9 = f18;
            canvas2.drawLine(cn.O(12.5f), cn.O(4.0f), cn.O(12.5f), cn.O(22.0f), paint2);
            canvas.drawLine(cn.O(3.5f), cn.O(12.0f), cn.O(12.5f), cn.O(3.5f), paint2);
            canvas2 = canvas;
            canvas2.drawLine(cn.O(21.5f), cn.O(12.0f), cn.O(12.5f), cn.O(3.5f), paint2);
            canvas2.restore();
            if (this.V) {
                float i10 = yw2.i(f7 - cn.M(2.0f), this.O, (1.0f - this.O) * (((-cn.M(8.0f)) - (cn.N(8.0f) * f)) - f8), f17);
                i5 = i3;
                paint2.setAlpha(i5);
                canvas2.save();
                canvas2.scale(f, f, f16, cn.M(28.0f) + i10);
                float M5 = i10 + cn.M(28.0f);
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
                    canvas2.translate(f16 - cn.M(24.0f), M5 - cn.M(24.0f));
                    float M6 = cn.M(16.0f);
                    float M7 = cn.M(26.0f);
                    float M8 = cn.M(22.0f);
                    float M9 = cn.M(32.0f);
                    float M10 = cn.M(32.0f);
                    float M11 = cn.M(20.0f);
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
            float M12 = (((1.0f - this.O) * cn.M(20.0f)) - (cn.M(36.0f) * this.O)) + f17;
            RectF rectF5 = cn.P;
            float f38 = (i6 - this.y) / 2.0f;
            rectF5.set(f38, M12, this.c - f38, this.s.getHeight() + M12);
            rectF5.inset(-cn.M(8.0f), -cn.M(4.0f));
            f12 = f5;
            f13 = f16;
            canvas2.drawRoundRect(rectF5, cn.M(15.0f), cn.M(15.0f), oqaVar.b(f12, 1));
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
            float i11 = yw2.i((-f9) + cn.M(4.0f), this.O, (1.0f - this.O) * (((-cn.M(8.0f)) - (cn.N(8.0f) * f)) - f8), f17);
            rn rnVar2 = this.p0;
            if (rnVar2 == null || (imageReceiver = rnVar2.k) == null) {
                imageReceiver = this.J;
            }
            ImageReceiver imageReceiver2 = imageReceiver;
            imageReceiver2.setAlpha(f12);
            float f39 = f8 / 2.0f;
            imageReceiver2.p0((int) f39);
            float f40 = f8;
            imageReceiver2.h0(f13 - f39, i11, f40, f40);
            if (this.b0 && imageReceiver2.s() != null && (imageReceiver2.s() instanceof qr2) && (((qr2) imageReceiver2.s()).b instanceof uf6)) {
                ((uf6) ((qr2) imageReceiver2.s()).b).i = f;
            }
            if (this.O > 0.0f && this.f0) {
                float f41 = imageReceiver2.O0;
                float f42 = imageReceiver2.P0;
                canvas2.saveLayerAlpha(f41, f42, imageReceiver2.Q0 + f41, imageReceiver2.R0 + f42, 255, 31);
                imageReceiver2.g(canvas2);
                float f43 = this.O;
                z23 z23Var3 = z23Var;
                z23Var3.e(z23Var3.r);
                canvas2.scale(f43, f43, (z23Var3.r / 2.0f) + z23Var3.z + f13 + cn.M(12.0f), (i11 - cn.M(6.0f)) + cn.M(14.0f));
                canvas2.translate(f13 + cn.M(12.0f), i11 - cn.M(6.0f));
                float f44 = z23Var3.k;
                if (f44 != 1.0f) {
                    int i12 = z23Var3.c;
                    f14 = 6.0f;
                    if (i12 == 0 || i12 == 1) {
                        f15 = 14.0f;
                        rectF2 = rectF;
                        z23Var3.e(z23Var3.r);
                        float M13 = (z23Var3.w - cn.M(23.0f)) / 2.0f;
                        float f45 = z23Var3.A;
                        rectF2.set(f45, M13, z23Var3.r + f45 + cn.M(11.0f), cn.M(23.0f) + M13);
                    } else {
                        float f46 = f44 * 2.0f;
                        if (f46 > 1.0f) {
                            f46 = 1.0f;
                        }
                        float M14 = (z23Var3.w - cn.M(23.0f)) / 2.0f;
                        int i13 = z23Var3.r;
                        int i14 = z23Var3.q;
                        if (i13 == i14) {
                            z = i13;
                            f15 = 14.0f;
                        } else {
                            f15 = 14.0f;
                            z = pl4.z(1.0f, f46, i14, i13 * f46);
                        }
                        z23Var3.e(z);
                        float f47 = z23Var3.A;
                        rectF2 = rectF;
                        rectF2.set(f47, M14, z + f47 + cn.M(11.0f), cn.M(23.0f) + M14);
                    }
                } else {
                    f14 = 6.0f;
                    f15 = 14.0f;
                    rectF2 = rectF;
                    z23Var3.e(z23Var3.r);
                    float M15 = (z23Var3.w - cn.M(23.0f)) / 2.0f;
                    float f48 = z23Var3.A;
                    rectF2.set(f48, M15, z23Var3.r + f48 + cn.M(11.0f), cn.M(23.0f) + M15);
                }
                rectF2.inset(-cn.M(2.0f), -cn.M(2.0f));
                canvas2.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.n);
                canvas2.restore();
                canvas2.save();
                float f49 = this.O;
                z23Var3.e(z23Var3.r);
                canvas2.scale(f49, f49, (z23Var3.r / 2.0f) + z23Var3.z + f13 + cn.M(12.0f), (i11 - cn.M(f14)) + cn.M(f15));
                canvas2.translate(f13 + cn.M(12.0f), i11 - cn.M(f14));
                z23Var3.d = oqaVar.b(f12, 1);
                z23Var3.a(canvas2);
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
        int i3 = d7c.Gl;
        z6c z6cVar = this.n0;
        int u0 = d7c.u0(i3, z6cVar);
        TextPaint textPaint = this.h;
        textPaint.setColor(u0);
        if (z6cVar != null) {
            paint = z6cVar.c("paintChatComposeBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = d7c.W0("paintChatComposeBackground");
        }
        int alpha = paint.getAlpha();
        int alpha2 = textPaint.getAlpha();
        paint.setAlpha((int) (alpha * this.W));
        if (this.w != null) {
            float f = this.O;
            if (f < 1.0f) {
                textPaint.setAlpha((int) ((1.0f - f) * alpha2 * this.W));
                float height = ((((i2 - i) - this.w.getHeight()) / 2.0f) + i) - (cn.M(10.0f) * this.O);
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
                float M = ((1.0f - this.O) * cn.M(10.0f)) + (((i2 - i) - this.x.getHeight()) / 2.0f) + i;
                canvas.save();
                canvas.translate((this.c - this.I) / 2.0f, M);
                this.x.draw(canvas);
                canvas.restore();
            }
        }
        textPaint.setAlpha(alpha2);
        paint.setAlpha(alpha);
    }

    public final boolean d() {
        if (this.W > 0.0f && !this.V) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.Dialog dialog;
        if (this.d0 != 0 && (dialog = (TLRPC.Dialog) cq7.w1(this.i0).W.f(this.d0)) != null) {
            int i3 = dialog.unread_count;
            boolean z = true;
            this.g0.c(i3, true);
            if (i3 <= 0) {
                z = false;
            }
            this.f0 = z;
            tt1 tt1Var = this.e0;
            if (tt1Var != null) {
                tt1Var.invalidate();
            }
        }
    }

    public final void e(boolean z, final tt1 tt1Var) {
        AnimatorSet animatorSet = this.N;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.N.cancel();
        }
        float f = this.O;
        if (z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final lh2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    tt1 tt1Var2 = tt1Var;
                    lh2 lh2Var = this.b;
                    switch (b) {
                        case 0:
                            lh2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            tt1Var2.invalidate();
                            lh2Var.X.invalidate();
                            return;
                        case 1:
                            lh2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            tt1Var2.invalidate();
                            return;
                        case 2:
                            lh2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            tt1Var2.invalidate();
                            return;
                        case 3:
                            lh2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            tt1Var2.invalidate();
                            return;
                        default:
                            lh2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            lh2Var.X.invalidate();
                            tt1Var2.invalidate();
                            return;
                    }
                }
            });
            ofFloat.setInterpolator(k93.h);
            ofFloat.setDuration(250L);
            this.P = 0.0f;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final lh2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    tt1 tt1Var2 = tt1Var;
                    lh2 lh2Var = this.b;
                    switch (b) {
                        case 0:
                            lh2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            tt1Var2.invalidate();
                            lh2Var.X.invalidate();
                            return;
                        case 1:
                            lh2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            tt1Var2.invalidate();
                            return;
                        case 2:
                            lh2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            tt1Var2.invalidate();
                            return;
                        case 3:
                            lh2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            tt1Var2.invalidate();
                            return;
                        default:
                            lh2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            lh2Var.X.invalidate();
                            tt1Var2.invalidate();
                            return;
                    }
                }
            });
            k93 k93Var = k93.j;
            ofFloat2.setInterpolator(k93Var);
            ofFloat2.setDuration(180L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, -0.5f);
            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final lh2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    tt1 tt1Var2 = tt1Var;
                    lh2 lh2Var = this.b;
                    switch (b) {
                        case 0:
                            lh2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            tt1Var2.invalidate();
                            lh2Var.X.invalidate();
                            return;
                        case 1:
                            lh2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            tt1Var2.invalidate();
                            return;
                        case 2:
                            lh2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            tt1Var2.invalidate();
                            return;
                        case 3:
                            lh2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            tt1Var2.invalidate();
                            return;
                        default:
                            lh2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            lh2Var.X.invalidate();
                            tt1Var2.invalidate();
                            return;
                    }
                }
            });
            ofFloat3.setInterpolator(k93Var);
            ofFloat3.setDuration(120L);
            ValueAnimator ofFloat4 = ValueAnimator.ofFloat(-0.5f, 0.0f);
            ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final lh2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    tt1 tt1Var2 = tt1Var;
                    lh2 lh2Var = this.b;
                    switch (b) {
                        case 0:
                            lh2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            tt1Var2.invalidate();
                            lh2Var.X.invalidate();
                            return;
                        case 1:
                            lh2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            tt1Var2.invalidate();
                            return;
                        case 2:
                            lh2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            tt1Var2.invalidate();
                            return;
                        case 3:
                            lh2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            tt1Var2.invalidate();
                            return;
                        default:
                            lh2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            lh2Var.X.invalidate();
                            tt1Var2.invalidate();
                            return;
                    }
                }
            });
            ofFloat4.setInterpolator(k93Var);
            ofFloat4.setDuration(100L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.N = animatorSet2;
            animatorSet2.addListener(new v5(this, tt1Var, (byte) 17));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(ofFloat2, ofFloat3, ofFloat4);
            this.N.playTogether(ofFloat, animatorSet3);
            this.N.start();
            return;
        }
        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(f, 0.0f);
        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final lh2 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                tt1 tt1Var2 = tt1Var;
                lh2 lh2Var = this.b;
                switch (b) {
                    case 0:
                        lh2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        tt1Var2.invalidate();
                        lh2Var.X.invalidate();
                        return;
                    case 1:
                        lh2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        tt1Var2.invalidate();
                        return;
                    case 2:
                        lh2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        tt1Var2.invalidate();
                        return;
                    case 3:
                        lh2Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        tt1Var2.invalidate();
                        return;
                    default:
                        lh2Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        lh2Var.X.invalidate();
                        tt1Var2.invalidate();
                        return;
                }
            }
        });
        ofFloat5.setInterpolator(k93.f);
        ofFloat5.setDuration(220L);
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.N = animatorSet4;
        animatorSet4.playTogether(ofFloat5);
        this.N.start();
    }

    public final void f() {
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
            TLRPC.Chat O0 = cq7.w1(i3).O0(Long.valueOf(-c.id));
            this.K = O0;
            if (O0 == null) {
                this.K = cq7.w1(i3).O0(Long.valueOf(c.id));
            }
            le0 le0Var = new le0((z6c) null);
            le0Var.p(this.K);
            this.J.c0(tz5.a(1, this.K), "50_50", le0Var, null, yuc.h(0).f(), 0);
            cq7.w1(i3).s0(c.id, 0, null);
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

    public final void g(TLRPC.Chat chat) {
        boolean z;
        int i;
        if (chat == null) {
            f();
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
        le0 le0Var = new le0((z6c) null);
        le0Var.p(this.K);
        this.J.c0(tz5.a(1, this.K), "50_50", le0Var, null, yuc.h(0).f(), 0);
        int i2 = this.i0;
        cq7.w1(i2).s0(-chat.id, 0, null);
        TLRPC.Dialog U0 = cq7.w1(i2).U0(-chat.id);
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

    public final void h() {
        TLRPC.TL_forumTopic tL_forumTopic;
        rn rnVar;
        tt1 tt1Var;
        tt1 tt1Var2;
        rn rnVar2;
        TLRPC.Message message;
        TLRPC.Message message2;
        boolean z = false;
        this.Z = false;
        this.a0 = false;
        mx4 mx4Var = null;
        this.K = null;
        this.d0 = 0L;
        ImageReceiver imageReceiver = this.J;
        imageReceiver.f();
        int i = this.i0;
        ArrayList m = cq7.w1(i).m4.m(-this.m0);
        if (m != null && m.size() > 1) {
            tL_forumTopic = null;
            for (int i2 = 0; i2 < m.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) m.get(i2);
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
            z6c z6cVar = this.n0;
            if (i3 == 1) {
                tt1 tt1Var3 = this.e0;
                if (tt1Var3 != null && (rnVar2 = this.p0) != null) {
                    rnVar2.o(tt1Var3);
                }
                this.p0 = null;
                Context context = this.X.getContext();
                int i4 = d7c.ld;
                mx4 c = nx4.c(context, 1.0f, d7c.u0(i4, z6cVar), true);
                if (c != null) {
                    mx4Var = c;
                }
                this.q0 = mx4Var;
                this.r0 = d7c.u0(i4, z6cVar);
                imageReceiver.f0(c);
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                rn rnVar3 = this.p0;
                if (rnVar3 == null || rnVar3.h() != tL_forumTopic.icon_emoji_id) {
                    rn rnVar4 = this.p0;
                    if (rnVar4 != null && (tt1Var = this.e0) != null) {
                        rnVar4.o(tt1Var);
                    }
                    rn rnVar5 = new rn(22, i, tL_forumTopic.icon_emoji_id);
                    this.p0 = rnVar5;
                    int u0 = d7c.u0(d7c.Tc, z6cVar);
                    this.s0 = u0;
                    rnVar5.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                rn rnVar6 = this.p0;
                if (rnVar6 != null && (tt1Var2 = this.e0) != null) {
                    rnVar6.b(tt1Var2);
                }
                imageReceiver.f0(null);
            } else {
                tt1 tt1Var4 = this.e0;
                if (tt1Var4 != null && (rnVar = this.p0) != null) {
                    rnVar.o(tt1Var4);
                }
                this.p0 = null;
                imageReceiver.f0(nx4.e(tL_forumTopic));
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
