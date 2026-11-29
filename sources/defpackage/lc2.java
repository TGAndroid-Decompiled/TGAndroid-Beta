package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class lc2 {
    public final bd2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public lc2(bd2 bd2Var) {
        this.a = bd2Var;
    }

    public final void a(android.graphics.Canvas r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc2.a(android.graphics.Canvas, float, float):void");
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float f3;
        int i2;
        float L;
        int i3;
        float L2;
        float R1;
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
        bd2 bd2Var = this.a;
        id2 id2Var = bd2Var.vb;
        int currentBackgroundRight = bd2Var.getCurrentBackgroundRight() - bd2Var.getCurrentBackgroundLeft();
        if (bd2Var.G) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int L3 = hm.L(f3) + currentBackgroundRight;
        if (bd2Var.R1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int L4 = L3 - hm.L(i2 + 128);
        if (bd2Var.J4 == null) {
            kc2 kc2Var = new kc2(this, bd2Var, bd2Var.E4);
            bd2Var.J4 = kc2Var;
            s67 s67Var = bd2Var.Q5;
            TLRPC.Message message = s67Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && v5c.n(s67Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            kc2Var.v(z2, false);
            bd2Var.J4.t(v5c.m(bd2Var.Q5), false);
            bd2Var.J4.u(v5c.x(bd2Var.Q5), false);
        }
        if (bd2Var.R8 != 0) {
            this.b = hm.R1(mk9.w(21.0f, i, L4), bd2Var.d9, 1.0f - bd2Var.getVideoTranscriptionProgress());
            R1 = hm.R1(hm.L(3.0f) + bd2Var.H4, bd2Var.e9 - hm.L(40.0f), 1.0f - bd2Var.getVideoTranscriptionProgress());
            this.c = R1;
        } else {
            float w = mk9.w(21.0f, i, L4);
            s67 s67Var2 = bd2Var.Q5;
            if (s67Var2 != null && s67Var2.O3()) {
                L = (hm.L(28.0f) * f2) + (bd2Var.getCurrentBackgroundLeft() - hm.L(40.0f));
            } else if (bd2Var.v2()) {
                L = Math.min(bd2Var.getPhotoImage().w() + hm.L(8.0f), bd2Var.getCompactRight() - hm.L(32.0f));
            } else {
                L = (hm.L(8.0f) + bd2Var.getCurrentBackgroundRight()) - (hm.L(40.0f) * f2);
            }
            this.b = hm.R1(w, L, 1.0f - bd2Var.getVideoTranscriptionProgress());
            float f7 = bd2Var.e7 + id2Var.j0;
            if (bd2Var.K) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float L5 = f7 - hm.L(28 - i3);
            m79 m79Var = bd2Var.O;
            if (!m79Var.p) {
                L5 -= m79Var.i(id2Var.L1);
            }
            float R12 = hm.R1(L5, (bd2Var.getMediaOffsetY() + (hm.L(44.0f) + bd2Var.hb)) - hm.L(1.7f), bd2Var.getVideoTranscriptionProgress()) + hm.L(1.7f);
            float L6 = hm.L(3.0f) + bd2Var.H4;
            float L7 = R12 - hm.L(12.0f);
            if (bd2Var.Q5.O3()) {
                L2 = 0.0f;
            } else {
                L2 = hm.L(28.0f) * f2;
            }
            R1 = hm.R1(L6, L7 - L2, 1.0f - bd2Var.getVideoTranscriptionProgress());
            this.c = R1;
        }
        kc2 kc2Var2 = bd2Var.J4;
        int i6 = (int) this.b;
        int i7 = (int) R1;
        int U1 = hm.U1(1.0f - bd2Var.getVideoTranscriptionProgress(), hm.L(30.0f), hm.L(32.0f));
        int U12 = hm.U1(1.0f - bd2Var.getVideoTranscriptionProgress(), hm.L(24.0f), hm.L(32.0f));
        int U13 = hm.U1(1.0f - bd2Var.getVideoTranscriptionProgress(), hm.L(8.0f), hm.L(16.0f));
        Rect rect = kc2Var2.u;
        if (U1 == rect.width() && U12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f8 = U1 / 2.0f;
            float f9 = U13;
            float f10 = U12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            kc2Var2.G = (float) ((Math.atan((f8 - f9) / f10) * 180.0d) / 3.141592653589793d);
            kc2Var2.H = (float) ((Math.atan(f8 / (f10 - f9)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + U1, i7 + U12);
        int min = Math.min(Math.min(U1, U12) / 2, U13);
        kc2Var2.E = min;
        kc2Var2.F = min << 1;
        kc2 kc2Var3 = bd2Var.J4;
        if (bd2Var.v2()) {
            i4 = brb.Ta;
        } else {
            i4 = brb.Zc;
        }
        int v0 = brb.v0(i4, bd2Var.dc);
        if (bd2Var.Q5.O3()) {
            i5 = brb.Jc;
        } else {
            i5 = brb.tk;
        }
        int v02 = brb.v0(i5, bd2Var.dc);
        if (bd2Var.M1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = bd2Var.getVideoTranscriptionProgress();
        }
        int f11 = co2.f(videoTranscriptionProgress, v0, v02);
        brb.v0(brb.y6, bd2Var.dc);
        bd2Var.Q5.N3();
        if (bd2Var.M1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - bd2Var.getVideoTranscriptionProgress();
        }
        q49 q49Var = kc2Var3.p;
        q49 q49Var2 = kc2Var3.n;
        if (kc2Var3.b != f11) {
            z = true;
        } else {
            z = false;
        }
        kc2Var3.b = f11;
        kc2Var3.c = f11;
        int p = co2.p(f11, (int) (Color.alpha(f11) * 0.156f));
        kc2Var3.a = p;
        kc2Var3.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f11);
        if (brb.I.o()) {
            f6 = 0.3f;
        } else {
            f6 = 0.2f;
        }
        kc2Var3.d = brb.v(p, co2.p(f11, (int) (alpha * f6)));
        Paint paint2 = kc2Var3.f;
        if (paint2 == null) {
            paint2 = new Paint();
            kc2Var3.f = paint2;
        }
        paint2.setColor(kc2Var3.a);
        kc2Var3.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || kc2Var3.q == null) {
            int L8 = hm.L(f4);
            int i8 = kc2Var3.d;
            hg0 i0 = brb.i0(L8, L8, L8, L8, 0, i8, i8);
            kc2Var3.q = i0;
            i0.setCallback(kc2Var3.r);
        }
        if (z) {
            q49Var2.a0 = true;
            q49Var2.L(kc2Var3.c, "Artboard Outlines");
            q49Var2.j();
            q49Var2.E(true);
            q49Var2.Q(0L);
            int alpha2 = Color.alpha(f11);
            kc2Var3.m = alpha2;
            q49Var2.setAlpha(alpha2);
            q49Var.a0 = true;
            q49Var.L(kc2Var3.c, "Artboard Outlines");
            q49Var.j();
            q49Var.E(true);
            q49Var.Q(0L);
            int alpha3 = Color.alpha(f11);
            kc2Var3.o = alpha3;
            q49Var.setAlpha(alpha3);
        }
        if (kc2Var3.g == null) {
            Paint paint3 = new Paint(1);
            kc2Var3.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            kc2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        kc2Var3.g.setColor(f11);
        bd2Var.J4.f(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int L = hm.L(44.0f);
        bd2 bd2Var = this.a;
        canvas.translate(i, bd2Var.getMediaOffsetY() + L + bd2Var.hb + f);
        bd2Var.L4.draw(canvas);
        canvas.restore();
        s67 s67Var = bd2Var.Q5;
        if (s67Var.D != 0 && s67Var.k.media_unread) {
            Paint paint = brb.S1;
            if (s67Var.O3()) {
                i2 = brb.tc;
            } else {
                i2 = brb.re;
            }
            paint.setColor(brb.v0(i2, bd2Var.dc));
            canvas.drawCircle(hm.L(6.0f) + i + bd2Var.N4, bd2Var.getMediaOffsetY() + hm.L(51.0f) + bd2Var.hb, hm.L(3.0f), brb.S1);
        }
    }

    public final void d(s67 s67Var, boolean z) {
        boolean z2;
        boolean z3;
        k67 k67Var;
        int L;
        n67 n67Var;
        bd2 bd2Var = this.a;
        m79 m79Var = bd2Var.O;
        int i = 0;
        if (!bd2Var.u6 && s67Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        bd2Var.F9 = z2;
        if ((bd2Var.h6 && !s67Var.O3() && (s67Var.P1() < 0 || s67Var.P1() == 2666000)) || (((s67Var.o3() && s67Var.z4()) || (s67Var.y3() && s67Var.k.fwd_from.from_id == null)) && ((k67Var = bd2Var.M) == null || (k67Var.l & 4) != 0))) {
            z3 = true;
        } else {
            z3 = false;
        }
        bd2Var.v9 = z3;
        if (hm.O1()) {
            int P0 = hm.P0();
            if (bd2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            L = P0 - hm.L(i + 50);
            bd2Var.b7 = Math.min(hm.L(270.0f), L);
        } else {
            int parentWidth = bd2Var.getParentWidth();
            if (bd2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            L = parentWidth - hm.L(i + 50);
            bd2Var.b7 = Math.min(hm.L(270.0f), L);
        }
        if (bd2Var.M != null) {
            bd2Var.b7 = L;
        }
        int w0 = bd2Var.w0(L, s67Var);
        bd2Var.setMessageObjectInternal(s67Var);
        bd2Var.v0 = hm.L(82.0f) + bd2Var.hb;
        if (hm.L(76.0f) + w0 >= (bd2Var.b7 - bd2Var.N9) - hm.L(12.0f)) {
            bd2Var.v0 = hm.L(14.0f) + bd2Var.v0;
        }
        if (bd2Var.M != null && (n67Var = bd2Var.L) != null && n67Var.d.size() > 1) {
            if ((bd2Var.M.l & 4) == 0) {
                bd2Var.v0 -= hm.L(6.0f);
                bd2Var.X1 -= hm.L(6.0f);
            }
            if ((bd2Var.M.l & 8) == 0) {
                bd2Var.v0 -= hm.L(6.0f);
            }
        }
        if (bd2Var.J) {
            bd2Var.hb -= hm.L(1.0f);
        }
        m79Var.getClass();
        m79Var.o(L - hm.L(24.0f), 3);
        if (!m79Var.p) {
            m79Var.n = hm.L(12.0f) + m79Var.m;
            bd2Var.Z2(s67Var);
            int i2 = m79Var.o;
            if (i2 > bd2Var.b7) {
                bd2Var.b7 = i2;
            }
            if (hm.L(24.0f) + m79Var.r + bd2Var.N9 > bd2Var.b7) {
                m79Var.n = hm.L(12.0f) + m79Var.n;
                m79Var.k -= hm.L(12.0f);
            }
            if (!s67Var.G0 && s67Var.z != null) {
                m79Var.k = hm.L(14.0f) + m79Var.k;
            }
            bd2Var.v0 += m79Var.n;
        }
    }

    public final void e(s67 s67Var, boolean z) {
        int min;
        float f;
        bd2 bd2Var = this.a;
        m79 m79Var = bd2Var.O;
        boolean z2 = true;
        bd2Var.F9 = !bd2Var.u6;
        int i = 0;
        if ((!bd2Var.h6 || s67Var.O3() || (s67Var.P1() >= 0 && s67Var.P1() != 2666000)) && ((!s67Var.o3() || !s67Var.z4()) && ((!s67Var.y3() || s67Var.k.fwd_from.from_id != null) && (!bd2Var.Y6 || s67Var.O3() || (!bd2Var.l6 && (!bd2Var.m6 || !bd2Var.W6)))))) {
            z2 = false;
        }
        bd2Var.v9 = z2;
        if (hm.O1()) {
            int P0 = hm.P0();
            if (bd2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(P0 - hm.L(i + 50), hm.L(270.0f));
            bd2Var.b7 = min;
        } else {
            int parentWidth = bd2Var.getParentWidth();
            if (bd2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - hm.L(i + 50), hm.L(270.0f));
            bd2Var.b7 = min;
        }
        bd2Var.w0(min, s67Var);
        bd2Var.setMessageObjectInternal(s67Var);
        int L = hm.L(70.0f);
        int i2 = bd2Var.hb;
        bd2Var.v0 = L + i2;
        if (bd2Var.J) {
            bd2Var.hb = i2 - hm.L(1.0f);
        }
        m79Var.getClass();
        if (s67Var.O3()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        m79Var.o(min - hm.L(f), 3);
        if (!m79Var.p) {
            m79Var.n = m79Var.m;
            if (TextUtils.isEmpty(s67Var.z)) {
                m79Var.n = hm.L(12.0f) + m79Var.n;
            } else {
                m79Var.n = hm.L(8.0f) + m79Var.n;
            }
            int i3 = m79Var.o;
            if (i3 > bd2Var.b7) {
                bd2Var.b7 = i3;
            }
            int L2 = hm.L(6.0f) + bd2Var.N9;
            if (s67.a4(s67Var.k) && !s67Var.m4()) {
                L2 -= hm.L(3.0f);
            } else if (s67Var.O3()) {
                L2 += hm.L(20.5f);
            }
            int extraTimeX = bd2Var.getExtraTimeX() + L2;
            if (!bd2Var.y2() && m79Var.r + extraTimeX >= bd2Var.b7) {
                m79Var.n = hm.L(12.0f) + m79Var.n;
                m79Var.k -= hm.L(12.0f);
            }
            bd2Var.v0 += m79Var.n;
        }
    }
}
