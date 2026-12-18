package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class ke2 {
    public final bf2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public ke2(bf2 bf2Var) {
        this.a = bf2Var;
    }

    public final void a(android.graphics.Canvas r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke2.a(android.graphics.Canvas, float, float):void");
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float f3;
        int i2;
        float M;
        int i3;
        float M2;
        float U1;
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
        bf2 bf2Var = this.a;
        if2 if2Var = bf2Var.Hb;
        int g2 = bf2Var.g2(i);
        int currentBackgroundRight = bf2Var.getCurrentBackgroundRight() - bf2Var.getCurrentBackgroundLeft();
        if (bf2Var.I) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int min = Math.min(g2, cm.M(f3) + currentBackgroundRight);
        if (bf2Var.U1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M3 = min - cm.M(i2 + 128);
        if (bf2Var.P4 == null) {
            je2 je2Var = new je2(this, bf2Var, bf2Var.K4);
            bf2Var.P4 = je2Var;
            ug7 ug7Var = bf2Var.W5;
            TLRPC.Message message = ug7Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && nlc.p(ug7Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            je2Var.y(z2, false);
            bf2Var.P4.w(nlc.o(bf2Var.W5), false);
            bf2Var.P4.x(nlc.A(bf2Var.W5), false);
        }
        if (bf2Var.Z8 != 0) {
            this.b = cm.U1(le9.w(21.0f, i, M3), bf2Var.l9, 1.0f - bf2Var.getVideoTranscriptionProgress());
            U1 = cm.U1(cm.M(3.0f) + bf2Var.N4, bf2Var.m9 - cm.M(40.0f), 1.0f - bf2Var.getVideoTranscriptionProgress());
            this.c = U1;
        } else {
            float w = le9.w(21.0f, i, M3);
            ug7 ug7Var2 = bf2Var.W5;
            if (ug7Var2 != null && ug7Var2.T3()) {
                M = (cm.M(28.0f) * f2) + (bf2Var.getCurrentBackgroundLeft() - cm.M(40.0f));
            } else if (bf2Var.w2()) {
                M = Math.min(bf2Var.getPhotoImage().v() + cm.M(8.0f), bf2Var.getCompactRight() - cm.M(32.0f));
            } else {
                M = (cm.M(8.0f) + bf2Var.getCurrentBackgroundRight()) - (cm.M(40.0f) * f2);
            }
            this.b = cm.U1(w, M, 1.0f - bf2Var.getVideoTranscriptionProgress());
            float f7 = bf2Var.m7 + if2Var.j0;
            if (bf2Var.M) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M4 = f7 - cm.M(28 - i3);
            wk9 wk9Var = bf2Var.R;
            if (!wk9Var.p) {
                M4 -= wk9Var.i(if2Var.L1);
            }
            float U12 = cm.U1(M4, (bf2Var.getMediaOffsetY() + (cm.M(44.0f) + bf2Var.tb)) - cm.M(1.7f), bf2Var.getVideoTranscriptionProgress()) + cm.M(1.7f);
            float M5 = cm.M(3.0f) + bf2Var.N4;
            float M6 = U12 - cm.M(12.0f);
            if (bf2Var.W5.T3()) {
                M2 = 0.0f;
            } else {
                M2 = cm.M(28.0f) * f2;
            }
            U1 = cm.U1(M5, M6 - M2, 1.0f - bf2Var.getVideoTranscriptionProgress());
            this.c = U1;
        }
        je2 je2Var2 = bf2Var.P4;
        int i6 = (int) this.b;
        int i7 = (int) U1;
        int X1 = cm.X1(1.0f - bf2Var.getVideoTranscriptionProgress(), cm.M(30.0f), cm.M(32.0f));
        int X12 = cm.X1(1.0f - bf2Var.getVideoTranscriptionProgress(), cm.M(24.0f), cm.M(32.0f));
        int X13 = cm.X1(1.0f - bf2Var.getVideoTranscriptionProgress(), cm.M(8.0f), cm.M(16.0f));
        Rect rect = je2Var2.u;
        if (X1 == rect.width() && X12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f8 = X1 / 2.0f;
            float f9 = X13;
            float f10 = X12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            je2Var2.G = (float) ((Math.atan((f8 - f9) / f10) * 180.0d) / 3.141592653589793d);
            je2Var2.H = (float) ((Math.atan(f8 / (f10 - f9)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + X1, i7 + X12);
        int min2 = Math.min(Math.min(X1, X12) / 2, X13);
        je2Var2.E = min2;
        je2Var2.F = min2 << 1;
        je2 je2Var3 = bf2Var.P4;
        if (bf2Var.w2()) {
            i4 = j6c.Na;
        } else {
            i4 = j6c.Tc;
        }
        int u0 = j6c.u0(i4, bf2Var.pc);
        if (bf2Var.W5.T3()) {
            i5 = j6c.Dc;
        } else {
            i5 = j6c.lk;
        }
        int u02 = j6c.u0(i5, bf2Var.pc);
        if (bf2Var.P1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = bf2Var.getVideoTranscriptionProgress();
        }
        int f11 = lq2.f(videoTranscriptionProgress, u0, u02);
        j6c.u0(j6c.s6, bf2Var.pc);
        bf2Var.W5.S3();
        if (bf2Var.P1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - bf2Var.getVideoTranscriptionProgress();
        }
        bi9 bi9Var = je2Var3.p;
        bi9 bi9Var2 = je2Var3.n;
        if (je2Var3.b != f11) {
            z = true;
        } else {
            z = false;
        }
        je2Var3.b = f11;
        je2Var3.c = f11;
        int o = lq2.o(f11, (int) (Color.alpha(f11) * 0.156f));
        je2Var3.a = o;
        je2Var3.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f11);
        if (j6c.I.o()) {
            f6 = 0.3f;
        } else {
            f6 = 0.2f;
        }
        je2Var3.d = j6c.s(o, lq2.o(f11, (int) (alpha * f6)));
        Paint paint2 = je2Var3.f;
        if (paint2 == null) {
            paint2 = new Paint();
            je2Var3.f = paint2;
        }
        paint2.setColor(je2Var3.a);
        je2Var3.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || je2Var3.q == null) {
            int M7 = cm.M(f4);
            int i8 = je2Var3.d;
            w2a g0 = j6c.g0(M7, M7, M7, M7, 0, i8, i8);
            je2Var3.q = g0;
            g0.setCallback(je2Var3.r);
        }
        if (z) {
            bi9Var2.d0 = true;
            bi9Var2.M(je2Var3.c, "Artboard Outlines");
            bi9Var2.j();
            bi9Var2.F(true);
            bi9Var2.R(0L);
            int alpha2 = Color.alpha(f11);
            je2Var3.m = alpha2;
            bi9Var2.setAlpha(alpha2);
            bi9Var.d0 = true;
            bi9Var.M(je2Var3.c, "Artboard Outlines");
            bi9Var.j();
            bi9Var.F(true);
            bi9Var.R(0L);
            int alpha3 = Color.alpha(f11);
            je2Var3.o = alpha3;
            bi9Var.setAlpha(alpha3);
        }
        if (je2Var3.g == null) {
            Paint paint3 = new Paint(1);
            je2Var3.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            je2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        je2Var3.g.setColor(f11);
        bf2Var.P4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = cm.M(44.0f);
        bf2 bf2Var = this.a;
        canvas.translate(i, bf2Var.getMediaOffsetY() + M + bf2Var.tb + f);
        bf2Var.R4.draw(canvas);
        canvas.restore();
        ug7 ug7Var = bf2Var.W5;
        if (ug7Var.D != 0 && ug7Var.k.media_unread) {
            Paint paint = j6c.Q1;
            if (ug7Var.T3()) {
                i2 = j6c.nc;
            } else {
                i2 = j6c.le;
            }
            paint.setColor(j6c.u0(i2, bf2Var.pc));
            canvas.drawCircle(cm.M(6.0f) + i + bf2Var.T4, bf2Var.getMediaOffsetY() + cm.M(51.0f) + bf2Var.tb, cm.M(3.0f), j6c.Q1);
        }
    }

    public final void d(ug7 ug7Var, boolean z) {
        boolean z2;
        boolean z3;
        mg7 mg7Var;
        int M;
        pg7 pg7Var;
        bf2 bf2Var = this.a;
        wk9 wk9Var = bf2Var.R;
        int i = 0;
        if (!bf2Var.A6 && ug7Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        bf2Var.N9 = z2;
        if ((bf2Var.n6 && !ug7Var.T3() && (ug7Var.S1() < 0 || ug7Var.S1() == 2666000)) || (((ug7Var.t3() && ug7Var.E4()) || (ug7Var.D3() && ug7Var.k.fwd_from.from_id == null)) && ((mg7Var = bf2Var.O) == null || (mg7Var.l & 4) != 0))) {
            z3 = true;
        } else {
            z3 = false;
        }
        bf2Var.D9 = z3;
        if (cm.R1()) {
            int R0 = cm.R0();
            if (bf2Var.f7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = R0 - cm.M(i + 50);
            bf2Var.j7 = Math.min(cm.M(270.0f), M);
        } else {
            int parentWidth = bf2Var.getParentWidth();
            if (bf2Var.f7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - cm.M(i + 50);
            bf2Var.j7 = Math.min(cm.M(270.0f), M);
        }
        if (bf2Var.O != null) {
            bf2Var.j7 = M;
        }
        int u0 = bf2Var.u0(M, ug7Var);
        bf2Var.setMessageObjectInternal(ug7Var);
        bf2Var.y0 = cm.M(82.0f) + bf2Var.tb;
        if (cm.M(76.0f) + u0 >= (bf2Var.j7 - bf2Var.V9) - cm.M(12.0f)) {
            bf2Var.y0 = cm.M(14.0f) + bf2Var.y0;
        }
        if (bf2Var.O != null && (pg7Var = bf2Var.N) != null && pg7Var.d.size() > 1) {
            if ((bf2Var.O.l & 4) == 0) {
                bf2Var.y0 -= cm.M(6.0f);
                bf2Var.a2 -= cm.M(6.0f);
            }
            if ((bf2Var.O.l & 8) == 0) {
                bf2Var.y0 -= cm.M(6.0f);
            }
        }
        if (bf2Var.L) {
            bf2Var.tb -= cm.M(1.0f);
        }
        wk9Var.getClass();
        wk9Var.o(M - cm.M(24.0f), 3);
        if (!wk9Var.p) {
            wk9Var.n = cm.M(12.0f) + wk9Var.m;
            bf2Var.c3(ug7Var);
            int i2 = wk9Var.o;
            if (i2 > bf2Var.j7) {
                bf2Var.j7 = i2;
            }
            if (cm.M(24.0f) + wk9Var.r + bf2Var.V9 > bf2Var.j7) {
                wk9Var.n = cm.M(12.0f) + wk9Var.n;
                wk9Var.k -= cm.M(12.0f);
            }
            if (!ug7Var.G0 && ug7Var.z != null) {
                wk9Var.k = cm.M(14.0f) + wk9Var.k;
            }
            bf2Var.y0 += wk9Var.n;
        }
    }

    public final void e(ug7 ug7Var, boolean z) {
        int min;
        float f;
        bf2 bf2Var = this.a;
        wk9 wk9Var = bf2Var.R;
        boolean z2 = true;
        bf2Var.N9 = !bf2Var.A6;
        int i = 0;
        if ((!bf2Var.n6 || ug7Var.T3() || (ug7Var.S1() >= 0 && ug7Var.S1() != 2666000)) && ((!ug7Var.t3() || !ug7Var.E4()) && ((!ug7Var.D3() || ug7Var.k.fwd_from.from_id != null) && (!bf2Var.g7 || ug7Var.T3() || (!bf2Var.r6 && (!bf2Var.s6 || !bf2Var.e7)))))) {
            z2 = false;
        }
        bf2Var.D9 = z2;
        if (cm.R1()) {
            int R0 = cm.R0();
            if (bf2Var.f7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(R0 - cm.M(i + 50), cm.M(270.0f));
            bf2Var.j7 = min;
        } else {
            int parentWidth = bf2Var.getParentWidth();
            if (bf2Var.f7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - cm.M(i + 50), cm.M(270.0f));
            bf2Var.j7 = min;
        }
        bf2Var.u0(min, ug7Var);
        bf2Var.setMessageObjectInternal(ug7Var);
        int M = cm.M(70.0f);
        int i2 = bf2Var.tb;
        bf2Var.y0 = M + i2;
        if (bf2Var.L) {
            bf2Var.tb = i2 - cm.M(1.0f);
        }
        wk9Var.getClass();
        if (ug7Var.T3()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        wk9Var.o(min - cm.M(f), 3);
        if (!wk9Var.p) {
            wk9Var.n = wk9Var.m;
            if (TextUtils.isEmpty(ug7Var.z)) {
                wk9Var.n = cm.M(12.0f) + wk9Var.n;
            } else {
                wk9Var.n = cm.M(8.0f) + wk9Var.n;
            }
            int i3 = wk9Var.o;
            if (i3 > bf2Var.j7) {
                bf2Var.j7 = i3;
            }
            int M2 = cm.M(6.0f) + bf2Var.V9;
            if (ug7.f4(ug7Var.k) && !ug7Var.r4()) {
                M2 -= cm.M(3.0f);
            } else if (ug7Var.T3()) {
                M2 += cm.M(20.5f);
            }
            int extraTimeX = bf2Var.getExtraTimeX() + M2;
            if (!bf2Var.z2() && wk9Var.r + extraTimeX >= bf2Var.j7) {
                wk9Var.n = cm.M(12.0f) + wk9Var.n;
                wk9Var.k -= cm.M(12.0f);
            }
            bf2Var.y0 += wk9Var.n;
        }
    }
}
