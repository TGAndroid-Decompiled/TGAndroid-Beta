package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class ob2 {
    public final ec2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public ob2(ec2 ec2Var) {
        this.a = ec2Var;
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
        ec2 ec2Var = this.a;
        lc2 lc2Var = ec2Var.vb;
        int currentBackgroundRight = ec2Var.getCurrentBackgroundRight() - ec2Var.getCurrentBackgroundLeft();
        if (ec2Var.G) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int M3 = gl.M(f3) + currentBackgroundRight;
        if (ec2Var.R1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M4 = M3 - gl.M(i2 + 128);
        if (ec2Var.J4 == null) {
            nb2 nb2Var = new nb2(this, ec2Var, ec2Var.E4);
            ec2Var.J4 = nb2Var;
            y57 y57Var = ec2Var.Q5;
            TLRPC.Message message = y57Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && l5c.n(y57Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            nb2Var.v(z2, false);
            ec2Var.J4.t(l5c.m(ec2Var.Q5), false);
            ec2Var.J4.u(l5c.x(ec2Var.Q5), false);
        }
        if (ec2Var.R8 != 0) {
            this.b = gl.S1(ck9.w(21.0f, i, M4), ec2Var.d9, 1.0f - ec2Var.getVideoTranscriptionProgress());
            S1 = gl.S1(gl.M(3.0f) + ec2Var.H4, ec2Var.e9 - gl.M(40.0f), 1.0f - ec2Var.getVideoTranscriptionProgress());
            this.c = S1;
        } else {
            float w = ck9.w(21.0f, i, M4);
            y57 y57Var2 = ec2Var.Q5;
            if (y57Var2 != null && y57Var2.O3()) {
                M = (gl.M(28.0f) * f2) + (ec2Var.getCurrentBackgroundLeft() - gl.M(40.0f));
            } else if (ec2Var.v2()) {
                M = Math.min(ec2Var.getPhotoImage().w() + gl.M(8.0f), ec2Var.getCompactRight() - gl.M(32.0f));
            } else {
                M = (gl.M(8.0f) + ec2Var.getCurrentBackgroundRight()) - (gl.M(40.0f) * f2);
            }
            this.b = gl.S1(w, M, 1.0f - ec2Var.getVideoTranscriptionProgress());
            float f7 = ec2Var.e7 + lc2Var.j0;
            if (ec2Var.K) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M5 = f7 - gl.M(28 - i3);
            f79 f79Var = ec2Var.O;
            if (!f79Var.p) {
                M5 -= f79Var.i(lc2Var.L1);
            }
            float S12 = gl.S1(M5, (ec2Var.getMediaOffsetY() + (gl.M(44.0f) + ec2Var.hb)) - gl.M(1.7f), ec2Var.getVideoTranscriptionProgress()) + gl.M(1.7f);
            float M6 = gl.M(3.0f) + ec2Var.H4;
            float M7 = S12 - gl.M(12.0f);
            if (ec2Var.Q5.O3()) {
                M2 = 0.0f;
            } else {
                M2 = gl.M(28.0f) * f2;
            }
            S1 = gl.S1(M6, M7 - M2, 1.0f - ec2Var.getVideoTranscriptionProgress());
            this.c = S1;
        }
        nb2 nb2Var2 = ec2Var.J4;
        int i6 = (int) this.b;
        int i7 = (int) S1;
        int V1 = gl.V1(1.0f - ec2Var.getVideoTranscriptionProgress(), gl.M(30.0f), gl.M(32.0f));
        int V12 = gl.V1(1.0f - ec2Var.getVideoTranscriptionProgress(), gl.M(24.0f), gl.M(32.0f));
        int V13 = gl.V1(1.0f - ec2Var.getVideoTranscriptionProgress(), gl.M(8.0f), gl.M(16.0f));
        Rect rect = nb2Var2.u;
        if (V1 == rect.width() && V12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f8 = V1 / 2.0f;
            float f9 = V13;
            float f10 = V12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            nb2Var2.G = (float) ((Math.atan((f8 - f9) / f10) * 180.0d) / 3.141592653589793d);
            nb2Var2.H = (float) ((Math.atan(f8 / (f10 - f9)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + V1, i7 + V12);
        int min = Math.min(Math.min(V1, V12) / 2, V13);
        nb2Var2.E = min;
        nb2Var2.F = min << 1;
        nb2 nb2Var3 = ec2Var.J4;
        if (ec2Var.v2()) {
            i4 = pqb.Ta;
        } else {
            i4 = pqb.Zc;
        }
        int v0 = pqb.v0(i4, ec2Var.dc);
        if (ec2Var.Q5.O3()) {
            i5 = pqb.Jc;
        } else {
            i5 = pqb.tk;
        }
        int v02 = pqb.v0(i5, ec2Var.dc);
        if (ec2Var.M1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = ec2Var.getVideoTranscriptionProgress();
        }
        int f11 = en2.f(videoTranscriptionProgress, v0, v02);
        pqb.v0(pqb.y6, ec2Var.dc);
        ec2Var.Q5.N3();
        if (ec2Var.M1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - ec2Var.getVideoTranscriptionProgress();
        }
        j49 j49Var = nb2Var3.p;
        j49 j49Var2 = nb2Var3.n;
        if (nb2Var3.b != f11) {
            z = true;
        } else {
            z = false;
        }
        nb2Var3.b = f11;
        nb2Var3.c = f11;
        int o = en2.o(f11, (int) (Color.alpha(f11) * 0.156f));
        nb2Var3.a = o;
        nb2Var3.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f11);
        if (pqb.I.o()) {
            f6 = 0.3f;
        } else {
            f6 = 0.2f;
        }
        nb2Var3.d = pqb.v(o, en2.o(f11, (int) (alpha * f6)));
        Paint paint2 = nb2Var3.f;
        if (paint2 == null) {
            paint2 = new Paint();
            nb2Var3.f = paint2;
        }
        paint2.setColor(nb2Var3.a);
        nb2Var3.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || nb2Var3.q == null) {
            int M8 = gl.M(f4);
            int i8 = nb2Var3.d;
            hf0 i0 = pqb.i0(M8, M8, M8, M8, 0, i8, i8);
            nb2Var3.q = i0;
            i0.setCallback(nb2Var3.r);
        }
        if (z) {
            j49Var2.a0 = true;
            j49Var2.L(nb2Var3.c, "Artboard Outlines");
            j49Var2.j();
            j49Var2.E(true);
            j49Var2.Q(0L);
            int alpha2 = Color.alpha(f11);
            nb2Var3.m = alpha2;
            j49Var2.setAlpha(alpha2);
            j49Var.a0 = true;
            j49Var.L(nb2Var3.c, "Artboard Outlines");
            j49Var.j();
            j49Var.E(true);
            j49Var.Q(0L);
            int alpha3 = Color.alpha(f11);
            nb2Var3.o = alpha3;
            j49Var.setAlpha(alpha3);
        }
        if (nb2Var3.g == null) {
            Paint paint3 = new Paint(1);
            nb2Var3.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            nb2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        nb2Var3.g.setColor(f11);
        ec2Var.J4.f(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = gl.M(44.0f);
        ec2 ec2Var = this.a;
        canvas.translate(i, ec2Var.getMediaOffsetY() + M + ec2Var.hb + f);
        ec2Var.L4.draw(canvas);
        canvas.restore();
        y57 y57Var = ec2Var.Q5;
        if (y57Var.D != 0 && y57Var.k.media_unread) {
            Paint paint = pqb.S1;
            if (y57Var.O3()) {
                i2 = pqb.tc;
            } else {
                i2 = pqb.re;
            }
            paint.setColor(pqb.v0(i2, ec2Var.dc));
            canvas.drawCircle(gl.M(6.0f) + i + ec2Var.N4, ec2Var.getMediaOffsetY() + gl.M(51.0f) + ec2Var.hb, gl.M(3.0f), pqb.S1);
        }
    }

    public final void d(y57 y57Var, boolean z) {
        boolean z2;
        boolean z3;
        q57 q57Var;
        int M;
        t57 t57Var;
        ec2 ec2Var = this.a;
        f79 f79Var = ec2Var.O;
        int i = 0;
        if (!ec2Var.u6 && y57Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        ec2Var.F9 = z2;
        if ((ec2Var.h6 && !y57Var.O3() && (y57Var.P1() < 0 || y57Var.P1() == 2666000)) || (((y57Var.o3() && y57Var.z4()) || (y57Var.y3() && y57Var.k.fwd_from.from_id == null)) && ((q57Var = ec2Var.M) == null || (q57Var.l & 4) != 0))) {
            z3 = true;
        } else {
            z3 = false;
        }
        ec2Var.v9 = z3;
        if (gl.P1()) {
            int Q0 = gl.Q0();
            if (ec2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = Q0 - gl.M(i + 50);
            ec2Var.b7 = Math.min(gl.M(270.0f), M);
        } else {
            int parentWidth = ec2Var.getParentWidth();
            if (ec2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - gl.M(i + 50);
            ec2Var.b7 = Math.min(gl.M(270.0f), M);
        }
        if (ec2Var.M != null) {
            ec2Var.b7 = M;
        }
        int w0 = ec2Var.w0(M, y57Var);
        ec2Var.setMessageObjectInternal(y57Var);
        ec2Var.v0 = gl.M(82.0f) + ec2Var.hb;
        if (gl.M(76.0f) + w0 >= (ec2Var.b7 - ec2Var.N9) - gl.M(12.0f)) {
            ec2Var.v0 = gl.M(14.0f) + ec2Var.v0;
        }
        if (ec2Var.M != null && (t57Var = ec2Var.L) != null && t57Var.d.size() > 1) {
            if ((ec2Var.M.l & 4) == 0) {
                ec2Var.v0 -= gl.M(6.0f);
                ec2Var.X1 -= gl.M(6.0f);
            }
            if ((ec2Var.M.l & 8) == 0) {
                ec2Var.v0 -= gl.M(6.0f);
            }
        }
        if (ec2Var.J) {
            ec2Var.hb -= gl.M(1.0f);
        }
        f79Var.getClass();
        f79Var.o(M - gl.M(24.0f), 3);
        if (!f79Var.p) {
            f79Var.n = gl.M(12.0f) + f79Var.m;
            ec2Var.Z2(y57Var);
            int i2 = f79Var.o;
            if (i2 > ec2Var.b7) {
                ec2Var.b7 = i2;
            }
            if (gl.M(24.0f) + f79Var.r + ec2Var.N9 > ec2Var.b7) {
                f79Var.n = gl.M(12.0f) + f79Var.n;
                f79Var.k -= gl.M(12.0f);
            }
            if (!y57Var.G0 && y57Var.z != null) {
                f79Var.k = gl.M(14.0f) + f79Var.k;
            }
            ec2Var.v0 += f79Var.n;
        }
    }

    public final void e(y57 y57Var, boolean z) {
        int min;
        float f;
        ec2 ec2Var = this.a;
        f79 f79Var = ec2Var.O;
        boolean z2 = true;
        ec2Var.F9 = !ec2Var.u6;
        int i = 0;
        if ((!ec2Var.h6 || y57Var.O3() || (y57Var.P1() >= 0 && y57Var.P1() != 2666000)) && ((!y57Var.o3() || !y57Var.z4()) && ((!y57Var.y3() || y57Var.k.fwd_from.from_id != null) && (!ec2Var.Y6 || y57Var.O3() || (!ec2Var.l6 && (!ec2Var.m6 || !ec2Var.W6)))))) {
            z2 = false;
        }
        ec2Var.v9 = z2;
        if (gl.P1()) {
            int Q0 = gl.Q0();
            if (ec2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(Q0 - gl.M(i + 50), gl.M(270.0f));
            ec2Var.b7 = min;
        } else {
            int parentWidth = ec2Var.getParentWidth();
            if (ec2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - gl.M(i + 50), gl.M(270.0f));
            ec2Var.b7 = min;
        }
        ec2Var.w0(min, y57Var);
        ec2Var.setMessageObjectInternal(y57Var);
        int M = gl.M(70.0f);
        int i2 = ec2Var.hb;
        ec2Var.v0 = M + i2;
        if (ec2Var.J) {
            ec2Var.hb = i2 - gl.M(1.0f);
        }
        f79Var.getClass();
        if (y57Var.O3()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        f79Var.o(min - gl.M(f), 3);
        if (!f79Var.p) {
            f79Var.n = f79Var.m;
            if (TextUtils.isEmpty(y57Var.z)) {
                f79Var.n = gl.M(12.0f) + f79Var.n;
            } else {
                f79Var.n = gl.M(8.0f) + f79Var.n;
            }
            int i3 = f79Var.o;
            if (i3 > ec2Var.b7) {
                ec2Var.b7 = i3;
            }
            int M2 = gl.M(6.0f) + ec2Var.N9;
            if (y57.a4(y57Var.k) && !y57Var.m4()) {
                M2 -= gl.M(3.0f);
            } else if (y57Var.O3()) {
                M2 += gl.M(20.5f);
            }
            int extraTimeX = ec2Var.getExtraTimeX() + M2;
            if (!ec2Var.y2() && f79Var.r + extraTimeX >= ec2Var.b7) {
                f79Var.n = gl.M(12.0f) + f79Var.n;
                f79Var.k -= gl.M(12.0f);
            }
            ec2Var.v0 += f79Var.n;
        }
    }
}
