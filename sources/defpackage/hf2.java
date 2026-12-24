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
public final class hf2 implements tw7 {
    public int E;
    public int F;
    public final ImageReceiver G;
    public TLRPC.Chat H;
    public TLRPC.TL_forumTopic I;
    public long J;
    public AnimatorSet K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public float P;
    public long Q;
    public float R;
    public boolean S;
    public float T;
    public final View U;
    public long V;
    public boolean W;
    public boolean X;
    public final boolean Y;
    public ep1 Z;
    public int a;
    public long a0;
    public int b;
    public yr1 b0;
    public int c;
    public boolean c0;
    public float d;
    public final r03 d0;
    public final Paint e;
    public final int[] e0;
    public final TextPaint f;
    public final int f0;
    public final int g0;
    public final TextPaint h;
    public final int h0;
    public final long i0;
    public final long j0;
    public final k0c k0;
    public final wja l0;
    public qm m0;
    public final Paint n;
    public os4 n0;
    public int o0;
    public int p0;
    public float q0;
    Path r;
    public StaticLayout s;
    public StaticLayout w;
    public StaticLayout x;
    public int y;

    public hf2(int i, View view, long j, int i2, int i3, long j2, k0c k0cVar) {
        Paint paint = new Paint(1);
        this.e = paint;
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.h = textPaint2;
        Paint paint2 = new Paint(1);
        this.n = paint2;
        this.r = new Path();
        this.J = 0L;
        this.c0 = true;
        r03 r03Var = new r03(null, null, true);
        this.d0 = r03Var;
        this.e0 = new int[3];
        this.q0 = 1.0f;
        this.U = view;
        this.f0 = i;
        this.j0 = j;
        this.g0 = i2;
        this.h0 = i3;
        this.i0 = j2;
        this.Y = pk7.u1(i).w2(j);
        this.k0 = k0cVar;
        this.l0 = new wja(k0cVar);
        this.G = new ImageReceiver(view);
        paint.setStrokeWidth(bm.O(2.8f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        r03Var.y = 3;
        r03Var.G = (byte) 1;
        r03Var.e = textPaint;
        textPaint.setTextSize(bm.M(13.0f));
        textPaint.setTypeface(bm.o());
        textPaint2.setTextSize(bm.M(14.0f));
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public static TLRPC.Dialog c(long j, int i, int i2, boolean z, int[] iArr) {
        ArrayList W0;
        TLRPC.Dialog c;
        TLRPC.Dialog c2;
        pk7 u1 = pk7.u1(k5.a(znc.t0).a);
        SparseArray sparseArray = u1.w;
        iArr[0] = 0;
        iArr[1] = i;
        iArr[2] = i2;
        if (i2 != 0) {
            vj7 vj7Var = (vj7) u1.L0.get(i2);
            if (vj7Var != null) {
                W0 = vj7Var.k;
            } else {
                return null;
            }
        } else {
            W0 = u1.W0(i);
        }
        for (int i3 = 0; i3 < W0.size(); i3++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i3);
            TLRPC.Chat M0 = u1.M0(Long.valueOf(-dialog.id));
            if (M0 != null && dialog.id != j && dialog.unread_count > 0 && qi3.x(dialog) && !M0.megagroup && !u1.H2(dialog.id, false) && u1.G1(M0.restriction_reason) == null) {
                return dialog;
            }
        }
        if (z) {
            if (i2 != 0) {
                for (int i4 = 0; i4 < u1.I0.size(); i4++) {
                    int i5 = ((vj7) u1.I0.get(i4)).a;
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

    public final void a(Canvas canvas, yr1 yr1Var, float f, float f2) {
        float f3;
        int i;
        float f4;
        float f5;
        TextPaint textPaint;
        int i2;
        float f6;
        float f7;
        r03 r03Var;
        RectF rectF;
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
        k0c k0cVar = this.k0;
        r03 r03Var2 = this.d0;
        RectF rectF3 = r03Var2.f;
        if (this.b0 != yr1Var) {
            this.b0 = yr1Var;
            qm qmVar = this.m0;
            if (qmVar != null) {
                qmVar.b(yr1Var);
            }
        }
        r03Var2.F = yr1Var;
        float M = bm.M(110.0f) * f;
        if (M < bm.M(8.0f)) {
            return;
        }
        if (f < 0.2f) {
            f3 = 5.0f * f * f2;
        } else {
            f3 = f2;
        }
        try {
            if (this.n0 != null && (tL_forumTopic = this.I) != null && tL_forumTopic.id == 1 && (u02 = p0c.u0(p0c.ld, k0cVar)) != this.o0) {
                this.o0 = u02;
                this.n0.a(u02);
            }
            if (this.m0 != null && (u0 = p0c.u0(p0c.Tc, k0cVar)) != this.p0) {
                this.p0 = u0;
                this.m0.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (p0c.g1(k0cVar)) {
            i = p0c.Ca;
        } else {
            i = p0c.Tc;
        }
        int u03 = p0c.u0(i, k0cVar);
        TextPaint textPaint3 = this.f;
        textPaint3.setColor(u03);
        Paint paint2 = this.e;
        paint2.setColor(u03);
        this.h.setColor(p0c.u0(p0c.Ge, k0cVar));
        int alpha = textPaint3.getAlpha();
        int alpha2 = paint2.getAlpha();
        this.q0 = f3;
        int i7 = (int) (alpha * f3);
        textPaint3.setAlpha(i7);
        int i8 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if ((i8 >= 0 && this.R < 1.0f) || (f < 1.0f && this.R == 1.0f)) {
            f4 = 1.0f;
            f5 = f3;
            long currentTimeMillis = System.currentTimeMillis();
            textPaint = textPaint3;
            if (currentTimeMillis - this.Q > 100) {
                try {
                    yr1Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                this.Q = currentTimeMillis;
            }
            this.R = f;
        } else {
            f4 = 1.0f;
            f5 = f3;
            textPaint = textPaint3;
        }
        boolean z2 = this.N;
        if (i8 == 0) {
            if (!z2) {
                this.N = true;
                this.O = true;
                e(true, yr1Var);
                this.V = System.currentTimeMillis();
            }
        } else if (z2) {
            this.N = false;
            e(false, yr1Var);
        }
        float f16 = this.c / 2.0f;
        float f17 = this.M * (-bm.M(4.0f));
        if (this.S) {
            M -= f17;
        }
        float f18 = M;
        float f19 = f18 / 2.0f;
        float max = Math.max(0.0f, Math.min(this.d, (f19 - (bm.M(16.0f) * f)) - bm.M(4.0f)));
        float max2 = (f4 - this.L) * ((Math.max(0.0f, Math.min(this.d * f, f19 - (bm.M(8.0f) * f))) * 2.0f) - bm.N(16.0f));
        float f20 = this.L;
        float M2 = (bm.M(56.0f) * f20) + max2;
        int i9 = (f20 > f4 ? 1 : (f20 == f4 ? 0 : -1));
        wja wjaVar = this.l0;
        if (i9 >= 0 && !this.S) {
            i2 = alpha;
            paint = paint2;
            r03Var = r03Var2;
            rectF = rectF3;
            f8 = M2;
            i5 = alpha2;
            f9 = f18;
            i4 = i7;
        } else {
            float f21 = -f18;
            float M3 = (this.L * (bm.M(56.0f) + f21)) + ((f4 - this.L) * (-bm.M(8.0f)));
            RectF rectF4 = bm.P;
            i2 = alpha;
            rectF4.set(f16 - max, f21, f16 + max, M3);
            if (this.L > 0.0f && !this.S) {
                float M4 = bm.M(16.0f) * this.L;
                rectF4.inset(M4, M4);
                f6 = f4 - this.L;
            } else {
                f6 = f4;
            }
            if (this.X) {
                this.r.reset();
                float width = rectF4.width() * 0.2f;
                float width2 = rectF4.width() * 0.1f;
                float width3 = rectF4.width() * 0.03f;
                float f22 = width2 / 2.0f;
                float height = rectF4.height() - width2;
                f7 = f21;
                rectF = rectF3;
                r03Var = r03Var2;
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
                canvas2.drawPath(this.r, wjaVar.b(this.q0, 1));
            } else {
                f7 = f21;
                r03Var = r03Var2;
                rectF = rectF3;
                f8 = M2;
                i3 = alpha2;
                float f30 = this.d;
                canvas2.drawRoundRect(rectF4, f30, f30, wjaVar.b(this.q0 * f6, 1));
            }
            float f31 = f4;
            float z3 = ho4.z(f31, f, bm.M(8.0f), f7 + bm.M(24.0f)) - (bm.M(36.0f) * this.L);
            canvas2.save();
            rectF4.inset(bm.M(f31), bm.M(f31));
            canvas2.clipRect(rectF4);
            float f32 = this.L;
            if (f32 > 0.0f) {
                paint2.setAlpha((int) ((f31 - f32) * 255.0f));
            }
            canvas2.save();
            float M5 = (bm.M(24.0f) * f) / bm.O(24.0f);
            canvas2.scale(M5, M5, f16, z3 - bm.M(20.0f));
            canvas2.translate(f16 - bm.N(12.0f), z3 - bm.M(12.0f));
            i4 = i7;
            f9 = f18;
            canvas2.drawLine(bm.O(12.5f), bm.O(4.0f), bm.O(12.5f), bm.O(22.0f), paint2);
            canvas.drawLine(bm.O(3.5f), bm.O(12.0f), bm.O(12.5f), bm.O(3.5f), paint2);
            canvas2 = canvas;
            canvas2.drawLine(bm.O(21.5f), bm.O(12.0f), bm.O(12.5f), bm.O(3.5f), paint2);
            canvas2.restore();
            if (this.S) {
                float f33 = xu2.f(f7 - bm.M(2.0f), this.L, (1.0f - this.L) * (((-bm.M(8.0f)) - (bm.N(8.0f) * f)) - f8), f17);
                i5 = i3;
                paint2.setAlpha(i5);
                canvas2.save();
                canvas2.scale(f, f, f16, bm.M(28.0f) + f33);
                float M6 = f33 + bm.M(28.0f);
                if (!this.O) {
                    paint = paint2;
                } else {
                    float f34 = this.P;
                    if (f34 < 1.0f) {
                        f34 += 0.07272727f;
                        this.P = f34;
                        if (f34 > 1.0f) {
                            this.P = 1.0f;
                            f34 = 1.0f;
                        }
                    }
                    if (f34 > 0.5f) {
                        f10 = 1.0f;
                    } else {
                        f10 = f34 / 0.5f;
                    }
                    if (f34 < 0.5f) {
                        f11 = 0.0f;
                    } else {
                        f11 = (f34 - 0.5f) / 0.5f;
                    }
                    canvas2.save();
                    canvas2.clipRect(rectF4);
                    canvas2.translate(f16 - bm.M(24.0f), M6 - bm.M(24.0f));
                    float M7 = bm.M(16.0f);
                    float M8 = bm.M(26.0f);
                    float M9 = bm.M(22.0f);
                    float M10 = bm.M(32.0f);
                    float M11 = bm.M(32.0f);
                    float M12 = bm.M(20.0f);
                    float f35 = 1.0f - f10;
                    canvas2.drawLine(M7, M8, (M9 * f10) + (M7 * f35), (f10 * M10) + (f35 * M8), paint2);
                    if (f11 > 0.0f) {
                        float f36 = 1.0f - f11;
                        float f37 = (M12 * f11) + (f36 * M10);
                        canvas2 = canvas;
                        canvas2.drawLine(M9, M10, (M11 * f11) + (M9 * f36), f37, paint2);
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
        if (this.s != null && this.L > 0.0f) {
            textPaint2 = textPaint;
            textPaint2.setAlpha(i4);
            float M13 = (((1.0f - this.L) * bm.M(20.0f)) - (bm.M(36.0f) * this.L)) + f17;
            RectF rectF5 = bm.P;
            float f38 = (i6 - this.y) / 2.0f;
            rectF5.set(f38, M13, this.c - f38, this.s.getHeight() + M13);
            rectF5.inset(-bm.M(8.0f), -bm.M(4.0f));
            f12 = f5;
            f13 = f16;
            canvas2.drawRoundRect(rectF5, bm.M(15.0f), bm.M(15.0f), wjaVar.b(f12, 1));
            canvas2.save();
            canvas2.translate((this.c - this.y) / 2.0f, M13);
            this.s.draw(canvas2);
            canvas2.restore();
        } else {
            f12 = f5;
            f13 = f16;
            textPaint2 = textPaint;
        }
        if (!this.S && f8 > 0.0f) {
            float f39 = xu2.f((-f9) + bm.M(4.0f), this.L, (1.0f - this.L) * (((-bm.M(8.0f)) - (bm.N(8.0f) * f)) - f8), f17);
            qm qmVar2 = this.m0;
            if (qmVar2 == null || (imageReceiver = qmVar2.k) == null) {
                imageReceiver = this.G;
            }
            ImageReceiver imageReceiver2 = imageReceiver;
            imageReceiver2.setAlpha(f12);
            float f40 = f8 / 2.0f;
            imageReceiver2.o0((int) f40);
            float f41 = f8;
            imageReceiver2.g0(f13 - f40, f39, f41, f41);
            if (this.Y && imageReceiver2.s() != null && (imageReceiver2.s() instanceof jp2) && (((jp2) imageReceiver2.s()).b instanceof w96)) {
                ((w96) ((jp2) imageReceiver2.s()).b).i = f;
            }
            if (this.L > 0.0f && this.c0) {
                float f42 = imageReceiver2.L0;
                float f43 = imageReceiver2.M0;
                canvas2.saveLayerAlpha(f42, f43, imageReceiver2.N0 + f42, imageReceiver2.O0 + f43, 255, 31);
                imageReceiver2.g(canvas2);
                float f44 = this.L;
                r03 r03Var3 = r03Var;
                r03Var3.e(r03Var3.r);
                canvas2.scale(f44, f44, (r03Var3.r / 2.0f) + r03Var3.z + f13 + bm.M(12.0f), (f39 - bm.M(6.0f)) + bm.M(14.0f));
                canvas2.translate(f13 + bm.M(12.0f), f39 - bm.M(6.0f));
                float f45 = r03Var3.k;
                if (f45 != 1.0f) {
                    int i10 = r03Var3.c;
                    f14 = 6.0f;
                    if (i10 == 0 || i10 == 1) {
                        f15 = 14.0f;
                        rectF2 = rectF;
                        r03Var3.e(r03Var3.r);
                        float M14 = (r03Var3.w - bm.M(23.0f)) / 2.0f;
                        float f46 = r03Var3.A;
                        rectF2.set(f46, M14, r03Var3.r + f46 + bm.M(11.0f), bm.M(23.0f) + M14);
                    } else {
                        float f47 = f45 * 2.0f;
                        if (f47 > 1.0f) {
                            f47 = 1.0f;
                        }
                        float M15 = (r03Var3.w - bm.M(23.0f)) / 2.0f;
                        int i11 = r03Var3.r;
                        int i12 = r03Var3.q;
                        if (i11 == i12) {
                            z = i11;
                            f15 = 14.0f;
                        } else {
                            f15 = 14.0f;
                            z = ho4.z(1.0f, f47, i12, i11 * f47);
                        }
                        r03Var3.e(z);
                        float f48 = r03Var3.A;
                        rectF2 = rectF;
                        rectF2.set(f48, M15, z + f48 + bm.M(11.0f), bm.M(23.0f) + M15);
                    }
                } else {
                    f14 = 6.0f;
                    f15 = 14.0f;
                    rectF2 = rectF;
                    r03Var3.e(r03Var3.r);
                    float M16 = (r03Var3.w - bm.M(23.0f)) / 2.0f;
                    float f49 = r03Var3.A;
                    rectF2.set(f49, M16, r03Var3.r + f49 + bm.M(11.0f), bm.M(23.0f) + M16);
                }
                rectF2.inset(-bm.M(2.0f), -bm.M(2.0f));
                canvas2.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.n);
                canvas2.restore();
                canvas2.save();
                float f50 = this.L;
                r03Var3.e(r03Var3.r);
                canvas2.scale(f50, f50, (r03Var3.r / 2.0f) + r03Var3.z + f13 + bm.M(12.0f), (f39 - bm.M(f14)) + bm.M(f15));
                canvas2.translate(f13 + bm.M(12.0f), f39 - bm.M(f14));
                r03Var3.d = wjaVar.b(f12, 1);
                r03Var3.a(canvas2);
                canvas2.restore();
            } else {
                imageReceiver2.g(canvas2);
            }
            imageReceiver2.setAlpha(1.0f);
        }
        textPaint2.setAlpha(i2);
        paint.setAlpha(i5);
    }

    public final void b(Canvas canvas, int i, int i2) {
        Paint paint;
        int i3 = p0c.Gl;
        k0c k0cVar = this.k0;
        int u0 = p0c.u0(i3, k0cVar);
        TextPaint textPaint = this.h;
        textPaint.setColor(u0);
        if (k0cVar != null) {
            paint = k0cVar.c("paintChatComposeBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = p0c.V0("paintChatComposeBackground");
        }
        int alpha = paint.getAlpha();
        int alpha2 = textPaint.getAlpha();
        paint.setAlpha((int) (alpha * this.T));
        if (this.w != null) {
            float f = this.L;
            if (f < 1.0f) {
                textPaint.setAlpha((int) ((1.0f - f) * alpha2 * this.T));
                float height = ((((i2 - i) - this.w.getHeight()) / 2.0f) + i) - (bm.M(10.0f) * this.L);
                canvas.save();
                canvas.translate((this.c - this.E) / 2.0f, height);
                this.w.draw(canvas);
                canvas.restore();
            }
        }
        if (this.x != null) {
            float f2 = this.L;
            if (f2 > 0.0f) {
                textPaint.setAlpha((int) (alpha2 * f2 * this.T));
                float M = ((1.0f - this.L) * bm.M(10.0f)) + (((i2 - i) - this.x.getHeight()) / 2.0f) + i;
                canvas.save();
                canvas.translate((this.c - this.F) / 2.0f, M);
                this.x.draw(canvas);
                canvas.restore();
            }
        }
        textPaint.setAlpha(alpha2);
        paint.setAlpha(alpha);
    }

    public final boolean d() {
        if (this.T > 0.0f && !this.S) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.Dialog dialog;
        if (this.a0 != 0 && (dialog = (TLRPC.Dialog) pk7.u1(this.f0).T.f(this.a0)) != null) {
            int i3 = dialog.unread_count;
            boolean z = true;
            this.d0.c(i3, true);
            if (i3 <= 0) {
                z = false;
            }
            this.c0 = z;
            yr1 yr1Var = this.b0;
            if (yr1Var != null) {
                yr1Var.invalidate();
            }
        }
    }

    public final void e(boolean z, final yr1 yr1Var) {
        AnimatorSet animatorSet = this.K;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.K.cancel();
        }
        float f = this.L;
        if (z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final hf2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    yr1 yr1Var2 = yr1Var;
                    hf2 hf2Var = this.b;
                    switch (b) {
                        case 0:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            hf2Var.U.invalidate();
                            return;
                        case 1:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            return;
                        case 2:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            return;
                        case 3:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            return;
                        default:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            hf2Var.U.invalidate();
                            yr1Var2.invalidate();
                            return;
                    }
                }
            });
            ofFloat.setInterpolator(a73.h);
            ofFloat.setDuration(250L);
            this.M = 0.0f;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final hf2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    yr1 yr1Var2 = yr1Var;
                    hf2 hf2Var = this.b;
                    switch (b) {
                        case 0:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            hf2Var.U.invalidate();
                            return;
                        case 1:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            return;
                        case 2:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            return;
                        case 3:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            return;
                        default:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            hf2Var.U.invalidate();
                            yr1Var2.invalidate();
                            return;
                    }
                }
            });
            a73 a73Var = a73.j;
            ofFloat2.setInterpolator(a73Var);
            ofFloat2.setDuration(180L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, -0.5f);
            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final hf2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    yr1 yr1Var2 = yr1Var;
                    hf2 hf2Var = this.b;
                    switch (b) {
                        case 0:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            hf2Var.U.invalidate();
                            return;
                        case 1:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            return;
                        case 2:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            return;
                        case 3:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            return;
                        default:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            hf2Var.U.invalidate();
                            yr1Var2.invalidate();
                            return;
                    }
                }
            });
            ofFloat3.setInterpolator(a73Var);
            ofFloat3.setDuration(120L);
            ValueAnimator ofFloat4 = ValueAnimator.ofFloat(-0.5f, 0.0f);
            ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final hf2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    yr1 yr1Var2 = yr1Var;
                    hf2 hf2Var = this.b;
                    switch (b) {
                        case 0:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            hf2Var.U.invalidate();
                            return;
                        case 1:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            return;
                        case 2:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            return;
                        case 3:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            return;
                        default:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            hf2Var.U.invalidate();
                            yr1Var2.invalidate();
                            return;
                    }
                }
            });
            ofFloat4.setInterpolator(a73Var);
            ofFloat4.setDuration(100L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.K = animatorSet2;
            animatorSet2.addListener(new v5(this, yr1Var, (byte) 17));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(ofFloat2, ofFloat3, ofFloat4);
            this.K.playTogether(ofFloat, animatorSet3);
            this.K.start();
            return;
        }
        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(f, 0.0f);
        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final hf2 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                yr1 yr1Var2 = yr1Var;
                hf2 hf2Var = this.b;
                switch (b) {
                    case 0:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        hf2Var.U.invalidate();
                        return;
                    case 1:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        return;
                    case 2:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        return;
                    case 3:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        return;
                    default:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        hf2Var.U.invalidate();
                        yr1Var2.invalidate();
                        return;
                }
            }
        });
        ofFloat5.setInterpolator(a73.f);
        ofFloat5.setDuration(220L);
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.K = animatorSet4;
        animatorSet4.playTogether(ofFloat5);
        this.K.start();
    }

    public final void f() {
        boolean z;
        boolean z2 = false;
        this.W = false;
        this.I = null;
        long j = this.j0;
        int i = this.g0;
        int i2 = this.h0;
        int[] iArr = this.e0;
        TLRPC.Dialog c = c(j, i, i2, true, iArr);
        if (c != null) {
            this.a0 = c.id;
            if (iArr[0] == 1) {
                z = true;
            } else {
                z = false;
            }
            this.X = z;
            this.a = iArr[1];
            this.b = iArr[2];
            this.S = false;
            int i3 = this.f0;
            TLRPC.Chat M0 = pk7.u1(i3).M0(Long.valueOf(-c.id));
            this.H = M0;
            if (M0 == null) {
                this.H = pk7.u1(i3).M0(Long.valueOf(c.id));
            }
            ad0 ad0Var = new ad0((k0c) null);
            ad0Var.p(this.H);
            this.G.b0(gu5.a(1, this.H), "50_50", ad0Var, null, znc.h(0).f(), 0);
            pk7.u1(i3).r0(c.id, 0, null);
            int i4 = c.unread_count;
            this.d0.c(i4, false);
            if (i4 > 0) {
                z2 = true;
            }
            this.c0 = z2;
            return;
        }
        this.H = null;
        this.X = false;
        this.S = true;
    }

    public final void g(TLRPC.Chat chat) {
        boolean z;
        int i;
        if (chat == null) {
            f();
            return;
        }
        this.a0 = -chat.id;
        int[] iArr = this.e0;
        boolean z2 = false;
        if (iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        this.X = z;
        this.a = iArr[1];
        this.b = iArr[2];
        this.S = false;
        this.H = chat;
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.p(this.H);
        this.G.b0(gu5.a(1, this.H), "50_50", ad0Var, null, znc.h(0).f(), 0);
        int i2 = this.f0;
        pk7.u1(i2).r0(-chat.id, 0, null);
        TLRPC.Dialog S0 = pk7.u1(i2).S0(-chat.id);
        if (S0 == null) {
            i = 0;
        } else {
            i = S0.unread_count;
        }
        this.d0.c(i, false);
        if (i > 0) {
            z2 = true;
        }
        this.c0 = z2;
        this.W = true;
        this.I = null;
    }

    public final void h() {
        TLRPC.TL_forumTopic tL_forumTopic;
        qm qmVar;
        yr1 yr1Var;
        yr1 yr1Var2;
        qm qmVar2;
        TLRPC.Message message;
        TLRPC.Message message2;
        boolean z = false;
        this.W = false;
        this.X = false;
        os4 os4Var = null;
        this.H = null;
        this.a0 = 0L;
        ImageReceiver imageReceiver = this.G;
        imageReceiver.f();
        int i = this.f0;
        ArrayList m = pk7.u1(i).j4.m(-this.j0);
        if (m != null && m.size() > 1) {
            tL_forumTopic = null;
            for (int i2 = 0; i2 < m.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) m.get(i2);
                if (tL_forumTopic2.id != this.i0 && !tL_forumTopic2.hidden && tL_forumTopic2.unread_count > 0 && (tL_forumTopic == null || ((message = tL_forumTopic2.topMessage) != null && (message2 = tL_forumTopic.topMessage) != null && message.date > message2.date))) {
                    tL_forumTopic = tL_forumTopic2;
                }
            }
        } else {
            tL_forumTopic = null;
        }
        if (tL_forumTopic != null) {
            this.S = false;
            this.I = tL_forumTopic;
            int i3 = tL_forumTopic.id;
            k0c k0cVar = this.k0;
            if (i3 == 1) {
                yr1 yr1Var3 = this.b0;
                if (yr1Var3 != null && (qmVar2 = this.m0) != null) {
                    qmVar2.o(yr1Var3);
                }
                this.m0 = null;
                Context context = this.U.getContext();
                int i4 = p0c.ld;
                os4 c = ps4.c(context, 1.0f, p0c.u0(i4, k0cVar), true);
                if (c != null) {
                    os4Var = c;
                }
                this.n0 = os4Var;
                this.o0 = p0c.u0(i4, k0cVar);
                imageReceiver.e0(c);
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                qm qmVar3 = this.m0;
                if (qmVar3 == null || qmVar3.h() != tL_forumTopic.icon_emoji_id) {
                    qm qmVar4 = this.m0;
                    if (qmVar4 != null && (yr1Var = this.b0) != null) {
                        qmVar4.o(yr1Var);
                    }
                    qm qmVar5 = new qm(22, i, tL_forumTopic.icon_emoji_id);
                    this.m0 = qmVar5;
                    int u0 = p0c.u0(p0c.Tc, k0cVar);
                    this.p0 = u0;
                    qmVar5.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                qm qmVar6 = this.m0;
                if (qmVar6 != null && (yr1Var2 = this.b0) != null) {
                    qmVar6.b(yr1Var2);
                }
                imageReceiver.e0(null);
            } else {
                yr1 yr1Var4 = this.b0;
                if (yr1Var4 != null && (qmVar = this.m0) != null) {
                    qmVar.o(yr1Var4);
                }
                this.m0 = null;
                imageReceiver.e0(ps4.e(tL_forumTopic));
            }
            int i5 = tL_forumTopic.unread_count;
            this.d0.c(i5, false);
            if (i5 > 0) {
                z = true;
            }
            this.c0 = z;
            return;
        }
        this.I = null;
        this.S = true;
    }
}
