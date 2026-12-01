package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class ic2 {
    public final yc2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public ic2(yc2 yc2Var) {
        this.a = yc2Var;
    }

    public final void a(android.graphics.Canvas r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic2.a(android.graphics.Canvas, float, float):void");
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
        yc2 yc2Var = this.a;
        fd2 fd2Var = yc2Var.vb;
        int currentBackgroundRight = yc2Var.getCurrentBackgroundRight() - yc2Var.getCurrentBackgroundLeft();
        if (yc2Var.G) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int M3 = gl.M(f3) + currentBackgroundRight;
        if (yc2Var.R1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M4 = M3 - gl.M(i2 + 128);
        if (yc2Var.J4 == null) {
            hc2 hc2Var = new hc2(this, yc2Var, yc2Var.E4);
            yc2Var.J4 = hc2Var;
            z77 z77Var = yc2Var.Q5;
            TLRPC.Message message = z77Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && u7c.p(z77Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            hc2Var.y(z2, false);
            yc2Var.J4.w(u7c.o(yc2Var.Q5), false);
            yc2Var.J4.x(u7c.A(yc2Var.Q5), false);
        }
        if (yc2Var.R8 != 0) {
            this.b = gl.S1(jm9.v(21.0f, i, M4), yc2Var.d9, 1.0f - yc2Var.getVideoTranscriptionProgress());
            S1 = gl.S1(gl.M(3.0f) + yc2Var.H4, yc2Var.e9 - gl.M(40.0f), 1.0f - yc2Var.getVideoTranscriptionProgress());
            this.c = S1;
        } else {
            float v = jm9.v(21.0f, i, M4);
            z77 z77Var2 = yc2Var.Q5;
            if (z77Var2 != null && z77Var2.O3()) {
                M = (gl.M(28.0f) * f2) + (yc2Var.getCurrentBackgroundLeft() - gl.M(40.0f));
            } else if (yc2Var.v2()) {
                M = Math.min(yc2Var.getPhotoImage().w() + gl.M(8.0f), yc2Var.getCompactRight() - gl.M(32.0f));
            } else {
                M = (gl.M(8.0f) + yc2Var.getCurrentBackgroundRight()) - (gl.M(40.0f) * f2);
            }
            this.b = gl.S1(v, M, 1.0f - yc2Var.getVideoTranscriptionProgress());
            float f7 = yc2Var.e7 + fd2Var.j0;
            if (yc2Var.K) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M5 = f7 - gl.M(28 - i3);
            l99 l99Var = yc2Var.O;
            if (!l99Var.p) {
                M5 -= l99Var.i(fd2Var.L1);
            }
            float S12 = gl.S1(M5, (yc2Var.getMediaOffsetY() + (gl.M(44.0f) + yc2Var.hb)) - gl.M(1.7f), yc2Var.getVideoTranscriptionProgress()) + gl.M(1.7f);
            float M6 = gl.M(3.0f) + yc2Var.H4;
            float M7 = S12 - gl.M(12.0f);
            if (yc2Var.Q5.O3()) {
                M2 = 0.0f;
            } else {
                M2 = gl.M(28.0f) * f2;
            }
            S1 = gl.S1(M6, M7 - M2, 1.0f - yc2Var.getVideoTranscriptionProgress());
            this.c = S1;
        }
        hc2 hc2Var2 = yc2Var.J4;
        int i6 = (int) this.b;
        int i7 = (int) S1;
        int V1 = gl.V1(1.0f - yc2Var.getVideoTranscriptionProgress(), gl.M(30.0f), gl.M(32.0f));
        int V12 = gl.V1(1.0f - yc2Var.getVideoTranscriptionProgress(), gl.M(24.0f), gl.M(32.0f));
        int V13 = gl.V1(1.0f - yc2Var.getVideoTranscriptionProgress(), gl.M(8.0f), gl.M(16.0f));
        Rect rect = hc2Var2.u;
        if (V1 == rect.width() && V12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f8 = V1 / 2.0f;
            float f9 = V13;
            float f10 = V12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            hc2Var2.G = (float) ((Math.atan((f8 - f9) / f10) * 180.0d) / 3.141592653589793d);
            hc2Var2.H = (float) ((Math.atan(f8 / (f10 - f9)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + V1, i7 + V12);
        int min = Math.min(Math.min(V1, V12) / 2, V13);
        hc2Var2.E = min;
        hc2Var2.F = min << 1;
        hc2 hc2Var3 = yc2Var.J4;
        if (yc2Var.v2()) {
            i4 = zsb.Ta;
        } else {
            i4 = zsb.Zc;
        }
        int v0 = zsb.v0(i4, yc2Var.dc);
        if (yc2Var.Q5.O3()) {
            i5 = zsb.Jc;
        } else {
            i5 = zsb.tk;
        }
        int v02 = zsb.v0(i5, yc2Var.dc);
        if (yc2Var.M1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = yc2Var.getVideoTranscriptionProgress();
        }
        int f11 = yn2.f(videoTranscriptionProgress, v0, v02);
        zsb.v0(zsb.y6, yc2Var.dc);
        yc2Var.Q5.N3();
        if (yc2Var.M1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - yc2Var.getVideoTranscriptionProgress();
        }
        o69 o69Var = hc2Var3.p;
        o69 o69Var2 = hc2Var3.n;
        if (hc2Var3.b != f11) {
            z = true;
        } else {
            z = false;
        }
        hc2Var3.b = f11;
        hc2Var3.c = f11;
        int o = yn2.o(f11, (int) (Color.alpha(f11) * 0.156f));
        hc2Var3.a = o;
        hc2Var3.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f11);
        if (zsb.I.o()) {
            f6 = 0.3f;
        } else {
            f6 = 0.2f;
        }
        hc2Var3.d = zsb.v(o, yn2.o(f11, (int) (alpha * f6)));
        Paint paint2 = hc2Var3.f;
        if (paint2 == null) {
            paint2 = new Paint();
            hc2Var3.f = paint2;
        }
        paint2.setColor(hc2Var3.a);
        hc2Var3.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || hc2Var3.q == null) {
            int M8 = gl.M(f4);
            int i8 = hc2Var3.d;
            rf0 i0 = zsb.i0(M8, M8, M8, M8, 0, i8, i8);
            hc2Var3.q = i0;
            i0.setCallback(hc2Var3.r);
        }
        if (z) {
            o69Var2.a0 = true;
            o69Var2.L(hc2Var3.c, "Artboard Outlines");
            o69Var2.j();
            o69Var2.E(true);
            o69Var2.Q(0L);
            int alpha2 = Color.alpha(f11);
            hc2Var3.m = alpha2;
            o69Var2.setAlpha(alpha2);
            o69Var.a0 = true;
            o69Var.L(hc2Var3.c, "Artboard Outlines");
            o69Var.j();
            o69Var.E(true);
            o69Var.Q(0L);
            int alpha3 = Color.alpha(f11);
            hc2Var3.o = alpha3;
            o69Var.setAlpha(alpha3);
        }
        if (hc2Var3.g == null) {
            Paint paint3 = new Paint(1);
            hc2Var3.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            hc2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        hc2Var3.g.setColor(f11);
        yc2Var.J4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = gl.M(44.0f);
        yc2 yc2Var = this.a;
        canvas.translate(i, yc2Var.getMediaOffsetY() + M + yc2Var.hb + f);
        yc2Var.L4.draw(canvas);
        canvas.restore();
        z77 z77Var = yc2Var.Q5;
        if (z77Var.D != 0 && z77Var.k.media_unread) {
            Paint paint = zsb.S1;
            if (z77Var.O3()) {
                i2 = zsb.tc;
            } else {
                i2 = zsb.re;
            }
            paint.setColor(zsb.v0(i2, yc2Var.dc));
            canvas.drawCircle(gl.M(6.0f) + i + yc2Var.N4, yc2Var.getMediaOffsetY() + gl.M(51.0f) + yc2Var.hb, gl.M(3.0f), zsb.S1);
        }
    }

    public final void d(z77 z77Var, boolean z) {
        boolean z2;
        boolean z3;
        r77 r77Var;
        int M;
        u77 u77Var;
        yc2 yc2Var = this.a;
        l99 l99Var = yc2Var.O;
        int i = 0;
        if (!yc2Var.u6 && z77Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        yc2Var.F9 = z2;
        if ((yc2Var.h6 && !z77Var.O3() && (z77Var.P1() < 0 || z77Var.P1() == 2666000)) || (((z77Var.o3() && z77Var.z4()) || (z77Var.y3() && z77Var.k.fwd_from.from_id == null)) && ((r77Var = yc2Var.M) == null || (r77Var.l & 4) != 0))) {
            z3 = true;
        } else {
            z3 = false;
        }
        yc2Var.v9 = z3;
        if (gl.P1()) {
            int Q0 = gl.Q0();
            if (yc2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = Q0 - gl.M(i + 50);
            yc2Var.b7 = Math.min(gl.M(270.0f), M);
        } else {
            int parentWidth = yc2Var.getParentWidth();
            if (yc2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - gl.M(i + 50);
            yc2Var.b7 = Math.min(gl.M(270.0f), M);
        }
        if (yc2Var.M != null) {
            yc2Var.b7 = M;
        }
        int v0 = yc2Var.v0(M, z77Var);
        yc2Var.setMessageObjectInternal(z77Var);
        yc2Var.v0 = gl.M(82.0f) + yc2Var.hb;
        if (gl.M(76.0f) + v0 >= (yc2Var.b7 - yc2Var.N9) - gl.M(12.0f)) {
            yc2Var.v0 = gl.M(14.0f) + yc2Var.v0;
        }
        if (yc2Var.M != null && (u77Var = yc2Var.L) != null && u77Var.d.size() > 1) {
            if ((yc2Var.M.l & 4) == 0) {
                yc2Var.v0 -= gl.M(6.0f);
                yc2Var.X1 -= gl.M(6.0f);
            }
            if ((yc2Var.M.l & 8) == 0) {
                yc2Var.v0 -= gl.M(6.0f);
            }
        }
        if (yc2Var.J) {
            yc2Var.hb -= gl.M(1.0f);
        }
        l99Var.getClass();
        l99Var.o(M - gl.M(24.0f), 3);
        if (!l99Var.p) {
            l99Var.n = gl.M(12.0f) + l99Var.m;
            yc2Var.Z2(z77Var);
            int i2 = l99Var.o;
            if (i2 > yc2Var.b7) {
                yc2Var.b7 = i2;
            }
            if (gl.M(24.0f) + l99Var.r + yc2Var.N9 > yc2Var.b7) {
                l99Var.n = gl.M(12.0f) + l99Var.n;
                l99Var.k -= gl.M(12.0f);
            }
            if (!z77Var.G0 && z77Var.z != null) {
                l99Var.k = gl.M(14.0f) + l99Var.k;
            }
            yc2Var.v0 += l99Var.n;
        }
    }

    public final void e(z77 z77Var, boolean z) {
        int min;
        float f;
        yc2 yc2Var = this.a;
        l99 l99Var = yc2Var.O;
        boolean z2 = true;
        yc2Var.F9 = !yc2Var.u6;
        int i = 0;
        if ((!yc2Var.h6 || z77Var.O3() || (z77Var.P1() >= 0 && z77Var.P1() != 2666000)) && ((!z77Var.o3() || !z77Var.z4()) && ((!z77Var.y3() || z77Var.k.fwd_from.from_id != null) && (!yc2Var.Y6 || z77Var.O3() || (!yc2Var.l6 && (!yc2Var.m6 || !yc2Var.W6)))))) {
            z2 = false;
        }
        yc2Var.v9 = z2;
        if (gl.P1()) {
            int Q0 = gl.Q0();
            if (yc2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(Q0 - gl.M(i + 50), gl.M(270.0f));
            yc2Var.b7 = min;
        } else {
            int parentWidth = yc2Var.getParentWidth();
            if (yc2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - gl.M(i + 50), gl.M(270.0f));
            yc2Var.b7 = min;
        }
        yc2Var.v0(min, z77Var);
        yc2Var.setMessageObjectInternal(z77Var);
        int M = gl.M(70.0f);
        int i2 = yc2Var.hb;
        yc2Var.v0 = M + i2;
        if (yc2Var.J) {
            yc2Var.hb = i2 - gl.M(1.0f);
        }
        l99Var.getClass();
        if (z77Var.O3()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        l99Var.o(min - gl.M(f), 3);
        if (!l99Var.p) {
            l99Var.n = l99Var.m;
            if (TextUtils.isEmpty(z77Var.z)) {
                l99Var.n = gl.M(12.0f) + l99Var.n;
            } else {
                l99Var.n = gl.M(8.0f) + l99Var.n;
            }
            int i3 = l99Var.o;
            if (i3 > yc2Var.b7) {
                yc2Var.b7 = i3;
            }
            int M2 = gl.M(6.0f) + yc2Var.N9;
            if (z77.a4(z77Var.k) && !z77Var.m4()) {
                M2 -= gl.M(3.0f);
            } else if (z77Var.O3()) {
                M2 += gl.M(20.5f);
            }
            int extraTimeX = yc2Var.getExtraTimeX() + M2;
            if (!yc2Var.y2() && l99Var.r + extraTimeX >= yc2Var.b7) {
                l99Var.n = gl.M(12.0f) + l99Var.n;
                l99Var.k -= gl.M(12.0f);
            }
            yc2Var.v0 += l99Var.n;
        }
    }
}
