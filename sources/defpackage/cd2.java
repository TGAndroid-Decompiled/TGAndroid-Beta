package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class cd2 {
    public final td2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public cd2(td2 td2Var) {
        this.a = td2Var;
    }

    public final void a(android.graphics.Canvas r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd2.a(android.graphics.Canvas, float, float):void");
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
        td2 td2Var = this.a;
        ae2 ae2Var = td2Var.xb;
        int currentBackgroundRight = td2Var.getCurrentBackgroundRight() - td2Var.getCurrentBackgroundLeft();
        if (td2Var.F) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int M3 = am.M(f3) + currentBackgroundRight;
        if (td2Var.Q1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M4 = M3 - am.M(i2 + 128);
        if (td2Var.L4 == null) {
            bd2 bd2Var = new bd2(this, td2Var, td2Var.G4);
            td2Var.L4 = bd2Var;
            ca7 ca7Var = td2Var.S5;
            TLRPC.Message message = ca7Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && abc.p(ca7Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            bd2Var.y(z2, false);
            td2Var.L4.w(abc.o(td2Var.S5), false);
            td2Var.L4.x(abc.A(td2Var.S5), false);
        }
        if (td2Var.T8 != 0) {
            this.b = am.U1(gp9.w(21.0f, i, M4), td2Var.f9, 1.0f - td2Var.getVideoTranscriptionProgress());
            U1 = am.U1(am.M(3.0f) + td2Var.J4, td2Var.g9 - am.M(40.0f), 1.0f - td2Var.getVideoTranscriptionProgress());
            this.c = U1;
        } else {
            float w = gp9.w(21.0f, i, M4);
            ca7 ca7Var2 = td2Var.S5;
            if (ca7Var2 != null && ca7Var2.P3()) {
                M = (am.M(28.0f) * f2) + (td2Var.getCurrentBackgroundLeft() - am.M(40.0f));
            } else if (td2Var.w2()) {
                M = Math.min(td2Var.getPhotoImage().w() + am.M(8.0f), td2Var.getCompactRight() - am.M(32.0f));
            } else {
                M = (am.M(8.0f) + td2Var.getCurrentBackgroundRight()) - (am.M(40.0f) * f2);
            }
            this.b = am.U1(w, M, 1.0f - td2Var.getVideoTranscriptionProgress());
            float f7 = td2Var.g7 + ae2Var.j0;
            if (td2Var.J) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M5 = f7 - am.M(28 - i3);
            tc9 tc9Var = td2Var.N;
            if (!tc9Var.p) {
                M5 -= tc9Var.i(ae2Var.L1);
            }
            float U12 = am.U1(M5, (td2Var.getMediaOffsetY() + (am.M(44.0f) + td2Var.jb)) - am.M(1.7f), td2Var.getVideoTranscriptionProgress()) + am.M(1.7f);
            float M6 = am.M(3.0f) + td2Var.J4;
            float M7 = U12 - am.M(12.0f);
            if (td2Var.S5.P3()) {
                M2 = 0.0f;
            } else {
                M2 = am.M(28.0f) * f2;
            }
            U1 = am.U1(M6, M7 - M2, 1.0f - td2Var.getVideoTranscriptionProgress());
            this.c = U1;
        }
        bd2 bd2Var2 = td2Var.L4;
        int i6 = (int) this.b;
        int i7 = (int) U1;
        int X1 = am.X1(1.0f - td2Var.getVideoTranscriptionProgress(), am.M(30.0f), am.M(32.0f));
        int X12 = am.X1(1.0f - td2Var.getVideoTranscriptionProgress(), am.M(24.0f), am.M(32.0f));
        int X13 = am.X1(1.0f - td2Var.getVideoTranscriptionProgress(), am.M(8.0f), am.M(16.0f));
        Rect rect = bd2Var2.u;
        if (X1 == rect.width() && X12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f8 = X1 / 2.0f;
            float f9 = X13;
            float f10 = X12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            bd2Var2.G = (float) ((Math.atan((f8 - f9) / f10) * 180.0d) / 3.141592653589793d);
            bd2Var2.H = (float) ((Math.atan(f8 / (f10 - f9)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + X1, i7 + X12);
        int min = Math.min(Math.min(X1, X12) / 2, X13);
        bd2Var2.E = min;
        bd2Var2.F = min << 1;
        bd2 bd2Var3 = td2Var.L4;
        if (td2Var.w2()) {
            i4 = jwb.Ta;
        } else {
            i4 = jwb.Zc;
        }
        int w0 = jwb.w0(i4, td2Var.fc);
        if (td2Var.S5.P3()) {
            i5 = jwb.Jc;
        } else {
            i5 = jwb.rk;
        }
        int w02 = jwb.w0(i5, td2Var.fc);
        if (td2Var.L1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = td2Var.getVideoTranscriptionProgress();
        }
        int f11 = vo2.f(videoTranscriptionProgress, w0, w02);
        jwb.w0(jwb.y6, td2Var.fc);
        td2Var.S5.O3();
        if (td2Var.L1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - td2Var.getVideoTranscriptionProgress();
        }
        z99 z99Var = bd2Var3.p;
        z99 z99Var2 = bd2Var3.n;
        if (bd2Var3.b != f11) {
            z = true;
        } else {
            z = false;
        }
        bd2Var3.b = f11;
        bd2Var3.c = f11;
        int o = vo2.o(f11, (int) (Color.alpha(f11) * 0.156f));
        bd2Var3.a = o;
        bd2Var3.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f11);
        if (jwb.I.o()) {
            f6 = 0.3f;
        } else {
            f6 = 0.2f;
        }
        bd2Var3.d = jwb.v(o, vo2.o(f11, (int) (alpha * f6)));
        Paint paint2 = bd2Var3.f;
        if (paint2 == null) {
            paint2 = new Paint();
            bd2Var3.f = paint2;
        }
        paint2.setColor(bd2Var3.a);
        bd2Var3.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || bd2Var3.q == null) {
            int M8 = am.M(f4);
            int i8 = bd2Var3.d;
            pg0 i0 = jwb.i0(M8, M8, M8, M8, 0, i8, i8);
            bd2Var3.q = i0;
            i0.setCallback(bd2Var3.r);
        }
        if (z) {
            z99Var2.a0 = true;
            z99Var2.M(bd2Var3.c, "Artboard Outlines");
            z99Var2.j();
            z99Var2.F(true);
            z99Var2.R(0L);
            int alpha2 = Color.alpha(f11);
            bd2Var3.m = alpha2;
            z99Var2.setAlpha(alpha2);
            z99Var.a0 = true;
            z99Var.M(bd2Var3.c, "Artboard Outlines");
            z99Var.j();
            z99Var.F(true);
            z99Var.R(0L);
            int alpha3 = Color.alpha(f11);
            bd2Var3.o = alpha3;
            z99Var.setAlpha(alpha3);
        }
        if (bd2Var3.g == null) {
            Paint paint3 = new Paint(1);
            bd2Var3.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            bd2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        bd2Var3.g.setColor(f11);
        td2Var.L4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = am.M(44.0f);
        td2 td2Var = this.a;
        canvas.translate(i, td2Var.getMediaOffsetY() + M + td2Var.jb + f);
        td2Var.N4.draw(canvas);
        canvas.restore();
        ca7 ca7Var = td2Var.S5;
        if (ca7Var.D != 0 && ca7Var.k.media_unread) {
            Paint paint = jwb.S1;
            if (ca7Var.P3()) {
                i2 = jwb.tc;
            } else {
                i2 = jwb.re;
            }
            paint.setColor(jwb.w0(i2, td2Var.fc));
            canvas.drawCircle(am.M(6.0f) + i + td2Var.P4, td2Var.getMediaOffsetY() + am.M(51.0f) + td2Var.jb, am.M(3.0f), jwb.S1);
        }
    }

    public final void d(ca7 ca7Var, boolean z) {
        boolean z2;
        boolean z3;
        u97 u97Var;
        int M;
        x97 x97Var;
        td2 td2Var = this.a;
        tc9 tc9Var = td2Var.N;
        int i = 0;
        if (!td2Var.w6 && ca7Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        td2Var.H9 = z2;
        if ((td2Var.j6 && !ca7Var.P3() && (ca7Var.Q1() < 0 || ca7Var.Q1() == 2666000)) || (((ca7Var.p3() && ca7Var.A4()) || (ca7Var.z3() && ca7Var.k.fwd_from.from_id == null)) && ((u97Var = td2Var.L) == null || (u97Var.l & 4) != 0))) {
            z3 = true;
        } else {
            z3 = false;
        }
        td2Var.x9 = z3;
        if (am.R1()) {
            int R0 = am.R0();
            if (td2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = R0 - am.M(i + 50);
            td2Var.d7 = Math.min(am.M(270.0f), M);
        } else {
            int parentWidth = td2Var.getParentWidth();
            if (td2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - am.M(i + 50);
            td2Var.d7 = Math.min(am.M(270.0f), M);
        }
        if (td2Var.L != null) {
            td2Var.d7 = M;
        }
        int w0 = td2Var.w0(M, ca7Var);
        td2Var.setMessageObjectInternal(ca7Var);
        td2Var.u0 = am.M(82.0f) + td2Var.jb;
        if (am.M(76.0f) + w0 >= (td2Var.d7 - td2Var.P9) - am.M(12.0f)) {
            td2Var.u0 = am.M(14.0f) + td2Var.u0;
        }
        if (td2Var.L != null && (x97Var = td2Var.K) != null && x97Var.d.size() > 1) {
            if ((td2Var.L.l & 4) == 0) {
                td2Var.u0 -= am.M(6.0f);
                td2Var.W1 -= am.M(6.0f);
            }
            if ((td2Var.L.l & 8) == 0) {
                td2Var.u0 -= am.M(6.0f);
            }
        }
        if (td2Var.I) {
            td2Var.jb -= am.M(1.0f);
        }
        tc9Var.getClass();
        tc9Var.o(M - am.M(24.0f), 3);
        if (!tc9Var.p) {
            tc9Var.n = am.M(12.0f) + tc9Var.m;
            td2Var.b3(ca7Var);
            int i2 = tc9Var.o;
            if (i2 > td2Var.d7) {
                td2Var.d7 = i2;
            }
            if (am.M(24.0f) + tc9Var.r + td2Var.P9 > td2Var.d7) {
                tc9Var.n = am.M(12.0f) + tc9Var.n;
                tc9Var.k -= am.M(12.0f);
            }
            if (!ca7Var.G0 && ca7Var.z != null) {
                tc9Var.k = am.M(14.0f) + tc9Var.k;
            }
            td2Var.u0 += tc9Var.n;
        }
    }

    public final void e(ca7 ca7Var, boolean z) {
        int min;
        float f;
        td2 td2Var = this.a;
        tc9 tc9Var = td2Var.N;
        boolean z2 = true;
        td2Var.H9 = !td2Var.w6;
        int i = 0;
        if ((!td2Var.j6 || ca7Var.P3() || (ca7Var.Q1() >= 0 && ca7Var.Q1() != 2666000)) && ((!ca7Var.p3() || !ca7Var.A4()) && ((!ca7Var.z3() || ca7Var.k.fwd_from.from_id != null) && (!td2Var.a7 || ca7Var.P3() || (!td2Var.n6 && (!td2Var.o6 || !td2Var.Y6)))))) {
            z2 = false;
        }
        td2Var.x9 = z2;
        if (am.R1()) {
            int R0 = am.R0();
            if (td2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(R0 - am.M(i + 50), am.M(270.0f));
            td2Var.d7 = min;
        } else {
            int parentWidth = td2Var.getParentWidth();
            if (td2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - am.M(i + 50), am.M(270.0f));
            td2Var.d7 = min;
        }
        td2Var.w0(min, ca7Var);
        td2Var.setMessageObjectInternal(ca7Var);
        int M = am.M(70.0f);
        int i2 = td2Var.jb;
        td2Var.u0 = M + i2;
        if (td2Var.I) {
            td2Var.jb = i2 - am.M(1.0f);
        }
        tc9Var.getClass();
        if (ca7Var.P3()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        tc9Var.o(min - am.M(f), 3);
        if (!tc9Var.p) {
            tc9Var.n = tc9Var.m;
            if (TextUtils.isEmpty(ca7Var.z)) {
                tc9Var.n = am.M(12.0f) + tc9Var.n;
            } else {
                tc9Var.n = am.M(8.0f) + tc9Var.n;
            }
            int i3 = tc9Var.o;
            if (i3 > td2Var.d7) {
                td2Var.d7 = i3;
            }
            int M2 = am.M(6.0f) + td2Var.P9;
            if (ca7.b4(ca7Var.k) && !ca7Var.n4()) {
                M2 -= am.M(3.0f);
            } else if (ca7Var.P3()) {
                M2 += am.M(20.5f);
            }
            int extraTimeX = td2Var.getExtraTimeX() + M2;
            if (!td2Var.z2() && tc9Var.r + extraTimeX >= td2Var.d7) {
                tc9Var.n = am.M(12.0f) + tc9Var.n;
                tc9Var.k -= am.M(12.0f);
            }
            td2Var.u0 += tc9Var.n;
        }
    }
}
