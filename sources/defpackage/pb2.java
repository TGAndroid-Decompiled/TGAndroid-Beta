package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class pb2 {
    public final fc2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public pb2(fc2 fc2Var) {
        this.a = fc2Var;
    }

    public final void a(android.graphics.Canvas r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb2.a(android.graphics.Canvas, float, float):void");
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
        fc2 fc2Var = this.a;
        mc2 mc2Var = fc2Var.vb;
        int currentBackgroundRight = fc2Var.getCurrentBackgroundRight() - fc2Var.getCurrentBackgroundLeft();
        if (fc2Var.G) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int M3 = hl.M(f3) + currentBackgroundRight;
        if (fc2Var.R1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M4 = M3 - hl.M(i2 + 128);
        if (fc2Var.J4 == null) {
            ob2 ob2Var = new ob2(this, fc2Var, fc2Var.E4);
            fc2Var.J4 = ob2Var;
            a77 a77Var = fc2Var.Q5;
            TLRPC.Message message = a77Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && s6c.p(a77Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            ob2Var.y(z2, false);
            fc2Var.J4.w(s6c.o(fc2Var.Q5), false);
            fc2Var.J4.x(s6c.A(fc2Var.Q5), false);
        }
        if (fc2Var.R8 != 0) {
            this.b = hl.S1(jl9.v(21.0f, i, M4), fc2Var.d9, 1.0f - fc2Var.getVideoTranscriptionProgress());
            S1 = hl.S1(hl.M(3.0f) + fc2Var.H4, fc2Var.e9 - hl.M(40.0f), 1.0f - fc2Var.getVideoTranscriptionProgress());
            this.c = S1;
        } else {
            float v = jl9.v(21.0f, i, M4);
            a77 a77Var2 = fc2Var.Q5;
            if (a77Var2 != null && a77Var2.O3()) {
                M = (hl.M(28.0f) * f2) + (fc2Var.getCurrentBackgroundLeft() - hl.M(40.0f));
            } else if (fc2Var.v2()) {
                M = Math.min(fc2Var.getPhotoImage().w() + hl.M(8.0f), fc2Var.getCompactRight() - hl.M(32.0f));
            } else {
                M = (hl.M(8.0f) + fc2Var.getCurrentBackgroundRight()) - (hl.M(40.0f) * f2);
            }
            this.b = hl.S1(v, M, 1.0f - fc2Var.getVideoTranscriptionProgress());
            float f7 = fc2Var.e7 + mc2Var.j0;
            if (fc2Var.K) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M5 = f7 - hl.M(28 - i3);
            l89 l89Var = fc2Var.O;
            if (!l89Var.p) {
                M5 -= l89Var.i(mc2Var.L1);
            }
            float S12 = hl.S1(M5, (fc2Var.getMediaOffsetY() + (hl.M(44.0f) + fc2Var.hb)) - hl.M(1.7f), fc2Var.getVideoTranscriptionProgress()) + hl.M(1.7f);
            float M6 = hl.M(3.0f) + fc2Var.H4;
            float M7 = S12 - hl.M(12.0f);
            if (fc2Var.Q5.O3()) {
                M2 = 0.0f;
            } else {
                M2 = hl.M(28.0f) * f2;
            }
            S1 = hl.S1(M6, M7 - M2, 1.0f - fc2Var.getVideoTranscriptionProgress());
            this.c = S1;
        }
        ob2 ob2Var2 = fc2Var.J4;
        int i6 = (int) this.b;
        int i7 = (int) S1;
        int V1 = hl.V1(1.0f - fc2Var.getVideoTranscriptionProgress(), hl.M(30.0f), hl.M(32.0f));
        int V12 = hl.V1(1.0f - fc2Var.getVideoTranscriptionProgress(), hl.M(24.0f), hl.M(32.0f));
        int V13 = hl.V1(1.0f - fc2Var.getVideoTranscriptionProgress(), hl.M(8.0f), hl.M(16.0f));
        Rect rect = ob2Var2.u;
        if (V1 == rect.width() && V12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f8 = V1 / 2.0f;
            float f9 = V13;
            float f10 = V12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            ob2Var2.G = (float) ((Math.atan((f8 - f9) / f10) * 180.0d) / 3.141592653589793d);
            ob2Var2.H = (float) ((Math.atan(f8 / (f10 - f9)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + V1, i7 + V12);
        int min = Math.min(Math.min(V1, V12) / 2, V13);
        ob2Var2.E = min;
        ob2Var2.F = min << 1;
        ob2 ob2Var3 = fc2Var.J4;
        if (fc2Var.v2()) {
            i4 = xrb.Ta;
        } else {
            i4 = xrb.Zc;
        }
        int v0 = xrb.v0(i4, fc2Var.dc);
        if (fc2Var.Q5.O3()) {
            i5 = xrb.Jc;
        } else {
            i5 = xrb.tk;
        }
        int v02 = xrb.v0(i5, fc2Var.dc);
        if (fc2Var.M1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = fc2Var.getVideoTranscriptionProgress();
        }
        int f11 = fn2.f(videoTranscriptionProgress, v0, v02);
        xrb.v0(xrb.y6, fc2Var.dc);
        fc2Var.Q5.N3();
        if (fc2Var.M1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - fc2Var.getVideoTranscriptionProgress();
        }
        p59 p59Var = ob2Var3.p;
        p59 p59Var2 = ob2Var3.n;
        if (ob2Var3.b != f11) {
            z = true;
        } else {
            z = false;
        }
        ob2Var3.b = f11;
        ob2Var3.c = f11;
        int o = fn2.o(f11, (int) (Color.alpha(f11) * 0.156f));
        ob2Var3.a = o;
        ob2Var3.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f11);
        if (xrb.I.o()) {
            f6 = 0.3f;
        } else {
            f6 = 0.2f;
        }
        ob2Var3.d = xrb.v(o, fn2.o(f11, (int) (alpha * f6)));
        Paint paint2 = ob2Var3.f;
        if (paint2 == null) {
            paint2 = new Paint();
            ob2Var3.f = paint2;
        }
        paint2.setColor(ob2Var3.a);
        ob2Var3.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || ob2Var3.q == null) {
            int M8 = hl.M(f4);
            int i8 = ob2Var3.d;
            hf0 i0 = xrb.i0(M8, M8, M8, M8, 0, i8, i8);
            ob2Var3.q = i0;
            i0.setCallback(ob2Var3.r);
        }
        if (z) {
            p59Var2.a0 = true;
            p59Var2.L(ob2Var3.c, "Artboard Outlines");
            p59Var2.j();
            p59Var2.E(true);
            p59Var2.Q(0L);
            int alpha2 = Color.alpha(f11);
            ob2Var3.m = alpha2;
            p59Var2.setAlpha(alpha2);
            p59Var.a0 = true;
            p59Var.L(ob2Var3.c, "Artboard Outlines");
            p59Var.j();
            p59Var.E(true);
            p59Var.Q(0L);
            int alpha3 = Color.alpha(f11);
            ob2Var3.o = alpha3;
            p59Var.setAlpha(alpha3);
        }
        if (ob2Var3.g == null) {
            Paint paint3 = new Paint(1);
            ob2Var3.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            ob2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        ob2Var3.g.setColor(f11);
        fc2Var.J4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = hl.M(44.0f);
        fc2 fc2Var = this.a;
        canvas.translate(i, fc2Var.getMediaOffsetY() + M + fc2Var.hb + f);
        fc2Var.L4.draw(canvas);
        canvas.restore();
        a77 a77Var = fc2Var.Q5;
        if (a77Var.D != 0 && a77Var.k.media_unread) {
            Paint paint = xrb.S1;
            if (a77Var.O3()) {
                i2 = xrb.tc;
            } else {
                i2 = xrb.re;
            }
            paint.setColor(xrb.v0(i2, fc2Var.dc));
            canvas.drawCircle(hl.M(6.0f) + i + fc2Var.N4, fc2Var.getMediaOffsetY() + hl.M(51.0f) + fc2Var.hb, hl.M(3.0f), xrb.S1);
        }
    }

    public final void d(a77 a77Var, boolean z) {
        boolean z2;
        boolean z3;
        s67 s67Var;
        int M;
        v67 v67Var;
        fc2 fc2Var = this.a;
        l89 l89Var = fc2Var.O;
        int i = 0;
        if (!fc2Var.u6 && a77Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        fc2Var.F9 = z2;
        if ((fc2Var.h6 && !a77Var.O3() && (a77Var.P1() < 0 || a77Var.P1() == 2666000)) || (((a77Var.o3() && a77Var.z4()) || (a77Var.y3() && a77Var.k.fwd_from.from_id == null)) && ((s67Var = fc2Var.M) == null || (s67Var.l & 4) != 0))) {
            z3 = true;
        } else {
            z3 = false;
        }
        fc2Var.v9 = z3;
        if (hl.P1()) {
            int Q0 = hl.Q0();
            if (fc2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = Q0 - hl.M(i + 50);
            fc2Var.b7 = Math.min(hl.M(270.0f), M);
        } else {
            int parentWidth = fc2Var.getParentWidth();
            if (fc2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - hl.M(i + 50);
            fc2Var.b7 = Math.min(hl.M(270.0f), M);
        }
        if (fc2Var.M != null) {
            fc2Var.b7 = M;
        }
        int w0 = fc2Var.w0(M, a77Var);
        fc2Var.setMessageObjectInternal(a77Var);
        fc2Var.v0 = hl.M(82.0f) + fc2Var.hb;
        if (hl.M(76.0f) + w0 >= (fc2Var.b7 - fc2Var.N9) - hl.M(12.0f)) {
            fc2Var.v0 = hl.M(14.0f) + fc2Var.v0;
        }
        if (fc2Var.M != null && (v67Var = fc2Var.L) != null && v67Var.d.size() > 1) {
            if ((fc2Var.M.l & 4) == 0) {
                fc2Var.v0 -= hl.M(6.0f);
                fc2Var.X1 -= hl.M(6.0f);
            }
            if ((fc2Var.M.l & 8) == 0) {
                fc2Var.v0 -= hl.M(6.0f);
            }
        }
        if (fc2Var.J) {
            fc2Var.hb -= hl.M(1.0f);
        }
        l89Var.getClass();
        l89Var.o(M - hl.M(24.0f), 3);
        if (!l89Var.p) {
            l89Var.n = hl.M(12.0f) + l89Var.m;
            fc2Var.Z2(a77Var);
            int i2 = l89Var.o;
            if (i2 > fc2Var.b7) {
                fc2Var.b7 = i2;
            }
            if (hl.M(24.0f) + l89Var.r + fc2Var.N9 > fc2Var.b7) {
                l89Var.n = hl.M(12.0f) + l89Var.n;
                l89Var.k -= hl.M(12.0f);
            }
            if (!a77Var.G0 && a77Var.z != null) {
                l89Var.k = hl.M(14.0f) + l89Var.k;
            }
            fc2Var.v0 += l89Var.n;
        }
    }

    public final void e(a77 a77Var, boolean z) {
        int min;
        float f;
        fc2 fc2Var = this.a;
        l89 l89Var = fc2Var.O;
        boolean z2 = true;
        fc2Var.F9 = !fc2Var.u6;
        int i = 0;
        if ((!fc2Var.h6 || a77Var.O3() || (a77Var.P1() >= 0 && a77Var.P1() != 2666000)) && ((!a77Var.o3() || !a77Var.z4()) && ((!a77Var.y3() || a77Var.k.fwd_from.from_id != null) && (!fc2Var.Y6 || a77Var.O3() || (!fc2Var.l6 && (!fc2Var.m6 || !fc2Var.W6)))))) {
            z2 = false;
        }
        fc2Var.v9 = z2;
        if (hl.P1()) {
            int Q0 = hl.Q0();
            if (fc2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(Q0 - hl.M(i + 50), hl.M(270.0f));
            fc2Var.b7 = min;
        } else {
            int parentWidth = fc2Var.getParentWidth();
            if (fc2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - hl.M(i + 50), hl.M(270.0f));
            fc2Var.b7 = min;
        }
        fc2Var.w0(min, a77Var);
        fc2Var.setMessageObjectInternal(a77Var);
        int M = hl.M(70.0f);
        int i2 = fc2Var.hb;
        fc2Var.v0 = M + i2;
        if (fc2Var.J) {
            fc2Var.hb = i2 - hl.M(1.0f);
        }
        l89Var.getClass();
        if (a77Var.O3()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        l89Var.o(min - hl.M(f), 3);
        if (!l89Var.p) {
            l89Var.n = l89Var.m;
            if (TextUtils.isEmpty(a77Var.z)) {
                l89Var.n = hl.M(12.0f) + l89Var.n;
            } else {
                l89Var.n = hl.M(8.0f) + l89Var.n;
            }
            int i3 = l89Var.o;
            if (i3 > fc2Var.b7) {
                fc2Var.b7 = i3;
            }
            int M2 = hl.M(6.0f) + fc2Var.N9;
            if (a77.a4(a77Var.k) && !a77Var.m4()) {
                M2 -= hl.M(3.0f);
            } else if (a77Var.O3()) {
                M2 += hl.M(20.5f);
            }
            int extraTimeX = fc2Var.getExtraTimeX() + M2;
            if (!fc2Var.y2() && l89Var.r + extraTimeX >= fc2Var.b7) {
                l89Var.n = hl.M(12.0f) + l89Var.n;
                l89Var.k -= hl.M(12.0f);
            }
            fc2Var.v0 += l89Var.n;
        }
    }
}
