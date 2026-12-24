package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class gd2 {
    public final yd2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public gd2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    public final void a(android.graphics.Canvas r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd2.a(android.graphics.Canvas, float, float):void");
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float f3;
        int i2;
        float M;
        int i3;
        float M2;
        float V1;
        float f4;
        float f5;
        float f6;
        int i4;
        int i5;
        float videoTranscriptionProgress;
        float videoTranscriptionProgress2;
        boolean z;
        float f7;
        Paint paint;
        float f8;
        boolean z2;
        canvas.save();
        yd2 yd2Var = this.a;
        fe2 fe2Var = yd2Var.Ab;
        int j2 = yd2Var.j2(i);
        int currentBackgroundRight = yd2Var.getCurrentBackgroundRight() - yd2Var.getCurrentBackgroundLeft();
        if (yd2Var.F) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int min = Math.min(j2, bm.M(f3) + currentBackgroundRight);
        if (yd2Var.R1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M3 = min - bm.M(i2 + 128);
        if (yd2Var.M4 == null) {
            fd2 fd2Var = new fd2(this, yd2Var, yd2Var.H4);
            yd2Var.M4 = fd2Var;
            fc7 fc7Var = yd2Var.T5;
            TLRPC.Message message = fc7Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && tfc.p(fc7Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            fd2Var.y(z2, false);
            yd2Var.M4.w(tfc.o(yd2Var.T5), false);
            yd2Var.M4.x(tfc.A(yd2Var.T5), false);
        }
        if (yd2Var.W8 != 0) {
            this.b = bm.V1(nu9.w(21.0f, i, M3), yd2Var.i9, 1.0f - yd2Var.getVideoTranscriptionProgress());
            V1 = bm.V1(bm.M(3.0f) + yd2Var.K4, yd2Var.j9 - bm.M(40.0f), 1.0f - yd2Var.getVideoTranscriptionProgress());
            this.c = V1;
        } else {
            float w = nu9.w(21.0f, i, M3);
            fc7 fc7Var2 = yd2Var.T5;
            if (fc7Var2 != null && fc7Var2.Y3()) {
                M = (bm.M(28.0f) * f2) + (yd2Var.getCurrentBackgroundLeft() - bm.M(40.0f));
            } else if (yd2Var.B2()) {
                M = Math.min(yd2Var.getPhotoImage().v() + bm.M(8.0f), yd2Var.getCompactRight() - bm.M(32.0f));
            } else {
                M = (bm.M(8.0f) + yd2Var.getCurrentBackgroundRight()) - (bm.M(40.0f) * f2);
            }
            this.b = bm.V1(w, M, 1.0f - yd2Var.getVideoTranscriptionProgress());
            float f9 = yd2Var.j7 + fe2Var.j0;
            if (yd2Var.J) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M4 = f9 - bm.M(28 - i3);
            wf9 wf9Var = yd2Var.O;
            if (!wf9Var.p) {
                M4 -= wf9Var.i(fe2Var.L1);
            }
            float V12 = bm.V1(M4, (yd2Var.getMediaOffsetY() + (bm.M(44.0f) + yd2Var.mb)) - bm.M(1.7f), yd2Var.getVideoTranscriptionProgress()) + bm.M(1.7f);
            float M5 = bm.M(3.0f) + yd2Var.K4;
            float M6 = V12 - bm.M(12.0f);
            if (yd2Var.T5.Y3()) {
                M2 = 0.0f;
            } else {
                M2 = bm.M(28.0f) * f2;
            }
            V1 = bm.V1(M5, M6 - M2, 1.0f - yd2Var.getVideoTranscriptionProgress());
            this.c = V1;
        }
        fd2 fd2Var2 = yd2Var.M4;
        int i6 = (int) this.b;
        int i7 = (int) V1;
        int Y1 = bm.Y1(1.0f - yd2Var.getVideoTranscriptionProgress(), bm.M(30.0f), bm.M(32.0f));
        int Y12 = bm.Y1(1.0f - yd2Var.getVideoTranscriptionProgress(), bm.M(24.0f), bm.M(32.0f));
        int Y13 = bm.Y1(1.0f - yd2Var.getVideoTranscriptionProgress(), bm.M(8.0f), bm.M(16.0f));
        Rect rect = fd2Var2.u;
        if (Y1 == rect.width() && Y12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f10 = Y1 / 2.0f;
            float f11 = Y13;
            float f12 = Y12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            fd2Var2.H = (float) ((Math.atan((f10 - f11) / f12) * 180.0d) / 3.141592653589793d);
            fd2Var2.I = (float) ((Math.atan(f10 / (f12 - f11)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + Y1, i7 + Y12);
        int min2 = Math.min(Math.min(Y1, Y12) / 2, Y13);
        fd2Var2.F = min2;
        fd2Var2.G = min2 << 1;
        fd2 fd2Var3 = yd2Var.M4;
        if (yd2Var.C2()) {
            if (yd2Var.T5.Y3()) {
                f8 = 0.02f;
            } else {
                f8 = 0.0f;
            }
            f6 = f8 + 0.06f;
        } else {
            f6 = 0.156f;
        }
        fd2Var3.B = f6;
        fd2 fd2Var4 = yd2Var.M4;
        if (yd2Var.B2()) {
            i4 = p0c.Na;
        } else {
            i4 = p0c.Tc;
        }
        int u0 = p0c.u0(i4, yd2Var.ic);
        if (yd2Var.T5.Y3()) {
            i5 = p0c.Dc;
        } else {
            i5 = p0c.lk;
        }
        int u02 = p0c.u0(i5, yd2Var.ic);
        if (yd2Var.M1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = yd2Var.getVideoTranscriptionProgress();
        }
        int f13 = fp2.f(videoTranscriptionProgress, u0, u02);
        p0c.u0(p0c.s6, yd2Var.ic);
        yd2Var.T5.X3();
        if (yd2Var.M1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - yd2Var.getVideoTranscriptionProgress();
        }
        cd9 cd9Var = fd2Var4.p;
        cd9 cd9Var2 = fd2Var4.n;
        if (fd2Var4.b != f13) {
            z = true;
        } else {
            z = false;
        }
        fd2Var4.b = f13;
        fd2Var4.c = f13;
        int p = fp2.p(f13, (int) (Color.alpha(f13) * fd2Var4.B));
        fd2Var4.a = p;
        fd2Var4.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f13);
        if (p0c.I.o()) {
            f7 = 0.3f;
        } else {
            f7 = 0.2f;
        }
        fd2Var4.d = p0c.s(p, fp2.p(f13, (int) (alpha * f7)));
        Paint paint2 = fd2Var4.f;
        if (paint2 == null) {
            paint2 = new Paint();
            fd2Var4.f = paint2;
        }
        paint2.setColor(fd2Var4.a);
        fd2Var4.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || fd2Var4.q == null) {
            int M7 = bm.M(f4);
            int i8 = fd2Var4.d;
            tx9 h0 = p0c.h0(M7, M7, M7, M7, 0, i8, i8);
            fd2Var4.q = h0;
            h0.setCallback(fd2Var4.r);
        }
        if (z) {
            cd9Var2.a0 = true;
            cd9Var2.M(fd2Var4.c, "Artboard Outlines");
            cd9Var2.j();
            cd9Var2.F(true);
            cd9Var2.R(0L);
            int alpha2 = Color.alpha(f13);
            fd2Var4.m = alpha2;
            cd9Var2.setAlpha(alpha2);
            cd9Var.a0 = true;
            cd9Var.M(fd2Var4.c, "Artboard Outlines");
            cd9Var.j();
            cd9Var.F(true);
            cd9Var.R(0L);
            int alpha3 = Color.alpha(f13);
            fd2Var4.o = alpha3;
            cd9Var.setAlpha(alpha3);
        }
        if (fd2Var4.g == null) {
            Paint paint3 = new Paint(1);
            fd2Var4.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            fd2Var4.g.setStrokeCap(Paint.Cap.ROUND);
        }
        fd2Var4.g.setColor(f13);
        yd2Var.M4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = bm.M(44.0f);
        yd2 yd2Var = this.a;
        canvas.translate(i, yd2Var.getMediaOffsetY() + M + yd2Var.mb + f);
        yd2Var.O4.draw(canvas);
        canvas.restore();
        fc7 fc7Var = yd2Var.T5;
        if (fc7Var.D != 0 && fc7Var.k.media_unread) {
            Paint paint = p0c.Q1;
            if (fc7Var.Y3()) {
                i2 = p0c.nc;
            } else {
                i2 = p0c.le;
            }
            paint.setColor(p0c.u0(i2, yd2Var.ic));
            canvas.drawCircle(bm.M(6.0f) + i + yd2Var.Q4, yd2Var.getMediaOffsetY() + bm.M(51.0f) + yd2Var.mb, bm.M(3.0f), p0c.Q1);
        }
    }

    public final void d(fc7 fc7Var, boolean z) {
        boolean z2;
        xb7 xb7Var;
        int M;
        ac7 ac7Var;
        yd2 yd2Var = this.a;
        wf9 wf9Var = yd2Var.O;
        boolean z3 = false;
        if (!yd2Var.x6 && fc7Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        yd2Var.K9 = z2;
        if ((yd2Var.k6 && !fc7Var.Y3() && (fc7Var.T1() < 0 || fc7Var.T1() == 2666000)) || (((fc7Var.y3() && fc7Var.J4()) || (fc7Var.I3() && fc7Var.k.fwd_from.from_id == null)) && ((xb7Var = yd2Var.L) == null || (xb7Var.l & 4) != 0))) {
            z3 = true;
        }
        yd2Var.A9 = z3;
        int i = 52;
        if (bm.S1()) {
            int S0 = bm.S0();
            if (yd2Var.c7) {
                i = 71;
            } else if (!z) {
                i = yd2Var.getCompactAvatarColumnDp();
            }
            M = S0 - bm.M(i + 50);
            yd2Var.g7 = Math.min(bm.M(270.0f), M);
        } else {
            int parentWidth = yd2Var.getParentWidth();
            if (yd2Var.c7) {
                i = 71;
            } else if (!z) {
                i = yd2Var.getCompactAvatarColumnDp();
            }
            M = parentWidth - bm.M(i + 50);
            yd2Var.g7 = Math.min(bm.M(270.0f), M);
        }
        if (yd2Var.L != null) {
            yd2Var.g7 = M;
        }
        int w0 = yd2Var.w0(M, fc7Var);
        yd2Var.setMessageObjectInternal(fc7Var);
        yd2Var.v0 = bm.M(82.0f) + yd2Var.mb;
        if (bm.M(76.0f) + w0 >= (yd2Var.g7 - yd2Var.S9) - bm.M(12.0f)) {
            yd2Var.v0 = bm.M(14.0f) + yd2Var.v0;
        }
        if (yd2Var.L != null && (ac7Var = yd2Var.K) != null && ac7Var.d.size() > 1) {
            if ((yd2Var.L.l & 4) == 0) {
                yd2Var.v0 -= bm.M(6.0f);
                yd2Var.X1 -= bm.M(6.0f);
            }
            if ((yd2Var.L.l & 8) == 0) {
                yd2Var.v0 -= bm.M(6.0f);
            }
        }
        if (yd2Var.I) {
            yd2Var.mb -= bm.M(1.0f);
        }
        wf9Var.getClass();
        wf9Var.o(M - bm.M(24.0f), 3);
        if (!wf9Var.p) {
            wf9Var.n = bm.M(12.0f) + wf9Var.m;
            yd2Var.j3(fc7Var);
            int i2 = wf9Var.o;
            if (i2 > yd2Var.g7) {
                yd2Var.g7 = i2;
            }
            if (bm.M(24.0f) + wf9Var.r + yd2Var.S9 > yd2Var.g7) {
                wf9Var.n = bm.M(12.0f) + wf9Var.n;
                wf9Var.k -= bm.M(12.0f);
            }
            if (!fc7Var.G0 && fc7Var.z != null) {
                wf9Var.k = bm.M(14.0f) + wf9Var.k;
            }
            yd2Var.v0 += wf9Var.n;
        }
    }

    public final void e(fc7 fc7Var, boolean z) {
        int min;
        float f;
        yd2 yd2Var = this.a;
        wf9 wf9Var = yd2Var.O;
        boolean z2 = true;
        yd2Var.K9 = !yd2Var.x6;
        if ((!yd2Var.k6 || fc7Var.Y3() || (fc7Var.T1() >= 0 && fc7Var.T1() != 2666000)) && ((!fc7Var.y3() || !fc7Var.J4()) && ((!fc7Var.I3() || fc7Var.k.fwd_from.from_id != null) && (!yd2Var.d7 || fc7Var.Y3() || (!yd2Var.o6 && (!yd2Var.p6 || !yd2Var.b7)))))) {
            z2 = false;
        }
        yd2Var.A9 = z2;
        int i = 52;
        if (bm.S1()) {
            int S0 = bm.S0();
            if (yd2Var.c7) {
                i = 71;
            } else if (!z) {
                i = yd2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(S0 - bm.M(i + 50), bm.M(270.0f));
            yd2Var.g7 = min;
        } else {
            int parentWidth = yd2Var.getParentWidth();
            if (yd2Var.c7) {
                i = 71;
            } else if (!z) {
                i = yd2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(parentWidth - bm.M(i + 50), bm.M(270.0f));
            yd2Var.g7 = min;
        }
        yd2Var.w0(min, fc7Var);
        yd2Var.setMessageObjectInternal(fc7Var);
        int M = bm.M(70.0f);
        int i2 = yd2Var.mb;
        yd2Var.v0 = M + i2;
        if (yd2Var.I) {
            yd2Var.mb = i2 - bm.M(1.0f);
        }
        wf9Var.getClass();
        if (fc7Var.Y3()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        wf9Var.o(min - bm.M(f), 3);
        if (!wf9Var.p) {
            wf9Var.n = wf9Var.m;
            if (TextUtils.isEmpty(fc7Var.z)) {
                wf9Var.n = bm.M(12.0f) + wf9Var.n;
            } else {
                wf9Var.n = bm.M(8.0f) + wf9Var.n;
            }
            int i3 = wf9Var.o;
            if (i3 > yd2Var.g7) {
                yd2Var.g7 = i3;
            }
            int M2 = bm.M(6.0f) + yd2Var.S9;
            if (fc7.k4(fc7Var.k) && !fc7Var.w4()) {
                M2 -= bm.M(3.0f);
            } else if (fc7Var.Y3()) {
                M2 += bm.M(20.5f);
            }
            int extraTimeX = yd2Var.getExtraTimeX() + M2;
            if (!yd2Var.G2() && wf9Var.r + extraTimeX >= yd2Var.g7) {
                wf9Var.n = bm.M(12.0f) + wf9Var.n;
                wf9Var.k -= bm.M(12.0f);
            }
            yd2Var.v0 += wf9Var.n;
        }
    }
}
