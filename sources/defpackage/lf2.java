package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class lf2 {
    public final eg2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public lf2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    public final void a(android.graphics.Canvas r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lf2.a(android.graphics.Canvas, float, float):void");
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
        eg2 eg2Var = this.a;
        lg2 lg2Var = eg2Var.Hb;
        int j2 = eg2Var.j2(i);
        int currentBackgroundRight = eg2Var.getCurrentBackgroundRight() - eg2Var.getCurrentBackgroundLeft();
        if (eg2Var.I) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int min = Math.min(j2, cn.M(f3) + currentBackgroundRight);
        if (eg2Var.U1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M3 = min - cn.M(i2 + 128);
        if (eg2Var.P4 == null) {
            kf2 kf2Var = new kf2(this, eg2Var, eg2Var.K4);
            eg2Var.P4 = kf2Var;
            fi7 fi7Var = eg2Var.W5;
            TLRPC.Message message = fi7Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && rnc.p(fi7Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            kf2Var.y(z2, false);
            eg2Var.P4.w(rnc.o(eg2Var.W5), false);
            eg2Var.P4.x(rnc.A(eg2Var.W5), false);
        }
        if (eg2Var.Z8 != 0) {
            this.b = cn.V1(dg9.w(21.0f, i, M3), eg2Var.l9, 1.0f - eg2Var.getVideoTranscriptionProgress());
            V1 = cn.V1(cn.M(3.0f) + eg2Var.N4, eg2Var.m9 - cn.M(40.0f), 1.0f - eg2Var.getVideoTranscriptionProgress());
            this.c = V1;
        } else {
            float w = dg9.w(21.0f, i, M3);
            fi7 fi7Var2 = eg2Var.W5;
            if (fi7Var2 != null && fi7Var2.a4()) {
                M = (cn.M(28.0f) * f2) + (eg2Var.getCurrentBackgroundLeft() - cn.M(40.0f));
            } else if (eg2Var.B2()) {
                M = Math.min(eg2Var.getPhotoImage().v() + cn.M(8.0f), eg2Var.getCompactRight() - cn.M(32.0f));
            } else {
                M = (cn.M(8.0f) + eg2Var.getCurrentBackgroundRight()) - (cn.M(40.0f) * f2);
            }
            this.b = cn.V1(w, M, 1.0f - eg2Var.getVideoTranscriptionProgress());
            float f9 = eg2Var.m7 + lg2Var.j0;
            if (eg2Var.M) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M4 = f9 - cn.M(28 - i3);
            qm9 qm9Var = eg2Var.R;
            if (!qm9Var.p) {
                M4 -= qm9Var.i(lg2Var.N1);
            }
            float V12 = cn.V1(M4, (eg2Var.getMediaOffsetY() + (cn.M(44.0f) + eg2Var.tb)) - cn.M(1.7f), eg2Var.getVideoTranscriptionProgress()) + cn.M(1.7f);
            float M5 = cn.M(3.0f) + eg2Var.N4;
            float M6 = V12 - cn.M(12.0f);
            if (eg2Var.W5.a4()) {
                M2 = 0.0f;
            } else {
                M2 = cn.M(28.0f) * f2;
            }
            V1 = cn.V1(M5, M6 - M2, 1.0f - eg2Var.getVideoTranscriptionProgress());
            this.c = V1;
        }
        kf2 kf2Var2 = eg2Var.P4;
        int i6 = (int) this.b;
        int i7 = (int) V1;
        int Y1 = cn.Y1(1.0f - eg2Var.getVideoTranscriptionProgress(), cn.M(30.0f), cn.M(32.0f));
        int Y12 = cn.Y1(1.0f - eg2Var.getVideoTranscriptionProgress(), cn.M(24.0f), cn.M(32.0f));
        int Y13 = cn.Y1(1.0f - eg2Var.getVideoTranscriptionProgress(), cn.M(8.0f), cn.M(16.0f));
        Rect rect = kf2Var2.u;
        if (Y1 == rect.width() && Y12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f10 = Y1 / 2.0f;
            float f11 = Y13;
            float f12 = Y12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            kf2Var2.H = (float) ((Math.atan((f10 - f11) / f12) * 180.0d) / 3.141592653589793d);
            kf2Var2.I = (float) ((Math.atan(f10 / (f12 - f11)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + Y1, i7 + Y12);
        int min2 = Math.min(Math.min(Y1, Y12) / 2, Y13);
        kf2Var2.F = min2;
        kf2Var2.G = min2 << 1;
        kf2 kf2Var3 = eg2Var.P4;
        if (eg2Var.C2()) {
            if (eg2Var.W5.a4()) {
                f8 = 0.02f;
            } else {
                f8 = 0.0f;
            }
            f6 = f8 + 0.06f;
        } else {
            f6 = 0.156f;
        }
        kf2Var3.B = f6;
        kf2 kf2Var4 = eg2Var.P4;
        if (eg2Var.B2()) {
            i4 = l8c.Na;
        } else {
            i4 = l8c.Tc;
        }
        int u0 = l8c.u0(i4, eg2Var.pc);
        if (eg2Var.W5.a4()) {
            i5 = l8c.Dc;
        } else {
            i5 = l8c.lk;
        }
        int u02 = l8c.u0(i5, eg2Var.pc);
        if (eg2Var.P1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = eg2Var.getVideoTranscriptionProgress();
        }
        int f13 = or2.f(videoTranscriptionProgress, u0, u02);
        l8c.u0(l8c.s6, eg2Var.pc);
        eg2Var.W5.Z3();
        if (eg2Var.P1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - eg2Var.getVideoTranscriptionProgress();
        }
        vj9 vj9Var = kf2Var4.p;
        vj9 vj9Var2 = kf2Var4.n;
        if (kf2Var4.b != f13) {
            z = true;
        } else {
            z = false;
        }
        kf2Var4.b = f13;
        kf2Var4.c = f13;
        int p = or2.p(f13, (int) (Color.alpha(f13) * kf2Var4.B));
        kf2Var4.a = p;
        kf2Var4.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f13);
        if (l8c.I.o()) {
            f7 = 0.3f;
        } else {
            f7 = 0.2f;
        }
        kf2Var4.d = l8c.s(p, or2.p(f13, (int) (alpha * f7)));
        Paint paint2 = kf2Var4.f;
        if (paint2 == null) {
            paint2 = new Paint();
            kf2Var4.f = paint2;
        }
        paint2.setColor(kf2Var4.a);
        kf2Var4.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || kf2Var4.q == null) {
            int M7 = cn.M(f4);
            int i8 = kf2Var4.d;
            l4a h0 = l8c.h0(M7, M7, M7, M7, 0, i8, i8);
            kf2Var4.q = h0;
            h0.setCallback(kf2Var4.r);
        }
        if (z) {
            vj9Var2.d0 = true;
            vj9Var2.M(kf2Var4.c, "Artboard Outlines");
            vj9Var2.j();
            vj9Var2.F(true);
            vj9Var2.R(0L);
            int alpha2 = Color.alpha(f13);
            kf2Var4.m = alpha2;
            vj9Var2.setAlpha(alpha2);
            vj9Var.d0 = true;
            vj9Var.M(kf2Var4.c, "Artboard Outlines");
            vj9Var.j();
            vj9Var.F(true);
            vj9Var.R(0L);
            int alpha3 = Color.alpha(f13);
            kf2Var4.o = alpha3;
            vj9Var.setAlpha(alpha3);
        }
        if (kf2Var4.g == null) {
            Paint paint3 = new Paint(1);
            kf2Var4.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            kf2Var4.g.setStrokeCap(Paint.Cap.ROUND);
        }
        kf2Var4.g.setColor(f13);
        eg2Var.P4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = cn.M(44.0f);
        eg2 eg2Var = this.a;
        canvas.translate(i, eg2Var.getMediaOffsetY() + M + eg2Var.tb + f);
        eg2Var.R4.draw(canvas);
        canvas.restore();
        fi7 fi7Var = eg2Var.W5;
        if (fi7Var.D != 0 && fi7Var.k.media_unread) {
            Paint paint = l8c.Q1;
            if (fi7Var.a4()) {
                i2 = l8c.nc;
            } else {
                i2 = l8c.le;
            }
            paint.setColor(l8c.u0(i2, eg2Var.pc));
            canvas.drawCircle(cn.M(6.0f) + i + eg2Var.T4, eg2Var.getMediaOffsetY() + cn.M(51.0f) + eg2Var.tb, cn.M(3.0f), l8c.Q1);
        }
    }

    public final void d(fi7 fi7Var, boolean z) {
        boolean z2;
        xh7 xh7Var;
        int M;
        ai7 ai7Var;
        eg2 eg2Var = this.a;
        qm9 qm9Var = eg2Var.R;
        boolean z3 = false;
        if (!eg2Var.A6 && fi7Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        eg2Var.N9 = z2;
        if ((eg2Var.n6 && !fi7Var.a4() && (fi7Var.W1() < 0 || fi7Var.W1() == 2666000)) || (((fi7Var.A3() && fi7Var.L4()) || (fi7Var.K3() && fi7Var.k.fwd_from.from_id == null)) && ((xh7Var = eg2Var.O) == null || (xh7Var.l & 4) != 0))) {
            z3 = true;
        }
        eg2Var.D9 = z3;
        int i = 52;
        if (cn.S1()) {
            int S0 = cn.S0();
            if (eg2Var.f7) {
                i = 71;
            } else if (!z) {
                i = eg2Var.getCompactAvatarColumnDp();
            }
            M = S0 - cn.M(i + 50);
            eg2Var.j7 = Math.min(cn.M(270.0f), M);
        } else {
            int parentWidth = eg2Var.getParentWidth();
            if (eg2Var.f7) {
                i = 71;
            } else if (!z) {
                i = eg2Var.getCompactAvatarColumnDp();
            }
            M = parentWidth - cn.M(i + 50);
            eg2Var.j7 = Math.min(cn.M(270.0f), M);
        }
        if (eg2Var.O != null) {
            eg2Var.j7 = M;
        }
        int w0 = eg2Var.w0(M, fi7Var);
        eg2Var.setMessageObjectInternal(fi7Var);
        eg2Var.y0 = cn.M(82.0f) + eg2Var.tb;
        if (cn.M(76.0f) + w0 >= (eg2Var.j7 - eg2Var.V9) - cn.M(12.0f)) {
            eg2Var.y0 = cn.M(14.0f) + eg2Var.y0;
        }
        if (eg2Var.O != null && (ai7Var = eg2Var.N) != null && ai7Var.d.size() > 1) {
            if ((eg2Var.O.l & 4) == 0) {
                eg2Var.y0 -= cn.M(6.0f);
                eg2Var.a2 -= cn.M(6.0f);
            }
            if ((eg2Var.O.l & 8) == 0) {
                eg2Var.y0 -= cn.M(6.0f);
            }
        }
        if (eg2Var.L) {
            eg2Var.tb -= cn.M(1.0f);
        }
        qm9Var.getClass();
        qm9Var.o(M - cn.M(24.0f), 3);
        if (!qm9Var.p) {
            qm9Var.n = cn.M(12.0f) + qm9Var.m;
            eg2Var.k3(fi7Var);
            int i2 = qm9Var.o;
            if (i2 > eg2Var.j7) {
                eg2Var.j7 = i2;
            }
            if (cn.M(24.0f) + qm9Var.r + eg2Var.V9 > eg2Var.j7) {
                qm9Var.n = cn.M(12.0f) + qm9Var.n;
                qm9Var.k -= cn.M(12.0f);
            }
            if (!fi7Var.G0 && fi7Var.z != null) {
                qm9Var.k = cn.M(14.0f) + qm9Var.k;
            }
            eg2Var.y0 += qm9Var.n;
        }
    }

    public final void e(fi7 fi7Var, boolean z) {
        int min;
        float f;
        eg2 eg2Var = this.a;
        qm9 qm9Var = eg2Var.R;
        boolean z2 = true;
        eg2Var.N9 = !eg2Var.A6;
        if ((!eg2Var.n6 || fi7Var.a4() || (fi7Var.W1() >= 0 && fi7Var.W1() != 2666000)) && ((!fi7Var.A3() || !fi7Var.L4()) && ((!fi7Var.K3() || fi7Var.k.fwd_from.from_id != null) && (!eg2Var.g7 || fi7Var.a4() || (!eg2Var.r6 && (!eg2Var.s6 || !eg2Var.e7)))))) {
            z2 = false;
        }
        eg2Var.D9 = z2;
        int i = 52;
        if (cn.S1()) {
            int S0 = cn.S0();
            if (eg2Var.f7) {
                i = 71;
            } else if (!z) {
                i = eg2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(S0 - cn.M(i + 50), cn.M(270.0f));
            eg2Var.j7 = min;
        } else {
            int parentWidth = eg2Var.getParentWidth();
            if (eg2Var.f7) {
                i = 71;
            } else if (!z) {
                i = eg2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(parentWidth - cn.M(i + 50), cn.M(270.0f));
            eg2Var.j7 = min;
        }
        eg2Var.w0(min, fi7Var);
        eg2Var.setMessageObjectInternal(fi7Var);
        int M = cn.M(70.0f);
        int i2 = eg2Var.tb;
        eg2Var.y0 = M + i2;
        if (eg2Var.L) {
            eg2Var.tb = i2 - cn.M(1.0f);
        }
        qm9Var.getClass();
        if (fi7Var.a4()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        qm9Var.o(min - cn.M(f), 3);
        if (!qm9Var.p) {
            qm9Var.n = qm9Var.m;
            if (TextUtils.isEmpty(fi7Var.z)) {
                qm9Var.n = cn.M(12.0f) + qm9Var.n;
            } else {
                qm9Var.n = cn.M(8.0f) + qm9Var.n;
            }
            int i3 = qm9Var.o;
            if (i3 > eg2Var.j7) {
                eg2Var.j7 = i3;
            }
            int M2 = cn.M(6.0f) + eg2Var.V9;
            if (fi7.m4(fi7Var.k) && !fi7Var.y4()) {
                M2 -= cn.M(3.0f);
            } else if (fi7Var.a4()) {
                M2 += cn.M(20.5f);
            }
            int extraTimeX = eg2Var.getExtraTimeX() + M2;
            if (!eg2Var.G2() && qm9Var.r + extraTimeX >= eg2Var.j7) {
                qm9Var.n = cn.M(12.0f) + qm9Var.n;
                qm9Var.k -= cn.M(12.0f);
            }
            eg2Var.y0 += qm9Var.n;
        }
    }
}
