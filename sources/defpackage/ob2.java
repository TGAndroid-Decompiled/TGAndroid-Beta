package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
public final class ob2 {
    public final hc2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public ob2(hc2 hc2Var) {
        this.a = hc2Var;
    }

    public final void a(android.graphics.Canvas r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob2.a(android.graphics.Canvas, float, float):void");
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
        hc2 hc2Var = this.a;
        nc2 nc2Var = hc2Var.Vb;
        int m2 = hc2Var.m2(i);
        int currentBackgroundRight = hc2Var.getCurrentBackgroundRight() - hc2Var.getCurrentBackgroundLeft();
        if (hc2Var.I) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int min = Math.min(m2, pm.M(f3) + currentBackgroundRight);
        if (hc2Var.U1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M3 = min - pm.M(i2 + 128);
        if (hc2Var.P4 == null) {
            nb2 nb2Var = new nb2(this, hc2Var, hc2Var.K4);
            hc2Var.P4 = nb2Var;
            z77 z77Var = hc2Var.W5;
            fac facVar = z77Var.k;
            if (facVar != null && facVar.voiceTranscriptionOpen && facVar.voiceTranscriptionFinal && k9f.p(z77Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            nb2Var.y(z2, false);
            hc2Var.P4.w(k9f.o(hc2Var.W5), false);
            hc2Var.P4.x(k9f.A(hc2Var.W5), false);
        }
        if (hc2Var.m9 != 0) {
            this.b = pm.V1(dd8.v(21.0f, i, M3), hc2Var.y9, 1.0f - hc2Var.getVideoTranscriptionProgress());
            V1 = pm.V1(pm.M(3.0f) + hc2Var.N4, hc2Var.z9 - pm.M(40.0f), 1.0f - hc2Var.getVideoTranscriptionProgress());
            this.c = V1;
        } else {
            float v = dd8.v(21.0f, i, M3);
            z77 z77Var2 = hc2Var.W5;
            if (z77Var2 != null && z77Var2.c4()) {
                M = (pm.M(28.0f) * f2) + (hc2Var.getCurrentBackgroundLeft() - pm.M(40.0f));
            } else if (hc2Var.E2()) {
                M = Math.min(hc2Var.getPhotoImage().v() + pm.M(8.0f), hc2Var.getCompactRight() - pm.M(32.0f));
            } else {
                M = (pm.M(8.0f) + hc2Var.getCurrentBackgroundRight()) - (pm.M(40.0f) * f2);
            }
            this.b = pm.V1(v, M, 1.0f - hc2Var.getVideoTranscriptionProgress());
            float f9 = hc2Var.m7 + nc2Var.j0;
            if (hc2Var.M) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M4 = f9 - pm.M(28 - i3);
            q99 q99Var = hc2Var.R;
            if (!q99Var.p) {
                M4 -= q99Var.i(nc2Var.N1);
            }
            float V12 = pm.V1(M4, (hc2Var.getMediaOffsetY() + (pm.M(44.0f) + hc2Var.Gb)) - pm.M(1.7f), hc2Var.getVideoTranscriptionProgress()) + pm.M(1.7f);
            float M5 = pm.M(3.0f) + hc2Var.N4;
            float M6 = V12 - pm.M(12.0f);
            if (hc2Var.W5.c4()) {
                M2 = 0.0f;
            } else {
                M2 = pm.M(28.0f) * f2;
            }
            V1 = pm.V1(M5, M6 - M2, 1.0f - hc2Var.getVideoTranscriptionProgress());
            this.c = V1;
        }
        nb2 nb2Var2 = hc2Var.P4;
        int i6 = (int) this.b;
        int i7 = (int) V1;
        int Y1 = pm.Y1(1.0f - hc2Var.getVideoTranscriptionProgress(), pm.M(30.0f), pm.M(32.0f));
        int Y12 = pm.Y1(1.0f - hc2Var.getVideoTranscriptionProgress(), pm.M(24.0f), pm.M(32.0f));
        int Y13 = pm.Y1(1.0f - hc2Var.getVideoTranscriptionProgress(), pm.M(8.0f), pm.M(16.0f));
        Rect rect = nb2Var2.u;
        if (Y1 == rect.width() && Y12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f10 = Y1 / 2.0f;
            float f11 = Y13;
            float f12 = Y12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            nb2Var2.H = (float) ((Math.atan((f10 - f11) / f12) * 180.0d) / 3.141592653589793d);
            nb2Var2.I = (float) ((Math.atan(f10 / (f12 - f11)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + Y1, i7 + Y12);
        int min2 = Math.min(Math.min(Y1, Y12) / 2, Y13);
        nb2Var2.F = min2;
        nb2Var2.G = min2 << 1;
        nb2 nb2Var3 = hc2Var.P4;
        if (hc2Var.F2()) {
            if (hc2Var.W5.c4()) {
                f8 = 0.02f;
            } else {
                f8 = 0.0f;
            }
            f6 = f8 + 0.06f;
        } else {
            f6 = 0.156f;
        }
        nb2Var3.B = f6;
        nb2 nb2Var4 = hc2Var.P4;
        if (hc2Var.E2()) {
            i4 = ave.Na;
        } else {
            i4 = ave.Tc;
        }
        int u0 = ave.u0(i4, hc2Var.Dc);
        if (hc2Var.W5.c4()) {
            i5 = ave.Dc;
        } else {
            i5 = ave.lk;
        }
        int u02 = ave.u0(i5, hc2Var.Dc);
        if (hc2Var.P1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = hc2Var.getVideoTranscriptionProgress();
        }
        int f13 = en2.f(videoTranscriptionProgress, u0, u02);
        ave.u0(ave.s6, hc2Var.Dc);
        hc2Var.W5.b4();
        if (hc2Var.P1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - hc2Var.getVideoTranscriptionProgress();
        }
        a79 a79Var = nb2Var4.p;
        a79 a79Var2 = nb2Var4.n;
        if (nb2Var4.b != f13) {
            z = true;
        } else {
            z = false;
        }
        nb2Var4.b = f13;
        nb2Var4.c = f13;
        int p = en2.p(f13, (int) (Color.alpha(f13) * nb2Var4.B));
        nb2Var4.a = p;
        nb2Var4.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f13);
        if (ave.I.o()) {
            f7 = 0.3f;
        } else {
            f7 = 0.2f;
        }
        nb2Var4.d = ave.s(p, en2.p(f13, (int) (alpha * f7)));
        Paint paint2 = nb2Var4.f;
        if (paint2 == null) {
            paint2 = new Paint();
            nb2Var4.f = paint2;
        }
        paint2.setColor(nb2Var4.a);
        nb2Var4.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || nb2Var4.q == null) {
            int M7 = pm.M(f4);
            int i8 = nb2Var4.d;
            rq9 h0 = ave.h0(M7, M7, M7, M7, 0, i8, i8);
            nb2Var4.q = h0;
            h0.setCallback(nb2Var4.r);
        }
        if (z) {
            a79Var2.d0 = true;
            a79Var2.M(nb2Var4.c, "Artboard Outlines");
            a79Var2.j();
            a79Var2.F(true);
            a79Var2.R(0L);
            int alpha2 = Color.alpha(f13);
            nb2Var4.m = alpha2;
            a79Var2.setAlpha(alpha2);
            a79Var.d0 = true;
            a79Var.M(nb2Var4.c, "Artboard Outlines");
            a79Var.j();
            a79Var.F(true);
            a79Var.R(0L);
            int alpha3 = Color.alpha(f13);
            nb2Var4.o = alpha3;
            a79Var.setAlpha(alpha3);
        }
        if (nb2Var4.g == null) {
            Paint paint3 = new Paint(1);
            nb2Var4.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            nb2Var4.g.setStrokeCap(Paint.Cap.ROUND);
        }
        nb2Var4.g.setColor(f13);
        hc2Var.P4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = pm.M(44.0f);
        hc2 hc2Var = this.a;
        canvas.translate(i, hc2Var.getMediaOffsetY() + M + hc2Var.Gb + f);
        hc2Var.R4.draw(canvas);
        canvas.restore();
        z77 z77Var = hc2Var.W5;
        if (z77Var.D != 0 && z77Var.k.media_unread) {
            Paint paint = ave.Q1;
            if (z77Var.c4()) {
                i2 = ave.nc;
            } else {
                i2 = ave.le;
            }
            paint.setColor(ave.u0(i2, hc2Var.Dc));
            canvas.drawCircle(pm.M(6.0f) + i + hc2Var.T4, hc2Var.getMediaOffsetY() + pm.M(51.0f) + hc2Var.Gb, pm.M(3.0f), ave.Q1);
        }
    }

    public final void d(z77 z77Var, boolean z) {
        boolean z2;
        r77 r77Var;
        int M;
        u77 u77Var;
        hc2 hc2Var = this.a;
        q99 q99Var = hc2Var.R;
        boolean z3 = false;
        if (!hc2Var.A6 && z77Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        hc2Var.aa = z2;
        if ((hc2Var.n6 && !z77Var.c4() && (z77Var.X1() < 0 || z77Var.X1() == 2666000)) || (((z77Var.C3() && z77Var.N4()) || (z77Var.M3() && z77Var.k.fwd_from.from_id == null)) && ((r77Var = hc2Var.O) == null || (r77Var.l & 4) != 0))) {
            z3 = true;
        }
        hc2Var.Q9 = z3;
        int i = 52;
        if (pm.S1()) {
            int S0 = pm.S0();
            if (hc2Var.f7) {
                i = 71;
            } else if (!z) {
                i = hc2Var.getCompactAvatarColumnDp();
            }
            M = S0 - pm.M(i + 50);
            hc2Var.j7 = Math.min(pm.M(270.0f), M);
        } else {
            int parentWidth = hc2Var.getParentWidth();
            if (hc2Var.f7) {
                i = 71;
            } else if (!z) {
                i = hc2Var.getCompactAvatarColumnDp();
            }
            M = parentWidth - pm.M(i + 50);
            hc2Var.j7 = Math.min(pm.M(270.0f), M);
        }
        if (hc2Var.O != null) {
            hc2Var.j7 = M;
        }
        int w0 = hc2Var.w0(M, z77Var);
        hc2Var.setMessageObjectInternal(z77Var);
        hc2Var.y0 = pm.M(82.0f) + hc2Var.Gb;
        if (pm.M(76.0f) + w0 >= (hc2Var.j7 - hc2Var.ia) - pm.M(12.0f)) {
            hc2Var.y0 = pm.M(14.0f) + hc2Var.y0;
        }
        if (hc2Var.O != null && (u77Var = hc2Var.N) != null && u77Var.d.size() > 1) {
            if ((hc2Var.O.l & 4) == 0) {
                hc2Var.y0 -= pm.M(6.0f);
                hc2Var.a2 -= pm.M(6.0f);
            }
            if ((hc2Var.O.l & 8) == 0) {
                hc2Var.y0 -= pm.M(6.0f);
            }
        }
        if (hc2Var.L) {
            hc2Var.Gb -= pm.M(1.0f);
        }
        q99Var.getClass();
        q99Var.o(M - pm.M(24.0f), 3);
        if (!q99Var.p) {
            q99Var.n = pm.M(12.0f) + q99Var.m;
            hc2Var.n3(z77Var);
            int i2 = q99Var.o;
            if (i2 > hc2Var.j7) {
                hc2Var.j7 = i2;
            }
            if (pm.M(24.0f) + q99Var.r + hc2Var.ia > hc2Var.j7) {
                q99Var.n = pm.M(12.0f) + q99Var.n;
                q99Var.k -= pm.M(12.0f);
            }
            if (!z77Var.G0 && z77Var.z != null) {
                q99Var.k = pm.M(14.0f) + q99Var.k;
            }
            hc2Var.y0 += q99Var.n;
        }
    }

    public final void e(z77 z77Var, boolean z) {
        int min;
        float f;
        hc2 hc2Var = this.a;
        q99 q99Var = hc2Var.R;
        boolean z2 = true;
        hc2Var.aa = !hc2Var.A6;
        if ((!hc2Var.n6 || z77Var.c4() || (z77Var.X1() >= 0 && z77Var.X1() != 2666000)) && ((!z77Var.C3() || !z77Var.N4()) && ((!z77Var.M3() || z77Var.k.fwd_from.from_id != null) && (!hc2Var.g7 || z77Var.c4() || (!hc2Var.r6 && (!hc2Var.s6 || !hc2Var.e7)))))) {
            z2 = false;
        }
        hc2Var.Q9 = z2;
        int i = 52;
        if (pm.S1()) {
            int S0 = pm.S0();
            if (hc2Var.f7) {
                i = 71;
            } else if (!z) {
                i = hc2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(S0 - pm.M(i + 50), pm.M(270.0f));
            hc2Var.j7 = min;
        } else {
            int parentWidth = hc2Var.getParentWidth();
            if (hc2Var.f7) {
                i = 71;
            } else if (!z) {
                i = hc2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(parentWidth - pm.M(i + 50), pm.M(270.0f));
            hc2Var.j7 = min;
        }
        hc2Var.w0(min, z77Var);
        hc2Var.setMessageObjectInternal(z77Var);
        int M = pm.M(70.0f);
        int i2 = hc2Var.Gb;
        hc2Var.y0 = M + i2;
        if (hc2Var.L) {
            hc2Var.Gb = i2 - pm.M(1.0f);
        }
        q99Var.getClass();
        if (z77Var.c4()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        q99Var.o(min - pm.M(f), 3);
        if (!q99Var.p) {
            q99Var.n = q99Var.m;
            if (TextUtils.isEmpty(z77Var.z)) {
                q99Var.n = pm.M(12.0f) + q99Var.n;
            } else {
                q99Var.n = pm.M(8.0f) + q99Var.n;
            }
            int i3 = q99Var.o;
            if (i3 > hc2Var.j7) {
                hc2Var.j7 = i3;
            }
            int M2 = pm.M(6.0f) + hc2Var.ia;
            if (z77.o4(z77Var.k) && !z77Var.A4()) {
                M2 -= pm.M(3.0f);
            } else if (z77Var.c4()) {
                M2 += pm.M(20.5f);
            }
            int extraTimeX = hc2Var.getExtraTimeX() + M2;
            if (!hc2Var.J2() && q99Var.r + extraTimeX >= hc2Var.j7) {
                q99Var.n = pm.M(12.0f) + q99Var.n;
                q99Var.k -= pm.M(12.0f);
            }
            hc2Var.y0 += q99Var.n;
        }
    }
}
