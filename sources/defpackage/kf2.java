package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class kf2 {
    public final dg2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public kf2(dg2 dg2Var) {
        this.a = dg2Var;
    }

    public final void a(android.graphics.Canvas r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf2.a(android.graphics.Canvas, float, float):void");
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
        dg2 dg2Var = this.a;
        kg2 kg2Var = dg2Var.Hb;
        int j2 = dg2Var.j2(i);
        int currentBackgroundRight = dg2Var.getCurrentBackgroundRight() - dg2Var.getCurrentBackgroundLeft();
        if (dg2Var.I) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int min = Math.min(j2, cn.M(f3) + currentBackgroundRight);
        if (dg2Var.U1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M3 = min - cn.M(i2 + 128);
        if (dg2Var.P4 == null) {
            jf2 jf2Var = new jf2(this, dg2Var, dg2Var.K4);
            dg2Var.P4 = jf2Var;
            qh7 qh7Var = dg2Var.W5;
            TLRPC.Message message = qh7Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && jmc.p(qh7Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            jf2Var.y(z2, false);
            dg2Var.P4.w(jmc.o(dg2Var.W5), false);
            dg2Var.P4.x(jmc.A(dg2Var.W5), false);
        }
        if (dg2Var.Z8 != 0) {
            this.b = cn.V1(hd9.v(21.0f, i, M3), dg2Var.l9, 1.0f - dg2Var.getVideoTranscriptionProgress());
            V1 = cn.V1(cn.M(3.0f) + dg2Var.N4, dg2Var.m9 - cn.M(40.0f), 1.0f - dg2Var.getVideoTranscriptionProgress());
            this.c = V1;
        } else {
            float v = hd9.v(21.0f, i, M3);
            qh7 qh7Var2 = dg2Var.W5;
            if (qh7Var2 != null && qh7Var2.a4()) {
                M = (cn.M(28.0f) * f2) + (dg2Var.getCurrentBackgroundLeft() - cn.M(40.0f));
            } else if (dg2Var.B2()) {
                M = Math.min(dg2Var.getPhotoImage().v() + cn.M(8.0f), dg2Var.getCompactRight() - cn.M(32.0f));
            } else {
                M = (cn.M(8.0f) + dg2Var.getCurrentBackgroundRight()) - (cn.M(40.0f) * f2);
            }
            this.b = cn.V1(v, M, 1.0f - dg2Var.getVideoTranscriptionProgress());
            float f9 = dg2Var.m7 + kg2Var.j0;
            if (dg2Var.M) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M4 = f9 - cn.M(28 - i3);
            ql9 ql9Var = dg2Var.R;
            if (!ql9Var.p) {
                M4 -= ql9Var.i(kg2Var.N1);
            }
            float V12 = cn.V1(M4, (dg2Var.getMediaOffsetY() + (cn.M(44.0f) + dg2Var.tb)) - cn.M(1.7f), dg2Var.getVideoTranscriptionProgress()) + cn.M(1.7f);
            float M5 = cn.M(3.0f) + dg2Var.N4;
            float M6 = V12 - cn.M(12.0f);
            if (dg2Var.W5.a4()) {
                M2 = 0.0f;
            } else {
                M2 = cn.M(28.0f) * f2;
            }
            V1 = cn.V1(M5, M6 - M2, 1.0f - dg2Var.getVideoTranscriptionProgress());
            this.c = V1;
        }
        jf2 jf2Var2 = dg2Var.P4;
        int i6 = (int) this.b;
        int i7 = (int) V1;
        int Y1 = cn.Y1(1.0f - dg2Var.getVideoTranscriptionProgress(), cn.M(30.0f), cn.M(32.0f));
        int Y12 = cn.Y1(1.0f - dg2Var.getVideoTranscriptionProgress(), cn.M(24.0f), cn.M(32.0f));
        int Y13 = cn.Y1(1.0f - dg2Var.getVideoTranscriptionProgress(), cn.M(8.0f), cn.M(16.0f));
        Rect rect = jf2Var2.u;
        if (Y1 == rect.width() && Y12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f10 = Y1 / 2.0f;
            float f11 = Y13;
            float f12 = Y12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            jf2Var2.H = (float) ((Math.atan((f10 - f11) / f12) * 180.0d) / 3.141592653589793d);
            jf2Var2.I = (float) ((Math.atan(f10 / (f12 - f11)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + Y1, i7 + Y12);
        int min2 = Math.min(Math.min(Y1, Y12) / 2, Y13);
        jf2Var2.F = min2;
        jf2Var2.G = min2 << 1;
        jf2 jf2Var3 = dg2Var.P4;
        if (dg2Var.C2()) {
            if (dg2Var.W5.a4()) {
                f8 = 0.02f;
            } else {
                f8 = 0.0f;
            }
            f6 = f8 + 0.06f;
        } else {
            f6 = 0.156f;
        }
        jf2Var3.B = f6;
        jf2 jf2Var4 = dg2Var.P4;
        if (dg2Var.B2()) {
            i4 = d7c.Na;
        } else {
            i4 = d7c.Tc;
        }
        int u0 = d7c.u0(i4, dg2Var.pc);
        if (dg2Var.W5.a4()) {
            i5 = d7c.Dc;
        } else {
            i5 = d7c.lk;
        }
        int u02 = d7c.u0(i5, dg2Var.pc);
        if (dg2Var.P1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = dg2Var.getVideoTranscriptionProgress();
        }
        int f13 = mr2.f(videoTranscriptionProgress, u0, u02);
        d7c.u0(d7c.s6, dg2Var.pc);
        dg2Var.W5.Z3();
        if (dg2Var.P1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - dg2Var.getVideoTranscriptionProgress();
        }
        vi9 vi9Var = jf2Var4.p;
        vi9 vi9Var2 = jf2Var4.n;
        if (jf2Var4.b != f13) {
            z = true;
        } else {
            z = false;
        }
        jf2Var4.b = f13;
        jf2Var4.c = f13;
        int p = mr2.p(f13, (int) (Color.alpha(f13) * jf2Var4.B));
        jf2Var4.a = p;
        jf2Var4.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f13);
        if (d7c.I.o()) {
            f7 = 0.3f;
        } else {
            f7 = 0.2f;
        }
        jf2Var4.d = d7c.s(p, mr2.p(f13, (int) (alpha * f7)));
        Paint paint2 = jf2Var4.f;
        if (paint2 == null) {
            paint2 = new Paint();
            jf2Var4.f = paint2;
        }
        paint2.setColor(jf2Var4.a);
        jf2Var4.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || jf2Var4.q == null) {
            int M7 = cn.M(f4);
            int i8 = jf2Var4.d;
            k3a h0 = d7c.h0(M7, M7, M7, M7, 0, i8, i8);
            jf2Var4.q = h0;
            h0.setCallback(jf2Var4.r);
        }
        if (z) {
            vi9Var2.d0 = true;
            vi9Var2.M(jf2Var4.c, "Artboard Outlines");
            vi9Var2.j();
            vi9Var2.F(true);
            vi9Var2.R(0L);
            int alpha2 = Color.alpha(f13);
            jf2Var4.m = alpha2;
            vi9Var2.setAlpha(alpha2);
            vi9Var.d0 = true;
            vi9Var.M(jf2Var4.c, "Artboard Outlines");
            vi9Var.j();
            vi9Var.F(true);
            vi9Var.R(0L);
            int alpha3 = Color.alpha(f13);
            jf2Var4.o = alpha3;
            vi9Var.setAlpha(alpha3);
        }
        if (jf2Var4.g == null) {
            Paint paint3 = new Paint(1);
            jf2Var4.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            jf2Var4.g.setStrokeCap(Paint.Cap.ROUND);
        }
        jf2Var4.g.setColor(f13);
        dg2Var.P4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = cn.M(44.0f);
        dg2 dg2Var = this.a;
        canvas.translate(i, dg2Var.getMediaOffsetY() + M + dg2Var.tb + f);
        dg2Var.R4.draw(canvas);
        canvas.restore();
        qh7 qh7Var = dg2Var.W5;
        if (qh7Var.D != 0 && qh7Var.k.media_unread) {
            Paint paint = d7c.Q1;
            if (qh7Var.a4()) {
                i2 = d7c.nc;
            } else {
                i2 = d7c.le;
            }
            paint.setColor(d7c.u0(i2, dg2Var.pc));
            canvas.drawCircle(cn.M(6.0f) + i + dg2Var.T4, dg2Var.getMediaOffsetY() + cn.M(51.0f) + dg2Var.tb, cn.M(3.0f), d7c.Q1);
        }
    }

    public final void d(qh7 qh7Var, boolean z) {
        boolean z2;
        ih7 ih7Var;
        int M;
        lh7 lh7Var;
        dg2 dg2Var = this.a;
        ql9 ql9Var = dg2Var.R;
        boolean z3 = false;
        if (!dg2Var.A6 && qh7Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        dg2Var.N9 = z2;
        if ((dg2Var.n6 && !qh7Var.a4() && (qh7Var.W1() < 0 || qh7Var.W1() == 2666000)) || (((qh7Var.A3() && qh7Var.L4()) || (qh7Var.K3() && qh7Var.k.fwd_from.from_id == null)) && ((ih7Var = dg2Var.O) == null || (ih7Var.l & 4) != 0))) {
            z3 = true;
        }
        dg2Var.D9 = z3;
        int i = 52;
        if (cn.S1()) {
            int S0 = cn.S0();
            if (dg2Var.f7) {
                i = 71;
            } else if (!z) {
                i = dg2Var.getCompactAvatarColumnDp();
            }
            M = S0 - cn.M(i + 50);
            dg2Var.j7 = Math.min(cn.M(270.0f), M);
        } else {
            int parentWidth = dg2Var.getParentWidth();
            if (dg2Var.f7) {
                i = 71;
            } else if (!z) {
                i = dg2Var.getCompactAvatarColumnDp();
            }
            M = parentWidth - cn.M(i + 50);
            dg2Var.j7 = Math.min(cn.M(270.0f), M);
        }
        if (dg2Var.O != null) {
            dg2Var.j7 = M;
        }
        int w0 = dg2Var.w0(M, qh7Var);
        dg2Var.setMessageObjectInternal(qh7Var);
        dg2Var.y0 = cn.M(82.0f) + dg2Var.tb;
        if (cn.M(76.0f) + w0 >= (dg2Var.j7 - dg2Var.V9) - cn.M(12.0f)) {
            dg2Var.y0 = cn.M(14.0f) + dg2Var.y0;
        }
        if (dg2Var.O != null && (lh7Var = dg2Var.N) != null && lh7Var.d.size() > 1) {
            if ((dg2Var.O.l & 4) == 0) {
                dg2Var.y0 -= cn.M(6.0f);
                dg2Var.a2 -= cn.M(6.0f);
            }
            if ((dg2Var.O.l & 8) == 0) {
                dg2Var.y0 -= cn.M(6.0f);
            }
        }
        if (dg2Var.L) {
            dg2Var.tb -= cn.M(1.0f);
        }
        ql9Var.getClass();
        ql9Var.o(M - cn.M(24.0f), 3);
        if (!ql9Var.p) {
            ql9Var.n = cn.M(12.0f) + ql9Var.m;
            dg2Var.k3(qh7Var);
            int i2 = ql9Var.o;
            if (i2 > dg2Var.j7) {
                dg2Var.j7 = i2;
            }
            if (cn.M(24.0f) + ql9Var.r + dg2Var.V9 > dg2Var.j7) {
                ql9Var.n = cn.M(12.0f) + ql9Var.n;
                ql9Var.k -= cn.M(12.0f);
            }
            if (!qh7Var.G0 && qh7Var.z != null) {
                ql9Var.k = cn.M(14.0f) + ql9Var.k;
            }
            dg2Var.y0 += ql9Var.n;
        }
    }

    public final void e(qh7 qh7Var, boolean z) {
        int min;
        float f;
        dg2 dg2Var = this.a;
        ql9 ql9Var = dg2Var.R;
        boolean z2 = true;
        dg2Var.N9 = !dg2Var.A6;
        if ((!dg2Var.n6 || qh7Var.a4() || (qh7Var.W1() >= 0 && qh7Var.W1() != 2666000)) && ((!qh7Var.A3() || !qh7Var.L4()) && ((!qh7Var.K3() || qh7Var.k.fwd_from.from_id != null) && (!dg2Var.g7 || qh7Var.a4() || (!dg2Var.r6 && (!dg2Var.s6 || !dg2Var.e7)))))) {
            z2 = false;
        }
        dg2Var.D9 = z2;
        int i = 52;
        if (cn.S1()) {
            int S0 = cn.S0();
            if (dg2Var.f7) {
                i = 71;
            } else if (!z) {
                i = dg2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(S0 - cn.M(i + 50), cn.M(270.0f));
            dg2Var.j7 = min;
        } else {
            int parentWidth = dg2Var.getParentWidth();
            if (dg2Var.f7) {
                i = 71;
            } else if (!z) {
                i = dg2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(parentWidth - cn.M(i + 50), cn.M(270.0f));
            dg2Var.j7 = min;
        }
        dg2Var.w0(min, qh7Var);
        dg2Var.setMessageObjectInternal(qh7Var);
        int M = cn.M(70.0f);
        int i2 = dg2Var.tb;
        dg2Var.y0 = M + i2;
        if (dg2Var.L) {
            dg2Var.tb = i2 - cn.M(1.0f);
        }
        ql9Var.getClass();
        if (qh7Var.a4()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        ql9Var.o(min - cn.M(f), 3);
        if (!ql9Var.p) {
            ql9Var.n = ql9Var.m;
            if (TextUtils.isEmpty(qh7Var.z)) {
                ql9Var.n = cn.M(12.0f) + ql9Var.n;
            } else {
                ql9Var.n = cn.M(8.0f) + ql9Var.n;
            }
            int i3 = ql9Var.o;
            if (i3 > dg2Var.j7) {
                dg2Var.j7 = i3;
            }
            int M2 = cn.M(6.0f) + dg2Var.V9;
            if (qh7.m4(qh7Var.k) && !qh7Var.y4()) {
                M2 -= cn.M(3.0f);
            } else if (qh7Var.a4()) {
                M2 += cn.M(20.5f);
            }
            int extraTimeX = dg2Var.getExtraTimeX() + M2;
            if (!dg2Var.G2() && ql9Var.r + extraTimeX >= dg2Var.j7) {
                ql9Var.n = cn.M(12.0f) + ql9Var.n;
                ql9Var.k -= cn.M(12.0f);
            }
            dg2Var.y0 += ql9Var.n;
        }
    }
}
