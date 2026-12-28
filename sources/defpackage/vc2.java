package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class vc2 {
    public final od2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public vc2(od2 od2Var) {
        this.a = od2Var;
    }

    public final void a(android.graphics.Canvas r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc2.a(android.graphics.Canvas, float, float):void");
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
        od2 od2Var = this.a;
        vd2 vd2Var = od2Var.Hb;
        int k2 = od2Var.k2(i);
        int currentBackgroundRight = od2Var.getCurrentBackgroundRight() - od2Var.getCurrentBackgroundLeft();
        if (od2Var.I) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int min = Math.min(k2, nm.M(f3) + currentBackgroundRight);
        if (od2Var.U1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M3 = min - nm.M(i2 + 128);
        if (od2Var.P4 == null) {
            uc2 uc2Var = new uc2(this, od2Var, od2Var.K4);
            od2Var.P4 = uc2Var;
            xa7 xa7Var = od2Var.W5;
            TLRPC.Message message = xa7Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && xxe.p(xa7Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            uc2Var.y(z2, false);
            od2Var.P4.w(xxe.o(od2Var.W5), false);
            od2Var.P4.x(xxe.A(od2Var.W5), false);
        }
        if (od2Var.Z8 != 0) {
            this.b = nm.V1(g59.v(21.0f, i, M3), od2Var.l9, 1.0f - od2Var.getVideoTranscriptionProgress());
            V1 = nm.V1(nm.M(3.0f) + od2Var.N4, od2Var.m9 - nm.M(40.0f), 1.0f - od2Var.getVideoTranscriptionProgress());
            this.c = V1;
        } else {
            float v = g59.v(21.0f, i, M3);
            xa7 xa7Var2 = od2Var.W5;
            if (xa7Var2 != null && xa7Var2.b4()) {
                M = (nm.M(28.0f) * f2) + (od2Var.getCurrentBackgroundLeft() - nm.M(40.0f));
            } else if (od2Var.C2()) {
                M = Math.min(od2Var.getPhotoImage().v() + nm.M(8.0f), od2Var.getCompactRight() - nm.M(32.0f));
            } else {
                M = (nm.M(8.0f) + od2Var.getCurrentBackgroundRight()) - (nm.M(40.0f) * f2);
            }
            this.b = nm.V1(v, M, 1.0f - od2Var.getVideoTranscriptionProgress());
            float f9 = od2Var.m7 + vd2Var.j0;
            if (od2Var.M) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M4 = f9 - nm.M(28 - i3);
            jd9 jd9Var = od2Var.R;
            if (!jd9Var.p) {
                M4 -= jd9Var.i(vd2Var.N1);
            }
            float V12 = nm.V1(M4, (od2Var.getMediaOffsetY() + (nm.M(44.0f) + od2Var.tb)) - nm.M(1.7f), od2Var.getVideoTranscriptionProgress()) + nm.M(1.7f);
            float M5 = nm.M(3.0f) + od2Var.N4;
            float M6 = V12 - nm.M(12.0f);
            if (od2Var.W5.b4()) {
                M2 = 0.0f;
            } else {
                M2 = nm.M(28.0f) * f2;
            }
            V1 = nm.V1(M5, M6 - M2, 1.0f - od2Var.getVideoTranscriptionProgress());
            this.c = V1;
        }
        uc2 uc2Var2 = od2Var.P4;
        int i6 = (int) this.b;
        int i7 = (int) V1;
        int Y1 = nm.Y1(1.0f - od2Var.getVideoTranscriptionProgress(), nm.M(30.0f), nm.M(32.0f));
        int Y12 = nm.Y1(1.0f - od2Var.getVideoTranscriptionProgress(), nm.M(24.0f), nm.M(32.0f));
        int Y13 = nm.Y1(1.0f - od2Var.getVideoTranscriptionProgress(), nm.M(8.0f), nm.M(16.0f));
        Rect rect = uc2Var2.u;
        if (Y1 == rect.width() && Y12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f10 = Y1 / 2.0f;
            float f11 = Y13;
            float f12 = Y12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            uc2Var2.H = (float) ((Math.atan((f10 - f11) / f12) * 180.0d) / 3.141592653589793d);
            uc2Var2.I = (float) ((Math.atan(f10 / (f12 - f11)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + Y1, i7 + Y12);
        int min2 = Math.min(Math.min(Y1, Y12) / 2, Y13);
        uc2Var2.F = min2;
        uc2Var2.G = min2 << 1;
        uc2 uc2Var3 = od2Var.P4;
        if (od2Var.D2()) {
            if (od2Var.W5.b4()) {
                f8 = 0.02f;
            } else {
                f8 = 0.0f;
            }
            f6 = f8 + 0.06f;
        } else {
            f6 = 0.156f;
        }
        uc2Var3.B = f6;
        uc2 uc2Var4 = od2Var.P4;
        if (od2Var.C2()) {
            i4 = aje.Na;
        } else {
            i4 = aje.Tc;
        }
        int u0 = aje.u0(i4, od2Var.pc);
        if (od2Var.W5.b4()) {
            i5 = aje.Dc;
        } else {
            i5 = aje.lk;
        }
        int u02 = aje.u0(i5, od2Var.pc);
        if (od2Var.P1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = od2Var.getVideoTranscriptionProgress();
        }
        int f13 = ro2.f(videoTranscriptionProgress, u0, u02);
        aje.u0(aje.s6, od2Var.pc);
        od2Var.W5.a4();
        if (od2Var.P1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - od2Var.getVideoTranscriptionProgress();
        }
        pa9 pa9Var = uc2Var4.p;
        pa9 pa9Var2 = uc2Var4.n;
        if (uc2Var4.b != f13) {
            z = true;
        } else {
            z = false;
        }
        uc2Var4.b = f13;
        uc2Var4.c = f13;
        int p = ro2.p(f13, (int) (Color.alpha(f13) * uc2Var4.B));
        uc2Var4.a = p;
        uc2Var4.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f13);
        if (aje.I.o()) {
            f7 = 0.3f;
        } else {
            f7 = 0.2f;
        }
        uc2Var4.d = aje.s(p, ro2.p(f13, (int) (alpha * f7)));
        Paint paint2 = uc2Var4.f;
        if (paint2 == null) {
            paint2 = new Paint();
            uc2Var4.f = paint2;
        }
        paint2.setColor(uc2Var4.a);
        uc2Var4.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || uc2Var4.q == null) {
            int M7 = nm.M(f4);
            int i8 = uc2Var4.d;
            wu9 h0 = aje.h0(M7, M7, M7, M7, 0, i8, i8);
            uc2Var4.q = h0;
            h0.setCallback(uc2Var4.r);
        }
        if (z) {
            pa9Var2.d0 = true;
            pa9Var2.M(uc2Var4.c, "Artboard Outlines");
            pa9Var2.j();
            pa9Var2.F(true);
            pa9Var2.R(0L);
            int alpha2 = Color.alpha(f13);
            uc2Var4.m = alpha2;
            pa9Var2.setAlpha(alpha2);
            pa9Var.d0 = true;
            pa9Var.M(uc2Var4.c, "Artboard Outlines");
            pa9Var.j();
            pa9Var.F(true);
            pa9Var.R(0L);
            int alpha3 = Color.alpha(f13);
            uc2Var4.o = alpha3;
            pa9Var.setAlpha(alpha3);
        }
        if (uc2Var4.g == null) {
            Paint paint3 = new Paint(1);
            uc2Var4.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            uc2Var4.g.setStrokeCap(Paint.Cap.ROUND);
        }
        uc2Var4.g.setColor(f13);
        od2Var.P4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = nm.M(44.0f);
        od2 od2Var = this.a;
        canvas.translate(i, od2Var.getMediaOffsetY() + M + od2Var.tb + f);
        od2Var.R4.draw(canvas);
        canvas.restore();
        xa7 xa7Var = od2Var.W5;
        if (xa7Var.D != 0 && xa7Var.k.media_unread) {
            Paint paint = aje.Q1;
            if (xa7Var.b4()) {
                i2 = aje.nc;
            } else {
                i2 = aje.le;
            }
            paint.setColor(aje.u0(i2, od2Var.pc));
            canvas.drawCircle(nm.M(6.0f) + i + od2Var.T4, od2Var.getMediaOffsetY() + nm.M(51.0f) + od2Var.tb, nm.M(3.0f), aje.Q1);
        }
    }

    public final void d(xa7 xa7Var, boolean z) {
        boolean z2;
        oa7 oa7Var;
        int M;
        ra7 ra7Var;
        od2 od2Var = this.a;
        jd9 jd9Var = od2Var.R;
        boolean z3 = false;
        if (!od2Var.A6 && xa7Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        od2Var.N9 = z2;
        if ((od2Var.n6 && !xa7Var.b4() && (xa7Var.X1() < 0 || xa7Var.X1() == 2666000)) || (((xa7Var.B3() && xa7Var.M4()) || (xa7Var.L3() && xa7Var.k.fwd_from.from_id == null)) && ((oa7Var = od2Var.O) == null || (oa7Var.l & 4) != 0))) {
            z3 = true;
        }
        od2Var.D9 = z3;
        int i = 52;
        if (nm.S1()) {
            int S0 = nm.S0();
            if (od2Var.f7) {
                i = 71;
            } else if (!z) {
                i = od2Var.getCompactAvatarColumnDp();
            }
            M = S0 - nm.M(i + 50);
            od2Var.j7 = Math.min(nm.M(270.0f), M);
        } else {
            int parentWidth = od2Var.getParentWidth();
            if (od2Var.f7) {
                i = 71;
            } else if (!z) {
                i = od2Var.getCompactAvatarColumnDp();
            }
            M = parentWidth - nm.M(i + 50);
            od2Var.j7 = Math.min(nm.M(270.0f), M);
        }
        if (od2Var.O != null) {
            od2Var.j7 = M;
        }
        int x0 = od2Var.x0(M, xa7Var);
        od2Var.setMessageObjectInternal(xa7Var);
        od2Var.y0 = nm.M(82.0f) + od2Var.tb;
        if (nm.M(76.0f) + x0 >= (od2Var.j7 - od2Var.V9) - nm.M(12.0f)) {
            od2Var.y0 = nm.M(14.0f) + od2Var.y0;
        }
        if (od2Var.O != null && (ra7Var = od2Var.N) != null && ra7Var.d.size() > 1) {
            if ((od2Var.O.l & 4) == 0) {
                od2Var.y0 -= nm.M(6.0f);
                od2Var.a2 -= nm.M(6.0f);
            }
            if ((od2Var.O.l & 8) == 0) {
                od2Var.y0 -= nm.M(6.0f);
            }
        }
        if (od2Var.L) {
            od2Var.tb -= nm.M(1.0f);
        }
        jd9Var.getClass();
        jd9Var.o(M - nm.M(24.0f), 3);
        if (!jd9Var.p) {
            jd9Var.n = nm.M(12.0f) + jd9Var.m;
            od2Var.l3(xa7Var);
            int i2 = jd9Var.o;
            if (i2 > od2Var.j7) {
                od2Var.j7 = i2;
            }
            if (nm.M(24.0f) + jd9Var.r + od2Var.V9 > od2Var.j7) {
                jd9Var.n = nm.M(12.0f) + jd9Var.n;
                jd9Var.k -= nm.M(12.0f);
            }
            if (!xa7Var.G0 && xa7Var.z != null) {
                jd9Var.k = nm.M(14.0f) + jd9Var.k;
            }
            od2Var.y0 += jd9Var.n;
        }
    }

    public final void e(xa7 xa7Var, boolean z) {
        int min;
        float f;
        od2 od2Var = this.a;
        jd9 jd9Var = od2Var.R;
        boolean z2 = true;
        od2Var.N9 = !od2Var.A6;
        if ((!od2Var.n6 || xa7Var.b4() || (xa7Var.X1() >= 0 && xa7Var.X1() != 2666000)) && ((!xa7Var.B3() || !xa7Var.M4()) && ((!xa7Var.L3() || xa7Var.k.fwd_from.from_id != null) && (!od2Var.g7 || xa7Var.b4() || (!od2Var.r6 && (!od2Var.s6 || !od2Var.e7)))))) {
            z2 = false;
        }
        od2Var.D9 = z2;
        int i = 52;
        if (nm.S1()) {
            int S0 = nm.S0();
            if (od2Var.f7) {
                i = 71;
            } else if (!z) {
                i = od2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(S0 - nm.M(i + 50), nm.M(270.0f));
            od2Var.j7 = min;
        } else {
            int parentWidth = od2Var.getParentWidth();
            if (od2Var.f7) {
                i = 71;
            } else if (!z) {
                i = od2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(parentWidth - nm.M(i + 50), nm.M(270.0f));
            od2Var.j7 = min;
        }
        od2Var.x0(min, xa7Var);
        od2Var.setMessageObjectInternal(xa7Var);
        int M = nm.M(70.0f);
        int i2 = od2Var.tb;
        od2Var.y0 = M + i2;
        if (od2Var.L) {
            od2Var.tb = i2 - nm.M(1.0f);
        }
        jd9Var.getClass();
        if (xa7Var.b4()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        jd9Var.o(min - nm.M(f), 3);
        if (!jd9Var.p) {
            jd9Var.n = jd9Var.m;
            if (TextUtils.isEmpty(xa7Var.z)) {
                jd9Var.n = nm.M(12.0f) + jd9Var.n;
            } else {
                jd9Var.n = nm.M(8.0f) + jd9Var.n;
            }
            int i3 = jd9Var.o;
            if (i3 > od2Var.j7) {
                od2Var.j7 = i3;
            }
            int M2 = nm.M(6.0f) + od2Var.V9;
            if (xa7.n4(xa7Var.k) && !xa7Var.z4()) {
                M2 -= nm.M(3.0f);
            } else if (xa7Var.b4()) {
                M2 += nm.M(20.5f);
            }
            int extraTimeX = od2Var.getExtraTimeX() + M2;
            if (!od2Var.H2() && jd9Var.r + extraTimeX >= od2Var.j7) {
                jd9Var.n = nm.M(12.0f) + jd9Var.n;
                jd9Var.k -= nm.M(12.0f);
            }
            od2Var.y0 += jd9Var.n;
        }
    }
}
