package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class uc2 {
    public final ld2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public uc2(ld2 ld2Var) {
        this.a = ld2Var;
    }

    public final void a(android.graphics.Canvas r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc2.a(android.graphics.Canvas, float, float):void");
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float f3;
        int i2;
        float M;
        int i3;
        float M2;
        float T1;
        float f4;
        float f5;
        int i4;
        int i5;
        float videoTranscriptionProgress;
        float videoTranscriptionProgress2;
        boolean z;
        float f6;
        Paint paint;
        boolean z2;
        canvas.save();
        ld2 ld2Var = this.a;
        sd2 sd2Var = ld2Var.yb;
        int currentBackgroundRight = ld2Var.getCurrentBackgroundRight() - ld2Var.getCurrentBackgroundLeft();
        if (ld2Var.G) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int M3 = pl.M(f3) + currentBackgroundRight;
        if (ld2Var.R1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M4 = M3 - pl.M(i2 + 128);
        if (ld2Var.M4 == null) {
            tc2 tc2Var = new tc2(this, ld2Var, ld2Var.H4);
            ld2Var.M4 = tc2Var;
            e97 e97Var = ld2Var.T5;
            TLRPC.Message message = e97Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && gac.p(e97Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            tc2Var.y(z2, false);
            ld2Var.M4.w(gac.o(ld2Var.T5), false);
            ld2Var.M4.x(gac.A(ld2Var.T5), false);
        }
        if (ld2Var.U8 != 0) {
            this.b = pl.T1(io9.v(21.0f, i, M4), ld2Var.g9, 1.0f - ld2Var.getVideoTranscriptionProgress());
            T1 = pl.T1(pl.M(3.0f) + ld2Var.K4, ld2Var.h9 - pl.M(40.0f), 1.0f - ld2Var.getVideoTranscriptionProgress());
            this.c = T1;
        } else {
            float v = io9.v(21.0f, i, M4);
            e97 e97Var2 = ld2Var.T5;
            if (e97Var2 != null && e97Var2.P3()) {
                M = (pl.M(28.0f) * f2) + (ld2Var.getCurrentBackgroundLeft() - pl.M(40.0f));
            } else if (ld2Var.v2()) {
                M = Math.min(ld2Var.getPhotoImage().w() + pl.M(8.0f), ld2Var.getCompactRight() - pl.M(32.0f));
            } else {
                M = (pl.M(8.0f) + ld2Var.getCurrentBackgroundRight()) - (pl.M(40.0f) * f2);
            }
            this.b = pl.T1(v, M, 1.0f - ld2Var.getVideoTranscriptionProgress());
            float f7 = ld2Var.h7 + sd2Var.j0;
            if (ld2Var.K) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M5 = f7 - pl.M(28 - i3);
            ob9 ob9Var = ld2Var.O;
            if (!ob9Var.p) {
                M5 -= ob9Var.i(sd2Var.L1);
            }
            float T12 = pl.T1(M5, (ld2Var.getMediaOffsetY() + (pl.M(44.0f) + ld2Var.kb)) - pl.M(1.7f), ld2Var.getVideoTranscriptionProgress()) + pl.M(1.7f);
            float M6 = pl.M(3.0f) + ld2Var.K4;
            float M7 = T12 - pl.M(12.0f);
            if (ld2Var.T5.P3()) {
                M2 = 0.0f;
            } else {
                M2 = pl.M(28.0f) * f2;
            }
            T1 = pl.T1(M6, M7 - M2, 1.0f - ld2Var.getVideoTranscriptionProgress());
            this.c = T1;
        }
        tc2 tc2Var2 = ld2Var.M4;
        int i6 = (int) this.b;
        int i7 = (int) T1;
        int W1 = pl.W1(1.0f - ld2Var.getVideoTranscriptionProgress(), pl.M(30.0f), pl.M(32.0f));
        int W12 = pl.W1(1.0f - ld2Var.getVideoTranscriptionProgress(), pl.M(24.0f), pl.M(32.0f));
        int W13 = pl.W1(1.0f - ld2Var.getVideoTranscriptionProgress(), pl.M(8.0f), pl.M(16.0f));
        Rect rect = tc2Var2.u;
        if (W1 == rect.width() && W12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f8 = W1 / 2.0f;
            float f9 = W13;
            float f10 = W12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            tc2Var2.G = (float) ((Math.atan((f8 - f9) / f10) * 180.0d) / 3.141592653589793d);
            tc2Var2.H = (float) ((Math.atan(f8 / (f10 - f9)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + W1, i7 + W12);
        int min = Math.min(Math.min(W1, W12) / 2, W13);
        tc2Var2.E = min;
        tc2Var2.F = min << 1;
        tc2 tc2Var3 = ld2Var.M4;
        if (ld2Var.v2()) {
            i4 = lvb.Ta;
        } else {
            i4 = lvb.Zc;
        }
        int v0 = lvb.v0(i4, ld2Var.gc);
        if (ld2Var.T5.P3()) {
            i5 = lvb.Jc;
        } else {
            i5 = lvb.tk;
        }
        int v02 = lvb.v0(i5, ld2Var.gc);
        if (ld2Var.M1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = ld2Var.getVideoTranscriptionProgress();
        }
        int f11 = mo2.f(videoTranscriptionProgress, v0, v02);
        lvb.v0(lvb.y6, ld2Var.gc);
        ld2Var.T5.O3();
        if (ld2Var.M1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - ld2Var.getVideoTranscriptionProgress();
        }
        u89 u89Var = tc2Var3.p;
        u89 u89Var2 = tc2Var3.n;
        if (tc2Var3.b != f11) {
            z = true;
        } else {
            z = false;
        }
        tc2Var3.b = f11;
        tc2Var3.c = f11;
        int o = mo2.o(f11, (int) (Color.alpha(f11) * 0.156f));
        tc2Var3.a = o;
        tc2Var3.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f11);
        if (lvb.I.o()) {
            f6 = 0.3f;
        } else {
            f6 = 0.2f;
        }
        tc2Var3.d = lvb.v(o, mo2.o(f11, (int) (alpha * f6)));
        Paint paint2 = tc2Var3.f;
        if (paint2 == null) {
            paint2 = new Paint();
            tc2Var3.f = paint2;
        }
        paint2.setColor(tc2Var3.a);
        tc2Var3.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || tc2Var3.q == null) {
            int M8 = pl.M(f4);
            int i8 = tc2Var3.d;
            fg0 i0 = lvb.i0(M8, M8, M8, M8, 0, i8, i8);
            tc2Var3.q = i0;
            i0.setCallback(tc2Var3.r);
        }
        if (z) {
            u89Var2.a0 = true;
            u89Var2.M(tc2Var3.c, "Artboard Outlines");
            u89Var2.j();
            u89Var2.F(true);
            u89Var2.R(0L);
            int alpha2 = Color.alpha(f11);
            tc2Var3.m = alpha2;
            u89Var2.setAlpha(alpha2);
            u89Var.a0 = true;
            u89Var.M(tc2Var3.c, "Artboard Outlines");
            u89Var.j();
            u89Var.F(true);
            u89Var.R(0L);
            int alpha3 = Color.alpha(f11);
            tc2Var3.o = alpha3;
            u89Var.setAlpha(alpha3);
        }
        if (tc2Var3.g == null) {
            Paint paint3 = new Paint(1);
            tc2Var3.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            tc2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        tc2Var3.g.setColor(f11);
        ld2Var.M4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = pl.M(44.0f);
        ld2 ld2Var = this.a;
        canvas.translate(i, ld2Var.getMediaOffsetY() + M + ld2Var.kb + f);
        ld2Var.O4.draw(canvas);
        canvas.restore();
        e97 e97Var = ld2Var.T5;
        if (e97Var.D != 0 && e97Var.k.media_unread) {
            Paint paint = lvb.S1;
            if (e97Var.P3()) {
                i2 = lvb.tc;
            } else {
                i2 = lvb.re;
            }
            paint.setColor(lvb.v0(i2, ld2Var.gc));
            canvas.drawCircle(pl.M(6.0f) + i + ld2Var.Q4, ld2Var.getMediaOffsetY() + pl.M(51.0f) + ld2Var.kb, pl.M(3.0f), lvb.S1);
        }
    }

    public final void d(e97 e97Var, boolean z) {
        boolean z2;
        boolean z3;
        w87 w87Var;
        int M;
        z87 z87Var;
        ld2 ld2Var = this.a;
        ob9 ob9Var = ld2Var.O;
        int i = 0;
        if (!ld2Var.x6 && e97Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        ld2Var.I9 = z2;
        if ((ld2Var.k6 && !e97Var.P3() && (e97Var.Q1() < 0 || e97Var.Q1() == 2666000)) || (((e97Var.p3() && e97Var.A4()) || (e97Var.z3() && e97Var.k.fwd_from.from_id == null)) && ((w87Var = ld2Var.M) == null || (w87Var.l & 4) != 0))) {
            z3 = true;
        } else {
            z3 = false;
        }
        ld2Var.y9 = z3;
        if (pl.Q1()) {
            int Q0 = pl.Q0();
            if (ld2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = Q0 - pl.M(i + 50);
            ld2Var.e7 = Math.min(pl.M(270.0f), M);
        } else {
            int parentWidth = ld2Var.getParentWidth();
            if (ld2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - pl.M(i + 50);
            ld2Var.e7 = Math.min(pl.M(270.0f), M);
        }
        if (ld2Var.M != null) {
            ld2Var.e7 = M;
        }
        int v0 = ld2Var.v0(M, e97Var);
        ld2Var.setMessageObjectInternal(e97Var);
        ld2Var.v0 = pl.M(82.0f) + ld2Var.kb;
        if (pl.M(76.0f) + v0 >= (ld2Var.e7 - ld2Var.Q9) - pl.M(12.0f)) {
            ld2Var.v0 = pl.M(14.0f) + ld2Var.v0;
        }
        if (ld2Var.M != null && (z87Var = ld2Var.L) != null && z87Var.d.size() > 1) {
            if ((ld2Var.M.l & 4) == 0) {
                ld2Var.v0 -= pl.M(6.0f);
                ld2Var.X1 -= pl.M(6.0f);
            }
            if ((ld2Var.M.l & 8) == 0) {
                ld2Var.v0 -= pl.M(6.0f);
            }
        }
        if (ld2Var.J) {
            ld2Var.kb -= pl.M(1.0f);
        }
        ob9Var.getClass();
        ob9Var.o(M - pl.M(24.0f), 3);
        if (!ob9Var.p) {
            ob9Var.n = pl.M(12.0f) + ob9Var.m;
            ld2Var.Z2(e97Var);
            int i2 = ob9Var.o;
            if (i2 > ld2Var.e7) {
                ld2Var.e7 = i2;
            }
            if (pl.M(24.0f) + ob9Var.r + ld2Var.Q9 > ld2Var.e7) {
                ob9Var.n = pl.M(12.0f) + ob9Var.n;
                ob9Var.k -= pl.M(12.0f);
            }
            if (!e97Var.G0 && e97Var.z != null) {
                ob9Var.k = pl.M(14.0f) + ob9Var.k;
            }
            ld2Var.v0 += ob9Var.n;
        }
    }

    public final void e(e97 e97Var, boolean z) {
        int min;
        float f;
        ld2 ld2Var = this.a;
        ob9 ob9Var = ld2Var.O;
        boolean z2 = true;
        ld2Var.I9 = !ld2Var.x6;
        int i = 0;
        if ((!ld2Var.k6 || e97Var.P3() || (e97Var.Q1() >= 0 && e97Var.Q1() != 2666000)) && ((!e97Var.p3() || !e97Var.A4()) && ((!e97Var.z3() || e97Var.k.fwd_from.from_id != null) && (!ld2Var.b7 || e97Var.P3() || (!ld2Var.o6 && (!ld2Var.p6 || !ld2Var.Z6)))))) {
            z2 = false;
        }
        ld2Var.y9 = z2;
        if (pl.Q1()) {
            int Q0 = pl.Q0();
            if (ld2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(Q0 - pl.M(i + 50), pl.M(270.0f));
            ld2Var.e7 = min;
        } else {
            int parentWidth = ld2Var.getParentWidth();
            if (ld2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - pl.M(i + 50), pl.M(270.0f));
            ld2Var.e7 = min;
        }
        ld2Var.v0(min, e97Var);
        ld2Var.setMessageObjectInternal(e97Var);
        int M = pl.M(70.0f);
        int i2 = ld2Var.kb;
        ld2Var.v0 = M + i2;
        if (ld2Var.J) {
            ld2Var.kb = i2 - pl.M(1.0f);
        }
        ob9Var.getClass();
        if (e97Var.P3()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        ob9Var.o(min - pl.M(f), 3);
        if (!ob9Var.p) {
            ob9Var.n = ob9Var.m;
            if (TextUtils.isEmpty(e97Var.z)) {
                ob9Var.n = pl.M(12.0f) + ob9Var.n;
            } else {
                ob9Var.n = pl.M(8.0f) + ob9Var.n;
            }
            int i3 = ob9Var.o;
            if (i3 > ld2Var.e7) {
                ld2Var.e7 = i3;
            }
            int M2 = pl.M(6.0f) + ld2Var.Q9;
            if (e97.b4(e97Var.k) && !e97Var.n4()) {
                M2 -= pl.M(3.0f);
            } else if (e97Var.P3()) {
                M2 += pl.M(20.5f);
            }
            int extraTimeX = ld2Var.getExtraTimeX() + M2;
            if (!ld2Var.y2() && ob9Var.r + extraTimeX >= ld2Var.e7) {
                ob9Var.n = pl.M(12.0f) + ob9Var.n;
                ob9Var.k -= pl.M(12.0f);
            }
            ld2Var.v0 += ob9Var.n;
        }
    }
}
