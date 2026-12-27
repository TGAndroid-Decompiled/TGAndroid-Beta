package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class df2 {
    public final wf2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public df2(wf2 wf2Var) {
        this.a = wf2Var;
    }

    public final void a(android.graphics.Canvas r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df2.a(android.graphics.Canvas, float, float):void");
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
        wf2 wf2Var = this.a;
        dg2 dg2Var = wf2Var.Hb;
        int k2 = wf2Var.k2(i);
        int currentBackgroundRight = wf2Var.getCurrentBackgroundRight() - wf2Var.getCurrentBackgroundLeft();
        if (wf2Var.I) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int min = Math.min(k2, an.M(f3) + currentBackgroundRight);
        if (wf2Var.U1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M3 = min - an.M(i2 + 128);
        if (wf2Var.P4 == null) {
            cf2 cf2Var = new cf2(this, wf2Var, wf2Var.K4);
            wf2Var.P4 = cf2Var;
            vh7 vh7Var = wf2Var.W5;
            TLRPC.Message message = vh7Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && v6e.p(vh7Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            cf2Var.y(z2, false);
            wf2Var.P4.w(v6e.o(wf2Var.W5), false);
            wf2Var.P4.x(v6e.A(wf2Var.W5), false);
        }
        if (wf2Var.Z8 != 0) {
            this.b = an.V1(de9.v(21.0f, i, M3), wf2Var.l9, 1.0f - wf2Var.getVideoTranscriptionProgress());
            V1 = an.V1(an.M(3.0f) + wf2Var.N4, wf2Var.m9 - an.M(40.0f), 1.0f - wf2Var.getVideoTranscriptionProgress());
            this.c = V1;
        } else {
            float v = de9.v(21.0f, i, M3);
            vh7 vh7Var2 = wf2Var.W5;
            if (vh7Var2 != null && vh7Var2.a4()) {
                M = (an.M(28.0f) * f2) + (wf2Var.getCurrentBackgroundLeft() - an.M(40.0f));
            } else if (wf2Var.C2()) {
                M = Math.min(wf2Var.getPhotoImage().v() + an.M(8.0f), wf2Var.getCompactRight() - an.M(32.0f));
            } else {
                M = (an.M(8.0f) + wf2Var.getCurrentBackgroundRight()) - (an.M(40.0f) * f2);
            }
            this.b = an.V1(v, M, 1.0f - wf2Var.getVideoTranscriptionProgress());
            float f9 = wf2Var.m7 + dg2Var.j0;
            if (wf2Var.M) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M4 = f9 - an.M(28 - i3);
            km9 km9Var = wf2Var.R;
            if (!km9Var.p) {
                M4 -= km9Var.i(dg2Var.N1);
            }
            float V12 = an.V1(M4, (wf2Var.getMediaOffsetY() + (an.M(44.0f) + wf2Var.tb)) - an.M(1.7f), wf2Var.getVideoTranscriptionProgress()) + an.M(1.7f);
            float M5 = an.M(3.0f) + wf2Var.N4;
            float M6 = V12 - an.M(12.0f);
            if (wf2Var.W5.a4()) {
                M2 = 0.0f;
            } else {
                M2 = an.M(28.0f) * f2;
            }
            V1 = an.V1(M5, M6 - M2, 1.0f - wf2Var.getVideoTranscriptionProgress());
            this.c = V1;
        }
        cf2 cf2Var2 = wf2Var.P4;
        int i6 = (int) this.b;
        int i7 = (int) V1;
        int Y1 = an.Y1(1.0f - wf2Var.getVideoTranscriptionProgress(), an.M(30.0f), an.M(32.0f));
        int Y12 = an.Y1(1.0f - wf2Var.getVideoTranscriptionProgress(), an.M(24.0f), an.M(32.0f));
        int Y13 = an.Y1(1.0f - wf2Var.getVideoTranscriptionProgress(), an.M(8.0f), an.M(16.0f));
        Rect rect = cf2Var2.u;
        if (Y1 == rect.width() && Y12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f10 = Y1 / 2.0f;
            float f11 = Y13;
            float f12 = Y12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            cf2Var2.H = (float) ((Math.atan((f10 - f11) / f12) * 180.0d) / 3.141592653589793d);
            cf2Var2.I = (float) ((Math.atan(f10 / (f12 - f11)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + Y1, i7 + Y12);
        int min2 = Math.min(Math.min(Y1, Y12) / 2, Y13);
        cf2Var2.F = min2;
        cf2Var2.G = min2 << 1;
        cf2 cf2Var3 = wf2Var.P4;
        if (wf2Var.D2()) {
            if (wf2Var.W5.a4()) {
                f8 = 0.02f;
            } else {
                f8 = 0.0f;
            }
            f6 = f8 + 0.06f;
        } else {
            f6 = 0.156f;
        }
        cf2Var3.B = f6;
        cf2 cf2Var4 = wf2Var.P4;
        if (wf2Var.C2()) {
            i4 = ord.Na;
        } else {
            i4 = ord.Tc;
        }
        int u0 = ord.u0(i4, wf2Var.pc);
        if (wf2Var.W5.a4()) {
            i5 = ord.Dc;
        } else {
            i5 = ord.lk;
        }
        int u02 = ord.u0(i5, wf2Var.pc);
        if (wf2Var.P1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = wf2Var.getVideoTranscriptionProgress();
        }
        int f13 = gr2.f(videoTranscriptionProgress, u0, u02);
        ord.u0(ord.s6, wf2Var.pc);
        wf2Var.W5.Z3();
        if (wf2Var.P1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - wf2Var.getVideoTranscriptionProgress();
        }
        qj9 qj9Var = cf2Var4.p;
        qj9 qj9Var2 = cf2Var4.n;
        if (cf2Var4.b != f13) {
            z = true;
        } else {
            z = false;
        }
        cf2Var4.b = f13;
        cf2Var4.c = f13;
        int p = gr2.p(f13, (int) (Color.alpha(f13) * cf2Var4.B));
        cf2Var4.a = p;
        cf2Var4.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f13);
        if (ord.I.o()) {
            f7 = 0.3f;
        } else {
            f7 = 0.2f;
        }
        cf2Var4.d = ord.s(p, gr2.p(f13, (int) (alpha * f7)));
        Paint paint2 = cf2Var4.f;
        if (paint2 == null) {
            paint2 = new Paint();
            cf2Var4.f = paint2;
        }
        paint2.setColor(cf2Var4.a);
        cf2Var4.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || cf2Var4.q == null) {
            int M7 = an.M(f4);
            int i8 = cf2Var4.d;
            e4a h0 = ord.h0(M7, M7, M7, M7, 0, i8, i8);
            cf2Var4.q = h0;
            h0.setCallback(cf2Var4.r);
        }
        if (z) {
            qj9Var2.d0 = true;
            qj9Var2.M(cf2Var4.c, "Artboard Outlines");
            qj9Var2.j();
            qj9Var2.F(true);
            qj9Var2.R(0L);
            int alpha2 = Color.alpha(f13);
            cf2Var4.m = alpha2;
            qj9Var2.setAlpha(alpha2);
            qj9Var.d0 = true;
            qj9Var.M(cf2Var4.c, "Artboard Outlines");
            qj9Var.j();
            qj9Var.F(true);
            qj9Var.R(0L);
            int alpha3 = Color.alpha(f13);
            cf2Var4.o = alpha3;
            qj9Var.setAlpha(alpha3);
        }
        if (cf2Var4.g == null) {
            Paint paint3 = new Paint(1);
            cf2Var4.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            cf2Var4.g.setStrokeCap(Paint.Cap.ROUND);
        }
        cf2Var4.g.setColor(f13);
        wf2Var.P4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = an.M(44.0f);
        wf2 wf2Var = this.a;
        canvas.translate(i, wf2Var.getMediaOffsetY() + M + wf2Var.tb + f);
        wf2Var.R4.draw(canvas);
        canvas.restore();
        vh7 vh7Var = wf2Var.W5;
        if (vh7Var.D != 0 && vh7Var.k.media_unread) {
            Paint paint = ord.Q1;
            if (vh7Var.a4()) {
                i2 = ord.nc;
            } else {
                i2 = ord.le;
            }
            paint.setColor(ord.u0(i2, wf2Var.pc));
            canvas.drawCircle(an.M(6.0f) + i + wf2Var.T4, wf2Var.getMediaOffsetY() + an.M(51.0f) + wf2Var.tb, an.M(3.0f), ord.Q1);
        }
    }

    public final void d(vh7 vh7Var, boolean z) {
        boolean z2;
        nh7 nh7Var;
        int M;
        qh7 qh7Var;
        wf2 wf2Var = this.a;
        km9 km9Var = wf2Var.R;
        boolean z3 = false;
        if (!wf2Var.A6 && vh7Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        wf2Var.N9 = z2;
        if ((wf2Var.n6 && !vh7Var.a4() && (vh7Var.W1() < 0 || vh7Var.W1() == 2666000)) || (((vh7Var.A3() && vh7Var.L4()) || (vh7Var.K3() && vh7Var.k.fwd_from.from_id == null)) && ((nh7Var = wf2Var.O) == null || (nh7Var.l & 4) != 0))) {
            z3 = true;
        }
        wf2Var.D9 = z3;
        int i = 52;
        if (an.S1()) {
            int S0 = an.S0();
            if (wf2Var.f7) {
                i = 71;
            } else if (!z) {
                i = wf2Var.getCompactAvatarColumnDp();
            }
            M = S0 - an.M(i + 50);
            wf2Var.j7 = Math.min(an.M(270.0f), M);
        } else {
            int parentWidth = wf2Var.getParentWidth();
            if (wf2Var.f7) {
                i = 71;
            } else if (!z) {
                i = wf2Var.getCompactAvatarColumnDp();
            }
            M = parentWidth - an.M(i + 50);
            wf2Var.j7 = Math.min(an.M(270.0f), M);
        }
        if (wf2Var.O != null) {
            wf2Var.j7 = M;
        }
        int w0 = wf2Var.w0(M, vh7Var);
        wf2Var.setMessageObjectInternal(vh7Var);
        wf2Var.y0 = an.M(82.0f) + wf2Var.tb;
        if (an.M(76.0f) + w0 >= (wf2Var.j7 - wf2Var.V9) - an.M(12.0f)) {
            wf2Var.y0 = an.M(14.0f) + wf2Var.y0;
        }
        if (wf2Var.O != null && (qh7Var = wf2Var.N) != null && qh7Var.d.size() > 1) {
            if ((wf2Var.O.l & 4) == 0) {
                wf2Var.y0 -= an.M(6.0f);
                wf2Var.a2 -= an.M(6.0f);
            }
            if ((wf2Var.O.l & 8) == 0) {
                wf2Var.y0 -= an.M(6.0f);
            }
        }
        if (wf2Var.L) {
            wf2Var.tb -= an.M(1.0f);
        }
        km9Var.getClass();
        km9Var.o(M - an.M(24.0f), 3);
        if (!km9Var.p) {
            km9Var.n = an.M(12.0f) + km9Var.m;
            wf2Var.l3(vh7Var);
            int i2 = km9Var.o;
            if (i2 > wf2Var.j7) {
                wf2Var.j7 = i2;
            }
            if (an.M(24.0f) + km9Var.r + wf2Var.V9 > wf2Var.j7) {
                km9Var.n = an.M(12.0f) + km9Var.n;
                km9Var.k -= an.M(12.0f);
            }
            if (!vh7Var.G0 && vh7Var.z != null) {
                km9Var.k = an.M(14.0f) + km9Var.k;
            }
            wf2Var.y0 += km9Var.n;
        }
    }

    public final void e(vh7 vh7Var, boolean z) {
        int min;
        float f;
        wf2 wf2Var = this.a;
        km9 km9Var = wf2Var.R;
        boolean z2 = true;
        wf2Var.N9 = !wf2Var.A6;
        if ((!wf2Var.n6 || vh7Var.a4() || (vh7Var.W1() >= 0 && vh7Var.W1() != 2666000)) && ((!vh7Var.A3() || !vh7Var.L4()) && ((!vh7Var.K3() || vh7Var.k.fwd_from.from_id != null) && (!wf2Var.g7 || vh7Var.a4() || (!wf2Var.r6 && (!wf2Var.s6 || !wf2Var.e7)))))) {
            z2 = false;
        }
        wf2Var.D9 = z2;
        int i = 52;
        if (an.S1()) {
            int S0 = an.S0();
            if (wf2Var.f7) {
                i = 71;
            } else if (!z) {
                i = wf2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(S0 - an.M(i + 50), an.M(270.0f));
            wf2Var.j7 = min;
        } else {
            int parentWidth = wf2Var.getParentWidth();
            if (wf2Var.f7) {
                i = 71;
            } else if (!z) {
                i = wf2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(parentWidth - an.M(i + 50), an.M(270.0f));
            wf2Var.j7 = min;
        }
        wf2Var.w0(min, vh7Var);
        wf2Var.setMessageObjectInternal(vh7Var);
        int M = an.M(70.0f);
        int i2 = wf2Var.tb;
        wf2Var.y0 = M + i2;
        if (wf2Var.L) {
            wf2Var.tb = i2 - an.M(1.0f);
        }
        km9Var.getClass();
        if (vh7Var.a4()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        km9Var.o(min - an.M(f), 3);
        if (!km9Var.p) {
            km9Var.n = km9Var.m;
            if (TextUtils.isEmpty(vh7Var.z)) {
                km9Var.n = an.M(12.0f) + km9Var.n;
            } else {
                km9Var.n = an.M(8.0f) + km9Var.n;
            }
            int i3 = km9Var.o;
            if (i3 > wf2Var.j7) {
                wf2Var.j7 = i3;
            }
            int M2 = an.M(6.0f) + wf2Var.V9;
            if (vh7.m4(vh7Var.k) && !vh7Var.y4()) {
                M2 -= an.M(3.0f);
            } else if (vh7Var.a4()) {
                M2 += an.M(20.5f);
            }
            int extraTimeX = wf2Var.getExtraTimeX() + M2;
            if (!wf2Var.H2() && km9Var.r + extraTimeX >= wf2Var.j7) {
                km9Var.n = an.M(12.0f) + km9Var.n;
                km9Var.k -= an.M(12.0f);
            }
            wf2Var.y0 += km9Var.n;
        }
    }
}
