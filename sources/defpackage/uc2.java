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
        float S1;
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
        int M3 = ol.M(f3) + currentBackgroundRight;
        if (ld2Var.R1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M4 = M3 - ol.M(i2 + 128);
        if (ld2Var.M4 == null) {
            tc2 tc2Var = new tc2(this, ld2Var, ld2Var.H4);
            ld2Var.M4 = tc2Var;
            s87 s87Var = ld2Var.T5;
            TLRPC.Message message = s87Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && r8c.p(s87Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            tc2Var.y(z2, false);
            ld2Var.M4.w(r8c.o(ld2Var.T5), false);
            ld2Var.M4.x(r8c.A(ld2Var.T5), false);
        }
        if (ld2Var.U8 != 0) {
            this.b = ol.S1(cn9.w(21.0f, i, M4), ld2Var.g9, 1.0f - ld2Var.getVideoTranscriptionProgress());
            S1 = ol.S1(ol.M(3.0f) + ld2Var.K4, ld2Var.h9 - ol.M(40.0f), 1.0f - ld2Var.getVideoTranscriptionProgress());
            this.c = S1;
        } else {
            float w = cn9.w(21.0f, i, M4);
            s87 s87Var2 = ld2Var.T5;
            if (s87Var2 != null && s87Var2.O3()) {
                M = (ol.M(28.0f) * f2) + (ld2Var.getCurrentBackgroundLeft() - ol.M(40.0f));
            } else if (ld2Var.v2()) {
                M = Math.min(ld2Var.getPhotoImage().w() + ol.M(8.0f), ld2Var.getCompactRight() - ol.M(32.0f));
            } else {
                M = (ol.M(8.0f) + ld2Var.getCurrentBackgroundRight()) - (ol.M(40.0f) * f2);
            }
            this.b = ol.S1(w, M, 1.0f - ld2Var.getVideoTranscriptionProgress());
            float f7 = ld2Var.h7 + sd2Var.j0;
            if (ld2Var.K) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M5 = f7 - ol.M(28 - i3);
            fa9 fa9Var = ld2Var.O;
            if (!fa9Var.p) {
                M5 -= fa9Var.i(sd2Var.L1);
            }
            float S12 = ol.S1(M5, (ld2Var.getMediaOffsetY() + (ol.M(44.0f) + ld2Var.kb)) - ol.M(1.7f), ld2Var.getVideoTranscriptionProgress()) + ol.M(1.7f);
            float M6 = ol.M(3.0f) + ld2Var.K4;
            float M7 = S12 - ol.M(12.0f);
            if (ld2Var.T5.O3()) {
                M2 = 0.0f;
            } else {
                M2 = ol.M(28.0f) * f2;
            }
            S1 = ol.S1(M6, M7 - M2, 1.0f - ld2Var.getVideoTranscriptionProgress());
            this.c = S1;
        }
        tc2 tc2Var2 = ld2Var.M4;
        int i6 = (int) this.b;
        int i7 = (int) S1;
        int V1 = ol.V1(1.0f - ld2Var.getVideoTranscriptionProgress(), ol.M(30.0f), ol.M(32.0f));
        int V12 = ol.V1(1.0f - ld2Var.getVideoTranscriptionProgress(), ol.M(24.0f), ol.M(32.0f));
        int V13 = ol.V1(1.0f - ld2Var.getVideoTranscriptionProgress(), ol.M(8.0f), ol.M(16.0f));
        Rect rect = tc2Var2.u;
        if (V1 == rect.width() && V12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f8 = V1 / 2.0f;
            float f9 = V13;
            float f10 = V12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            tc2Var2.G = (float) ((Math.atan((f8 - f9) / f10) * 180.0d) / 3.141592653589793d);
            tc2Var2.H = (float) ((Math.atan(f8 / (f10 - f9)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + V1, i7 + V12);
        int min = Math.min(Math.min(V1, V12) / 2, V13);
        tc2Var2.E = min;
        tc2Var2.F = min << 1;
        tc2 tc2Var3 = ld2Var.M4;
        if (ld2Var.v2()) {
            i4 = wtb.Ta;
        } else {
            i4 = wtb.Zc;
        }
        int v0 = wtb.v0(i4, ld2Var.gc);
        if (ld2Var.T5.O3()) {
            i5 = wtb.Jc;
        } else {
            i5 = wtb.tk;
        }
        int v02 = wtb.v0(i5, ld2Var.gc);
        if (ld2Var.M1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = ld2Var.getVideoTranscriptionProgress();
        }
        int f11 = lo2.f(videoTranscriptionProgress, v0, v02);
        wtb.v0(wtb.y6, ld2Var.gc);
        ld2Var.T5.N3();
        if (ld2Var.M1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - ld2Var.getVideoTranscriptionProgress();
        }
        k79 k79Var = tc2Var3.p;
        k79 k79Var2 = tc2Var3.n;
        if (tc2Var3.b != f11) {
            z = true;
        } else {
            z = false;
        }
        tc2Var3.b = f11;
        tc2Var3.c = f11;
        int o = lo2.o(f11, (int) (Color.alpha(f11) * 0.156f));
        tc2Var3.a = o;
        tc2Var3.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f11);
        if (wtb.I.o()) {
            f6 = 0.3f;
        } else {
            f6 = 0.2f;
        }
        tc2Var3.d = wtb.v(o, lo2.o(f11, (int) (alpha * f6)));
        Paint paint2 = tc2Var3.f;
        if (paint2 == null) {
            paint2 = new Paint();
            tc2Var3.f = paint2;
        }
        paint2.setColor(tc2Var3.a);
        tc2Var3.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || tc2Var3.q == null) {
            int M8 = ol.M(f4);
            int i8 = tc2Var3.d;
            eg0 i0 = wtb.i0(M8, M8, M8, M8, 0, i8, i8);
            tc2Var3.q = i0;
            i0.setCallback(tc2Var3.r);
        }
        if (z) {
            k79Var2.a0 = true;
            k79Var2.M(tc2Var3.c, "Artboard Outlines");
            k79Var2.j();
            k79Var2.F(true);
            k79Var2.R(0L);
            int alpha2 = Color.alpha(f11);
            tc2Var3.m = alpha2;
            k79Var2.setAlpha(alpha2);
            k79Var.a0 = true;
            k79Var.M(tc2Var3.c, "Artboard Outlines");
            k79Var.j();
            k79Var.F(true);
            k79Var.R(0L);
            int alpha3 = Color.alpha(f11);
            tc2Var3.o = alpha3;
            k79Var.setAlpha(alpha3);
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
        int M = ol.M(44.0f);
        ld2 ld2Var = this.a;
        canvas.translate(i, ld2Var.getMediaOffsetY() + M + ld2Var.kb + f);
        ld2Var.O4.draw(canvas);
        canvas.restore();
        s87 s87Var = ld2Var.T5;
        if (s87Var.D != 0 && s87Var.k.media_unread) {
            Paint paint = wtb.S1;
            if (s87Var.O3()) {
                i2 = wtb.tc;
            } else {
                i2 = wtb.re;
            }
            paint.setColor(wtb.v0(i2, ld2Var.gc));
            canvas.drawCircle(ol.M(6.0f) + i + ld2Var.Q4, ld2Var.getMediaOffsetY() + ol.M(51.0f) + ld2Var.kb, ol.M(3.0f), wtb.S1);
        }
    }

    public final void d(s87 s87Var, boolean z) {
        boolean z2;
        boolean z3;
        k87 k87Var;
        int M;
        n87 n87Var;
        ld2 ld2Var = this.a;
        fa9 fa9Var = ld2Var.O;
        int i = 0;
        if (!ld2Var.x6 && s87Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        ld2Var.I9 = z2;
        if ((ld2Var.k6 && !s87Var.O3() && (s87Var.P1() < 0 || s87Var.P1() == 2666000)) || (((s87Var.o3() && s87Var.z4()) || (s87Var.y3() && s87Var.k.fwd_from.from_id == null)) && ((k87Var = ld2Var.M) == null || (k87Var.l & 4) != 0))) {
            z3 = true;
        } else {
            z3 = false;
        }
        ld2Var.y9 = z3;
        if (ol.P1()) {
            int Q0 = ol.Q0();
            if (ld2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = Q0 - ol.M(i + 50);
            ld2Var.e7 = Math.min(ol.M(270.0f), M);
        } else {
            int parentWidth = ld2Var.getParentWidth();
            if (ld2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - ol.M(i + 50);
            ld2Var.e7 = Math.min(ol.M(270.0f), M);
        }
        if (ld2Var.M != null) {
            ld2Var.e7 = M;
        }
        int w0 = ld2Var.w0(M, s87Var);
        ld2Var.setMessageObjectInternal(s87Var);
        ld2Var.v0 = ol.M(82.0f) + ld2Var.kb;
        if (ol.M(76.0f) + w0 >= (ld2Var.e7 - ld2Var.Q9) - ol.M(12.0f)) {
            ld2Var.v0 = ol.M(14.0f) + ld2Var.v0;
        }
        if (ld2Var.M != null && (n87Var = ld2Var.L) != null && n87Var.d.size() > 1) {
            if ((ld2Var.M.l & 4) == 0) {
                ld2Var.v0 -= ol.M(6.0f);
                ld2Var.X1 -= ol.M(6.0f);
            }
            if ((ld2Var.M.l & 8) == 0) {
                ld2Var.v0 -= ol.M(6.0f);
            }
        }
        if (ld2Var.J) {
            ld2Var.kb -= ol.M(1.0f);
        }
        fa9Var.getClass();
        fa9Var.o(M - ol.M(24.0f), 3);
        if (!fa9Var.p) {
            fa9Var.n = ol.M(12.0f) + fa9Var.m;
            ld2Var.Z2(s87Var);
            int i2 = fa9Var.o;
            if (i2 > ld2Var.e7) {
                ld2Var.e7 = i2;
            }
            if (ol.M(24.0f) + fa9Var.r + ld2Var.Q9 > ld2Var.e7) {
                fa9Var.n = ol.M(12.0f) + fa9Var.n;
                fa9Var.k -= ol.M(12.0f);
            }
            if (!s87Var.G0 && s87Var.z != null) {
                fa9Var.k = ol.M(14.0f) + fa9Var.k;
            }
            ld2Var.v0 += fa9Var.n;
        }
    }

    public final void e(s87 s87Var, boolean z) {
        int min;
        float f;
        ld2 ld2Var = this.a;
        fa9 fa9Var = ld2Var.O;
        boolean z2 = true;
        ld2Var.I9 = !ld2Var.x6;
        int i = 0;
        if ((!ld2Var.k6 || s87Var.O3() || (s87Var.P1() >= 0 && s87Var.P1() != 2666000)) && ((!s87Var.o3() || !s87Var.z4()) && ((!s87Var.y3() || s87Var.k.fwd_from.from_id != null) && (!ld2Var.b7 || s87Var.O3() || (!ld2Var.o6 && (!ld2Var.p6 || !ld2Var.Z6)))))) {
            z2 = false;
        }
        ld2Var.y9 = z2;
        if (ol.P1()) {
            int Q0 = ol.Q0();
            if (ld2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(Q0 - ol.M(i + 50), ol.M(270.0f));
            ld2Var.e7 = min;
        } else {
            int parentWidth = ld2Var.getParentWidth();
            if (ld2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - ol.M(i + 50), ol.M(270.0f));
            ld2Var.e7 = min;
        }
        ld2Var.w0(min, s87Var);
        ld2Var.setMessageObjectInternal(s87Var);
        int M = ol.M(70.0f);
        int i2 = ld2Var.kb;
        ld2Var.v0 = M + i2;
        if (ld2Var.J) {
            ld2Var.kb = i2 - ol.M(1.0f);
        }
        fa9Var.getClass();
        if (s87Var.O3()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        fa9Var.o(min - ol.M(f), 3);
        if (!fa9Var.p) {
            fa9Var.n = fa9Var.m;
            if (TextUtils.isEmpty(s87Var.z)) {
                fa9Var.n = ol.M(12.0f) + fa9Var.n;
            } else {
                fa9Var.n = ol.M(8.0f) + fa9Var.n;
            }
            int i3 = fa9Var.o;
            if (i3 > ld2Var.e7) {
                ld2Var.e7 = i3;
            }
            int M2 = ol.M(6.0f) + ld2Var.Q9;
            if (s87.a4(s87Var.k) && !s87Var.m4()) {
                M2 -= ol.M(3.0f);
            } else if (s87Var.O3()) {
                M2 += ol.M(20.5f);
            }
            int extraTimeX = ld2Var.getExtraTimeX() + M2;
            if (!ld2Var.y2() && fa9Var.r + extraTimeX >= ld2Var.e7) {
                fa9Var.n = ol.M(12.0f) + fa9Var.n;
                fa9Var.k -= ol.M(12.0f);
            }
            ld2Var.v0 += fa9Var.n;
        }
    }
}
