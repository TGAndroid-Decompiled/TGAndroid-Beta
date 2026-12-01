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
            a87 a87Var = yc2Var.Q5;
            TLRPC.Message message = a87Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && x7c.p(a87Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            hc2Var.y(z2, false);
            yc2Var.J4.w(x7c.o(yc2Var.Q5), false);
            yc2Var.J4.x(x7c.A(yc2Var.Q5), false);
        }
        if (yc2Var.R8 != 0) {
            this.b = gl.S1(mm9.v(21.0f, i, M4), yc2Var.d9, 1.0f - yc2Var.getVideoTranscriptionProgress());
            S1 = gl.S1(gl.M(3.0f) + yc2Var.H4, yc2Var.e9 - gl.M(40.0f), 1.0f - yc2Var.getVideoTranscriptionProgress());
            this.c = S1;
        } else {
            float v = mm9.v(21.0f, i, M4);
            a87 a87Var2 = yc2Var.Q5;
            if (a87Var2 != null && a87Var2.O3()) {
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
            n99 n99Var = yc2Var.O;
            if (!n99Var.p) {
                M5 -= n99Var.i(fd2Var.L1);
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
            i4 = ctb.Ta;
        } else {
            i4 = ctb.Zc;
        }
        int v0 = ctb.v0(i4, yc2Var.dc);
        if (yc2Var.Q5.O3()) {
            i5 = ctb.Jc;
        } else {
            i5 = ctb.tk;
        }
        int v02 = ctb.v0(i5, yc2Var.dc);
        if (yc2Var.M1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = yc2Var.getVideoTranscriptionProgress();
        }
        int f11 = yn2.f(videoTranscriptionProgress, v0, v02);
        ctb.v0(ctb.y6, yc2Var.dc);
        yc2Var.Q5.N3();
        if (yc2Var.M1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - yc2Var.getVideoTranscriptionProgress();
        }
        r69 r69Var = hc2Var3.p;
        r69 r69Var2 = hc2Var3.n;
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
        if (ctb.I.o()) {
            f6 = 0.3f;
        } else {
            f6 = 0.2f;
        }
        hc2Var3.d = ctb.v(o, yn2.o(f11, (int) (alpha * f6)));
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
            rf0 i0 = ctb.i0(M8, M8, M8, M8, 0, i8, i8);
            hc2Var3.q = i0;
            i0.setCallback(hc2Var3.r);
        }
        if (z) {
            r69Var2.a0 = true;
            r69Var2.L(hc2Var3.c, "Artboard Outlines");
            r69Var2.j();
            r69Var2.E(true);
            r69Var2.Q(0L);
            int alpha2 = Color.alpha(f11);
            hc2Var3.m = alpha2;
            r69Var2.setAlpha(alpha2);
            r69Var.a0 = true;
            r69Var.L(hc2Var3.c, "Artboard Outlines");
            r69Var.j();
            r69Var.E(true);
            r69Var.Q(0L);
            int alpha3 = Color.alpha(f11);
            hc2Var3.o = alpha3;
            r69Var.setAlpha(alpha3);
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
        a87 a87Var = yc2Var.Q5;
        if (a87Var.D != 0 && a87Var.k.media_unread) {
            Paint paint = ctb.S1;
            if (a87Var.O3()) {
                i2 = ctb.tc;
            } else {
                i2 = ctb.re;
            }
            paint.setColor(ctb.v0(i2, yc2Var.dc));
            canvas.drawCircle(gl.M(6.0f) + i + yc2Var.N4, yc2Var.getMediaOffsetY() + gl.M(51.0f) + yc2Var.hb, gl.M(3.0f), ctb.S1);
        }
    }

    public final void d(a87 a87Var, boolean z) {
        boolean z2;
        boolean z3;
        s77 s77Var;
        int M;
        v77 v77Var;
        yc2 yc2Var = this.a;
        n99 n99Var = yc2Var.O;
        int i = 0;
        if (!yc2Var.u6 && a87Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        yc2Var.F9 = z2;
        if ((yc2Var.h6 && !a87Var.O3() && (a87Var.P1() < 0 || a87Var.P1() == 2666000)) || (((a87Var.o3() && a87Var.z4()) || (a87Var.y3() && a87Var.k.fwd_from.from_id == null)) && ((s77Var = yc2Var.M) == null || (s77Var.l & 4) != 0))) {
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
        int v0 = yc2Var.v0(M, a87Var);
        yc2Var.setMessageObjectInternal(a87Var);
        yc2Var.v0 = gl.M(82.0f) + yc2Var.hb;
        if (gl.M(76.0f) + v0 >= (yc2Var.b7 - yc2Var.N9) - gl.M(12.0f)) {
            yc2Var.v0 = gl.M(14.0f) + yc2Var.v0;
        }
        if (yc2Var.M != null && (v77Var = yc2Var.L) != null && v77Var.d.size() > 1) {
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
        n99Var.getClass();
        n99Var.o(M - gl.M(24.0f), 3);
        if (!n99Var.p) {
            n99Var.n = gl.M(12.0f) + n99Var.m;
            yc2Var.Z2(a87Var);
            int i2 = n99Var.o;
            if (i2 > yc2Var.b7) {
                yc2Var.b7 = i2;
            }
            if (gl.M(24.0f) + n99Var.r + yc2Var.N9 > yc2Var.b7) {
                n99Var.n = gl.M(12.0f) + n99Var.n;
                n99Var.k -= gl.M(12.0f);
            }
            if (!a87Var.G0 && a87Var.z != null) {
                n99Var.k = gl.M(14.0f) + n99Var.k;
            }
            yc2Var.v0 += n99Var.n;
        }
    }

    public final void e(a87 a87Var, boolean z) {
        int min;
        float f;
        yc2 yc2Var = this.a;
        n99 n99Var = yc2Var.O;
        boolean z2 = true;
        yc2Var.F9 = !yc2Var.u6;
        int i = 0;
        if ((!yc2Var.h6 || a87Var.O3() || (a87Var.P1() >= 0 && a87Var.P1() != 2666000)) && ((!a87Var.o3() || !a87Var.z4()) && ((!a87Var.y3() || a87Var.k.fwd_from.from_id != null) && (!yc2Var.Y6 || a87Var.O3() || (!yc2Var.l6 && (!yc2Var.m6 || !yc2Var.W6)))))) {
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
        yc2Var.v0(min, a87Var);
        yc2Var.setMessageObjectInternal(a87Var);
        int M = gl.M(70.0f);
        int i2 = yc2Var.hb;
        yc2Var.v0 = M + i2;
        if (yc2Var.J) {
            yc2Var.hb = i2 - gl.M(1.0f);
        }
        n99Var.getClass();
        if (a87Var.O3()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        n99Var.o(min - gl.M(f), 3);
        if (!n99Var.p) {
            n99Var.n = n99Var.m;
            if (TextUtils.isEmpty(a87Var.z)) {
                n99Var.n = gl.M(12.0f) + n99Var.n;
            } else {
                n99Var.n = gl.M(8.0f) + n99Var.n;
            }
            int i3 = n99Var.o;
            if (i3 > yc2Var.b7) {
                yc2Var.b7 = i3;
            }
            int M2 = gl.M(6.0f) + yc2Var.N9;
            if (a87.a4(a87Var.k) && !a87Var.m4()) {
                M2 -= gl.M(3.0f);
            } else if (a87Var.O3()) {
                M2 += gl.M(20.5f);
            }
            int extraTimeX = yc2Var.getExtraTimeX() + M2;
            if (!yc2Var.y2() && n99Var.r + extraTimeX >= yc2Var.b7) {
                n99Var.n = gl.M(12.0f) + n99Var.n;
                n99Var.k -= gl.M(12.0f);
            }
            yc2Var.v0 += n99Var.n;
        }
    }
}
