package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class hd2 {
    public final yd2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public hd2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    public final void a(android.graphics.Canvas r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd2.a(android.graphics.Canvas, float, float):void");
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
        yd2 yd2Var = this.a;
        fe2 fe2Var = yd2Var.Ab;
        int f22 = yd2Var.f2(i);
        int currentBackgroundRight = yd2Var.getCurrentBackgroundRight() - yd2Var.getCurrentBackgroundLeft();
        if (yd2Var.F) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int min = Math.min(f22, bm.M(f3) + currentBackgroundRight);
        if (yd2Var.R1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M3 = min - bm.M(i2 + 128);
        if (yd2Var.M4 == null) {
            gd2 gd2Var = new gd2(this, yd2Var, yd2Var.H4);
            yd2Var.M4 = gd2Var;
            db7 db7Var = yd2Var.T5;
            TLRPC.Message message = db7Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && edc.p(db7Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            gd2Var.y(z2, false);
            yd2Var.M4.w(edc.o(yd2Var.T5), false);
            yd2Var.M4.x(edc.A(yd2Var.T5), false);
        }
        if (yd2Var.W8 != 0) {
            this.b = bm.U1(ss9.v(21.0f, i, M3), yd2Var.i9, 1.0f - yd2Var.getVideoTranscriptionProgress());
            U1 = bm.U1(bm.M(3.0f) + yd2Var.K4, yd2Var.j9 - bm.M(40.0f), 1.0f - yd2Var.getVideoTranscriptionProgress());
            this.c = U1;
        } else {
            float v = ss9.v(21.0f, i, M3);
            db7 db7Var2 = yd2Var.T5;
            if (db7Var2 != null && db7Var2.Q3()) {
                M = (bm.M(28.0f) * f2) + (yd2Var.getCurrentBackgroundLeft() - bm.M(40.0f));
            } else if (yd2Var.v2()) {
                M = Math.min(yd2Var.getPhotoImage().w() + bm.M(8.0f), yd2Var.getCompactRight() - bm.M(32.0f));
            } else {
                M = (bm.M(8.0f) + yd2Var.getCurrentBackgroundRight()) - (bm.M(40.0f) * f2);
            }
            this.b = bm.U1(v, M, 1.0f - yd2Var.getVideoTranscriptionProgress());
            float f7 = yd2Var.j7 + fe2Var.j0;
            if (yd2Var.J) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M4 = f7 - bm.M(28 - i3);
            be9 be9Var = yd2Var.O;
            if (!be9Var.p) {
                M4 -= be9Var.i(fe2Var.L1);
            }
            float U12 = bm.U1(M4, (yd2Var.getMediaOffsetY() + (bm.M(44.0f) + yd2Var.mb)) - bm.M(1.7f), yd2Var.getVideoTranscriptionProgress()) + bm.M(1.7f);
            float M5 = bm.M(3.0f) + yd2Var.K4;
            float M6 = U12 - bm.M(12.0f);
            if (yd2Var.T5.Q3()) {
                M2 = 0.0f;
            } else {
                M2 = bm.M(28.0f) * f2;
            }
            U1 = bm.U1(M5, M6 - M2, 1.0f - yd2Var.getVideoTranscriptionProgress());
            this.c = U1;
        }
        gd2 gd2Var2 = yd2Var.M4;
        int i6 = (int) this.b;
        int i7 = (int) U1;
        int X1 = bm.X1(1.0f - yd2Var.getVideoTranscriptionProgress(), bm.M(30.0f), bm.M(32.0f));
        int X12 = bm.X1(1.0f - yd2Var.getVideoTranscriptionProgress(), bm.M(24.0f), bm.M(32.0f));
        int X13 = bm.X1(1.0f - yd2Var.getVideoTranscriptionProgress(), bm.M(8.0f), bm.M(16.0f));
        Rect rect = gd2Var2.u;
        if (X1 == rect.width() && X12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f8 = X1 / 2.0f;
            float f9 = X13;
            float f10 = X12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            gd2Var2.G = (float) ((Math.atan((f8 - f9) / f10) * 180.0d) / 3.141592653589793d);
            gd2Var2.H = (float) ((Math.atan(f8 / (f10 - f9)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + X1, i7 + X12);
        int min2 = Math.min(Math.min(X1, X12) / 2, X13);
        gd2Var2.E = min2;
        gd2Var2.F = min2 << 1;
        gd2 gd2Var3 = yd2Var.M4;
        if (yd2Var.v2()) {
            i4 = gyb.Na;
        } else {
            i4 = gyb.Tc;
        }
        int u0 = gyb.u0(i4, yd2Var.ic);
        if (yd2Var.T5.Q3()) {
            i5 = gyb.Dc;
        } else {
            i5 = gyb.lk;
        }
        int u02 = gyb.u0(i5, yd2Var.ic);
        if (yd2Var.M1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = yd2Var.getVideoTranscriptionProgress();
        }
        int f11 = hp2.f(videoTranscriptionProgress, u0, u02);
        gyb.u0(gyb.s6, yd2Var.ic);
        yd2Var.T5.P3();
        if (yd2Var.M1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - yd2Var.getVideoTranscriptionProgress();
        }
        gb9 gb9Var = gd2Var3.p;
        gb9 gb9Var2 = gd2Var3.n;
        if (gd2Var3.b != f11) {
            z = true;
        } else {
            z = false;
        }
        gd2Var3.b = f11;
        gd2Var3.c = f11;
        int o = hp2.o(f11, (int) (Color.alpha(f11) * 0.156f));
        gd2Var3.a = o;
        gd2Var3.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f11);
        if (gyb.I.o()) {
            f6 = 0.3f;
        } else {
            f6 = 0.2f;
        }
        gd2Var3.d = gyb.s(o, hp2.o(f11, (int) (alpha * f6)));
        Paint paint2 = gd2Var3.f;
        if (paint2 == null) {
            paint2 = new Paint();
            gd2Var3.f = paint2;
        }
        paint2.setColor(gd2Var3.a);
        gd2Var3.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || gd2Var3.q == null) {
            int M7 = bm.M(f4);
            int i8 = gd2Var3.d;
            zv9 g0 = gyb.g0(M7, M7, M7, M7, 0, i8, i8);
            gd2Var3.q = g0;
            g0.setCallback(gd2Var3.r);
        }
        if (z) {
            gb9Var2.a0 = true;
            gb9Var2.M(gd2Var3.c, "Artboard Outlines");
            gb9Var2.j();
            gb9Var2.F(true);
            gb9Var2.R(0L);
            int alpha2 = Color.alpha(f11);
            gd2Var3.m = alpha2;
            gb9Var2.setAlpha(alpha2);
            gb9Var.a0 = true;
            gb9Var.M(gd2Var3.c, "Artboard Outlines");
            gb9Var.j();
            gb9Var.F(true);
            gb9Var.R(0L);
            int alpha3 = Color.alpha(f11);
            gd2Var3.o = alpha3;
            gb9Var.setAlpha(alpha3);
        }
        if (gd2Var3.g == null) {
            Paint paint3 = new Paint(1);
            gd2Var3.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            gd2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        gd2Var3.g.setColor(f11);
        yd2Var.M4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = bm.M(44.0f);
        yd2 yd2Var = this.a;
        canvas.translate(i, yd2Var.getMediaOffsetY() + M + yd2Var.mb + f);
        yd2Var.O4.draw(canvas);
        canvas.restore();
        db7 db7Var = yd2Var.T5;
        if (db7Var.D != 0 && db7Var.k.media_unread) {
            Paint paint = gyb.Q1;
            if (db7Var.Q3()) {
                i2 = gyb.nc;
            } else {
                i2 = gyb.le;
            }
            paint.setColor(gyb.u0(i2, yd2Var.ic));
            canvas.drawCircle(bm.M(6.0f) + i + yd2Var.Q4, yd2Var.getMediaOffsetY() + bm.M(51.0f) + yd2Var.mb, bm.M(3.0f), gyb.Q1);
        }
    }

    public final void d(db7 db7Var, boolean z) {
        boolean z2;
        boolean z3;
        va7 va7Var;
        int M;
        ya7 ya7Var;
        yd2 yd2Var = this.a;
        be9 be9Var = yd2Var.O;
        int i = 0;
        if (!yd2Var.x6 && db7Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        yd2Var.K9 = z2;
        if ((yd2Var.k6 && !db7Var.Q3() && (db7Var.Q1() < 0 || db7Var.Q1() == 2666000)) || (((db7Var.q3() && db7Var.B4()) || (db7Var.A3() && db7Var.k.fwd_from.from_id == null)) && ((va7Var = yd2Var.L) == null || (va7Var.l & 4) != 0))) {
            z3 = true;
        } else {
            z3 = false;
        }
        yd2Var.A9 = z3;
        if (bm.R1()) {
            int R0 = bm.R0();
            if (yd2Var.c7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = R0 - bm.M(i + 50);
            yd2Var.g7 = Math.min(bm.M(270.0f), M);
        } else {
            int parentWidth = yd2Var.getParentWidth();
            if (yd2Var.c7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - bm.M(i + 50);
            yd2Var.g7 = Math.min(bm.M(270.0f), M);
        }
        if (yd2Var.L != null) {
            yd2Var.g7 = M;
        }
        int v0 = yd2Var.v0(M, db7Var);
        yd2Var.setMessageObjectInternal(db7Var);
        yd2Var.v0 = bm.M(82.0f) + yd2Var.mb;
        if (bm.M(76.0f) + v0 >= (yd2Var.g7 - yd2Var.S9) - bm.M(12.0f)) {
            yd2Var.v0 = bm.M(14.0f) + yd2Var.v0;
        }
        if (yd2Var.L != null && (ya7Var = yd2Var.K) != null && ya7Var.d.size() > 1) {
            if ((yd2Var.L.l & 4) == 0) {
                yd2Var.v0 -= bm.M(6.0f);
                yd2Var.X1 -= bm.M(6.0f);
            }
            if ((yd2Var.L.l & 8) == 0) {
                yd2Var.v0 -= bm.M(6.0f);
            }
        }
        if (yd2Var.I) {
            yd2Var.mb -= bm.M(1.0f);
        }
        be9Var.getClass();
        be9Var.o(M - bm.M(24.0f), 3);
        if (!be9Var.p) {
            be9Var.n = bm.M(12.0f) + be9Var.m;
            yd2Var.a3(db7Var);
            int i2 = be9Var.o;
            if (i2 > yd2Var.g7) {
                yd2Var.g7 = i2;
            }
            if (bm.M(24.0f) + be9Var.r + yd2Var.S9 > yd2Var.g7) {
                be9Var.n = bm.M(12.0f) + be9Var.n;
                be9Var.k -= bm.M(12.0f);
            }
            if (!db7Var.G0 && db7Var.z != null) {
                be9Var.k = bm.M(14.0f) + be9Var.k;
            }
            yd2Var.v0 += be9Var.n;
        }
    }

    public final void e(db7 db7Var, boolean z) {
        int min;
        float f;
        yd2 yd2Var = this.a;
        be9 be9Var = yd2Var.O;
        boolean z2 = true;
        yd2Var.K9 = !yd2Var.x6;
        int i = 0;
        if ((!yd2Var.k6 || db7Var.Q3() || (db7Var.Q1() >= 0 && db7Var.Q1() != 2666000)) && ((!db7Var.q3() || !db7Var.B4()) && ((!db7Var.A3() || db7Var.k.fwd_from.from_id != null) && (!yd2Var.d7 || db7Var.Q3() || (!yd2Var.o6 && (!yd2Var.p6 || !yd2Var.b7)))))) {
            z2 = false;
        }
        yd2Var.A9 = z2;
        if (bm.R1()) {
            int R0 = bm.R0();
            if (yd2Var.c7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(R0 - bm.M(i + 50), bm.M(270.0f));
            yd2Var.g7 = min;
        } else {
            int parentWidth = yd2Var.getParentWidth();
            if (yd2Var.c7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - bm.M(i + 50), bm.M(270.0f));
            yd2Var.g7 = min;
        }
        yd2Var.v0(min, db7Var);
        yd2Var.setMessageObjectInternal(db7Var);
        int M = bm.M(70.0f);
        int i2 = yd2Var.mb;
        yd2Var.v0 = M + i2;
        if (yd2Var.I) {
            yd2Var.mb = i2 - bm.M(1.0f);
        }
        be9Var.getClass();
        if (db7Var.Q3()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        be9Var.o(min - bm.M(f), 3);
        if (!be9Var.p) {
            be9Var.n = be9Var.m;
            if (TextUtils.isEmpty(db7Var.z)) {
                be9Var.n = bm.M(12.0f) + be9Var.n;
            } else {
                be9Var.n = bm.M(8.0f) + be9Var.n;
            }
            int i3 = be9Var.o;
            if (i3 > yd2Var.g7) {
                yd2Var.g7 = i3;
            }
            int M2 = bm.M(6.0f) + yd2Var.S9;
            if (db7.c4(db7Var.k) && !db7Var.o4()) {
                M2 -= bm.M(3.0f);
            } else if (db7Var.Q3()) {
                M2 += bm.M(20.5f);
            }
            int extraTimeX = yd2Var.getExtraTimeX() + M2;
            if (!yd2Var.y2() && be9Var.r + extraTimeX >= yd2Var.g7) {
                be9Var.n = bm.M(12.0f) + be9Var.n;
                be9Var.k -= bm.M(12.0f);
            }
            yd2Var.v0 += be9Var.n;
        }
    }
}
