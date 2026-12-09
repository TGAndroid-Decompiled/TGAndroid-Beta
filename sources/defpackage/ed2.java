package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class ed2 {
    public final vd2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public ed2(vd2 vd2Var) {
        this.a = vd2Var;
    }

    public final void a(android.graphics.Canvas r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed2.a(android.graphics.Canvas, float, float):void");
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
        vd2 vd2Var = this.a;
        ce2 ce2Var = vd2Var.xb;
        int currentBackgroundRight = vd2Var.getCurrentBackgroundRight() - vd2Var.getCurrentBackgroundLeft();
        if (vd2Var.F) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int M3 = bm.M(f3) + currentBackgroundRight;
        if (vd2Var.Q1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M4 = M3 - bm.M(i2 + 128);
        if (vd2Var.L4 == null) {
            dd2 dd2Var = new dd2(this, vd2Var, vd2Var.G4);
            vd2Var.L4 = dd2Var;
            pa7 pa7Var = vd2Var.S5;
            TLRPC.Message message = pa7Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && gbc.p(pa7Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            dd2Var.y(z2, false);
            vd2Var.L4.w(gbc.o(vd2Var.S5), false);
            vd2Var.L4.x(gbc.A(vd2Var.S5), false);
        }
        if (vd2Var.T8 != 0) {
            this.b = bm.U1(op9.w(21.0f, i, M4), vd2Var.f9, 1.0f - vd2Var.getVideoTranscriptionProgress());
            U1 = bm.U1(bm.M(3.0f) + vd2Var.J4, vd2Var.g9 - bm.M(40.0f), 1.0f - vd2Var.getVideoTranscriptionProgress());
            this.c = U1;
        } else {
            float w = op9.w(21.0f, i, M4);
            pa7 pa7Var2 = vd2Var.S5;
            if (pa7Var2 != null && pa7Var2.P3()) {
                M = (bm.M(28.0f) * f2) + (vd2Var.getCurrentBackgroundLeft() - bm.M(40.0f));
            } else if (vd2Var.t2()) {
                M = Math.min(vd2Var.getPhotoImage().w() + bm.M(8.0f), vd2Var.getCompactRight() - bm.M(32.0f));
            } else {
                M = (bm.M(8.0f) + vd2Var.getCurrentBackgroundRight()) - (bm.M(40.0f) * f2);
            }
            this.b = bm.U1(w, M, 1.0f - vd2Var.getVideoTranscriptionProgress());
            float f7 = vd2Var.g7 + ce2Var.j0;
            if (vd2Var.J) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M5 = f7 - bm.M(28 - i3);
            cd9 cd9Var = vd2Var.N;
            if (!cd9Var.p) {
                M5 -= cd9Var.i(ce2Var.L1);
            }
            float U12 = bm.U1(M5, (vd2Var.getMediaOffsetY() + (bm.M(44.0f) + vd2Var.jb)) - bm.M(1.7f), vd2Var.getVideoTranscriptionProgress()) + bm.M(1.7f);
            float M6 = bm.M(3.0f) + vd2Var.J4;
            float M7 = U12 - bm.M(12.0f);
            if (vd2Var.S5.P3()) {
                M2 = 0.0f;
            } else {
                M2 = bm.M(28.0f) * f2;
            }
            U1 = bm.U1(M6, M7 - M2, 1.0f - vd2Var.getVideoTranscriptionProgress());
            this.c = U1;
        }
        dd2 dd2Var2 = vd2Var.L4;
        int i6 = (int) this.b;
        int i7 = (int) U1;
        int X1 = bm.X1(1.0f - vd2Var.getVideoTranscriptionProgress(), bm.M(30.0f), bm.M(32.0f));
        int X12 = bm.X1(1.0f - vd2Var.getVideoTranscriptionProgress(), bm.M(24.0f), bm.M(32.0f));
        int X13 = bm.X1(1.0f - vd2Var.getVideoTranscriptionProgress(), bm.M(8.0f), bm.M(16.0f));
        Rect rect = dd2Var2.u;
        if (X1 == rect.width() && X12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f8 = X1 / 2.0f;
            float f9 = X13;
            float f10 = X12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            dd2Var2.G = (float) ((Math.atan((f8 - f9) / f10) * 180.0d) / 3.141592653589793d);
            dd2Var2.H = (float) ((Math.atan(f8 / (f10 - f9)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + X1, i7 + X12);
        int min = Math.min(Math.min(X1, X12) / 2, X13);
        dd2Var2.E = min;
        dd2Var2.F = min << 1;
        dd2 dd2Var3 = vd2Var.L4;
        if (vd2Var.t2()) {
            i4 = nwb.Ta;
        } else {
            i4 = nwb.Zc;
        }
        int w0 = nwb.w0(i4, vd2Var.fc);
        if (vd2Var.S5.P3()) {
            i5 = nwb.Jc;
        } else {
            i5 = nwb.rk;
        }
        int w02 = nwb.w0(i5, vd2Var.fc);
        if (vd2Var.L1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = vd2Var.getVideoTranscriptionProgress();
        }
        int f11 = vo2.f(videoTranscriptionProgress, w0, w02);
        nwb.w0(nwb.y6, vd2Var.fc);
        vd2Var.S5.O3();
        if (vd2Var.L1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - vd2Var.getVideoTranscriptionProgress();
        }
        ia9 ia9Var = dd2Var3.p;
        ia9 ia9Var2 = dd2Var3.n;
        if (dd2Var3.b != f11) {
            z = true;
        } else {
            z = false;
        }
        dd2Var3.b = f11;
        dd2Var3.c = f11;
        int o = vo2.o(f11, (int) (Color.alpha(f11) * 0.156f));
        dd2Var3.a = o;
        dd2Var3.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f11);
        if (nwb.I.o()) {
            f6 = 0.3f;
        } else {
            f6 = 0.2f;
        }
        dd2Var3.d = nwb.v(o, vo2.o(f11, (int) (alpha * f6)));
        Paint paint2 = dd2Var3.f;
        if (paint2 == null) {
            paint2 = new Paint();
            dd2Var3.f = paint2;
        }
        paint2.setColor(dd2Var3.a);
        dd2Var3.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || dd2Var3.q == null) {
            int M8 = bm.M(f4);
            int i8 = dd2Var3.d;
            pg0 i0 = nwb.i0(M8, M8, M8, M8, 0, i8, i8);
            dd2Var3.q = i0;
            i0.setCallback(dd2Var3.r);
        }
        if (z) {
            ia9Var2.a0 = true;
            ia9Var2.M(dd2Var3.c, "Artboard Outlines");
            ia9Var2.j();
            ia9Var2.F(true);
            ia9Var2.R(0L);
            int alpha2 = Color.alpha(f11);
            dd2Var3.m = alpha2;
            ia9Var2.setAlpha(alpha2);
            ia9Var.a0 = true;
            ia9Var.M(dd2Var3.c, "Artboard Outlines");
            ia9Var.j();
            ia9Var.F(true);
            ia9Var.R(0L);
            int alpha3 = Color.alpha(f11);
            dd2Var3.o = alpha3;
            ia9Var.setAlpha(alpha3);
        }
        if (dd2Var3.g == null) {
            Paint paint3 = new Paint(1);
            dd2Var3.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            dd2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        dd2Var3.g.setColor(f11);
        vd2Var.L4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = bm.M(44.0f);
        vd2 vd2Var = this.a;
        canvas.translate(i, vd2Var.getMediaOffsetY() + M + vd2Var.jb + f);
        vd2Var.N4.draw(canvas);
        canvas.restore();
        pa7 pa7Var = vd2Var.S5;
        if (pa7Var.D != 0 && pa7Var.k.media_unread) {
            Paint paint = nwb.S1;
            if (pa7Var.P3()) {
                i2 = nwb.tc;
            } else {
                i2 = nwb.re;
            }
            paint.setColor(nwb.w0(i2, vd2Var.fc));
            canvas.drawCircle(bm.M(6.0f) + i + vd2Var.P4, vd2Var.getMediaOffsetY() + bm.M(51.0f) + vd2Var.jb, bm.M(3.0f), nwb.S1);
        }
    }

    public final void d(pa7 pa7Var, boolean z) {
        boolean z2;
        boolean z3;
        ha7 ha7Var;
        int M;
        ka7 ka7Var;
        vd2 vd2Var = this.a;
        cd9 cd9Var = vd2Var.N;
        int i = 0;
        if (!vd2Var.w6 && pa7Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        vd2Var.H9 = z2;
        if ((vd2Var.j6 && !pa7Var.P3() && (pa7Var.Q1() < 0 || pa7Var.Q1() == 2666000)) || (((pa7Var.p3() && pa7Var.A4()) || (pa7Var.z3() && pa7Var.k.fwd_from.from_id == null)) && ((ha7Var = vd2Var.L) == null || (ha7Var.l & 4) != 0))) {
            z3 = true;
        } else {
            z3 = false;
        }
        vd2Var.x9 = z3;
        if (bm.R1()) {
            int R0 = bm.R0();
            if (vd2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = R0 - bm.M(i + 50);
            vd2Var.d7 = Math.min(bm.M(270.0f), M);
        } else {
            int parentWidth = vd2Var.getParentWidth();
            if (vd2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - bm.M(i + 50);
            vd2Var.d7 = Math.min(bm.M(270.0f), M);
        }
        if (vd2Var.L != null) {
            vd2Var.d7 = M;
        }
        int u0 = vd2Var.u0(M, pa7Var);
        vd2Var.setMessageObjectInternal(pa7Var);
        vd2Var.u0 = bm.M(82.0f) + vd2Var.jb;
        if (bm.M(76.0f) + u0 >= (vd2Var.d7 - vd2Var.P9) - bm.M(12.0f)) {
            vd2Var.u0 = bm.M(14.0f) + vd2Var.u0;
        }
        if (vd2Var.L != null && (ka7Var = vd2Var.K) != null && ka7Var.d.size() > 1) {
            if ((vd2Var.L.l & 4) == 0) {
                vd2Var.u0 -= bm.M(6.0f);
                vd2Var.W1 -= bm.M(6.0f);
            }
            if ((vd2Var.L.l & 8) == 0) {
                vd2Var.u0 -= bm.M(6.0f);
            }
        }
        if (vd2Var.I) {
            vd2Var.jb -= bm.M(1.0f);
        }
        cd9Var.getClass();
        cd9Var.o(M - bm.M(24.0f), 3);
        if (!cd9Var.p) {
            cd9Var.n = bm.M(12.0f) + cd9Var.m;
            vd2Var.X2(pa7Var);
            int i2 = cd9Var.o;
            if (i2 > vd2Var.d7) {
                vd2Var.d7 = i2;
            }
            if (bm.M(24.0f) + cd9Var.r + vd2Var.P9 > vd2Var.d7) {
                cd9Var.n = bm.M(12.0f) + cd9Var.n;
                cd9Var.k -= bm.M(12.0f);
            }
            if (!pa7Var.G0 && pa7Var.z != null) {
                cd9Var.k = bm.M(14.0f) + cd9Var.k;
            }
            vd2Var.u0 += cd9Var.n;
        }
    }

    public final void e(pa7 pa7Var, boolean z) {
        int min;
        float f;
        vd2 vd2Var = this.a;
        cd9 cd9Var = vd2Var.N;
        boolean z2 = true;
        vd2Var.H9 = !vd2Var.w6;
        int i = 0;
        if ((!vd2Var.j6 || pa7Var.P3() || (pa7Var.Q1() >= 0 && pa7Var.Q1() != 2666000)) && ((!pa7Var.p3() || !pa7Var.A4()) && ((!pa7Var.z3() || pa7Var.k.fwd_from.from_id != null) && (!vd2Var.a7 || pa7Var.P3() || (!vd2Var.n6 && (!vd2Var.o6 || !vd2Var.Y6)))))) {
            z2 = false;
        }
        vd2Var.x9 = z2;
        if (bm.R1()) {
            int R0 = bm.R0();
            if (vd2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(R0 - bm.M(i + 50), bm.M(270.0f));
            vd2Var.d7 = min;
        } else {
            int parentWidth = vd2Var.getParentWidth();
            if (vd2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - bm.M(i + 50), bm.M(270.0f));
            vd2Var.d7 = min;
        }
        vd2Var.u0(min, pa7Var);
        vd2Var.setMessageObjectInternal(pa7Var);
        int M = bm.M(70.0f);
        int i2 = vd2Var.jb;
        vd2Var.u0 = M + i2;
        if (vd2Var.I) {
            vd2Var.jb = i2 - bm.M(1.0f);
        }
        cd9Var.getClass();
        if (pa7Var.P3()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        cd9Var.o(min - bm.M(f), 3);
        if (!cd9Var.p) {
            cd9Var.n = cd9Var.m;
            if (TextUtils.isEmpty(pa7Var.z)) {
                cd9Var.n = bm.M(12.0f) + cd9Var.n;
            } else {
                cd9Var.n = bm.M(8.0f) + cd9Var.n;
            }
            int i3 = cd9Var.o;
            if (i3 > vd2Var.d7) {
                vd2Var.d7 = i3;
            }
            int M2 = bm.M(6.0f) + vd2Var.P9;
            if (pa7.b4(pa7Var.k) && !pa7Var.n4()) {
                M2 -= bm.M(3.0f);
            } else if (pa7Var.P3()) {
                M2 += bm.M(20.5f);
            }
            int extraTimeX = vd2Var.getExtraTimeX() + M2;
            if (!vd2Var.w2() && cd9Var.r + extraTimeX >= vd2Var.d7) {
                cd9Var.n = bm.M(12.0f) + cd9Var.n;
                cd9Var.k -= bm.M(12.0f);
            }
            vd2Var.u0 += cd9Var.n;
        }
    }
}
