package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class vc2 {
    public final md2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public vc2(md2 md2Var) {
        this.a = md2Var;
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
        float T1;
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
        md2 md2Var = this.a;
        td2 td2Var = md2Var.yb;
        int currentBackgroundRight = md2Var.getCurrentBackgroundRight() - md2Var.getCurrentBackgroundLeft();
        if (md2Var.G) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int M3 = pl.M(f3) + currentBackgroundRight;
        if (md2Var.R1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M4 = M3 - pl.M(i2 + 128);
        if (md2Var.M4 == null) {
            uc2 uc2Var = new uc2(this, md2Var, md2Var.H4);
            md2Var.M4 = uc2Var;
            u87 u87Var = md2Var.T5;
            TLRPC.Message message = u87Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && s8c.p(u87Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            uc2Var.y(z2, false);
            md2Var.M4.w(s8c.o(md2Var.T5), false);
            md2Var.M4.x(s8c.A(md2Var.T5), false);
        }
        if (md2Var.U8 != 0) {
            this.b = pl.T1(ep9.v(21.0f, i, M4), md2Var.g9, 1.0f - md2Var.getVideoTranscriptionProgress());
            T1 = pl.T1(pl.M(3.0f) + md2Var.K4, md2Var.h9 - pl.M(40.0f), 1.0f - md2Var.getVideoTranscriptionProgress());
            this.c = T1;
        } else {
            float v = ep9.v(21.0f, i, M4);
            u87 u87Var2 = md2Var.T5;
            if (u87Var2 != null && u87Var2.P3()) {
                M = (pl.M(28.0f) * f2) + (md2Var.getCurrentBackgroundLeft() - pl.M(40.0f));
            } else if (md2Var.v2()) {
                M = Math.min(md2Var.getPhotoImage().w() + pl.M(8.0f), md2Var.getCompactRight() - pl.M(32.0f));
            } else {
                M = (pl.M(8.0f) + md2Var.getCurrentBackgroundRight()) - (pl.M(40.0f) * f2);
            }
            this.b = pl.T1(v, M, 1.0f - md2Var.getVideoTranscriptionProgress());
            float f7 = md2Var.h7 + td2Var.j0;
            if (md2Var.K) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M5 = f7 - pl.M(28 - i3);
            ha9 ha9Var = md2Var.O;
            if (!ha9Var.p) {
                M5 -= ha9Var.i(td2Var.L1);
            }
            float T12 = pl.T1(M5, (md2Var.getMediaOffsetY() + (pl.M(44.0f) + md2Var.kb)) - pl.M(1.7f), md2Var.getVideoTranscriptionProgress()) + pl.M(1.7f);
            float M6 = pl.M(3.0f) + md2Var.K4;
            float M7 = T12 - pl.M(12.0f);
            if (md2Var.T5.P3()) {
                M2 = 0.0f;
            } else {
                M2 = pl.M(28.0f) * f2;
            }
            T1 = pl.T1(M6, M7 - M2, 1.0f - md2Var.getVideoTranscriptionProgress());
            this.c = T1;
        }
        uc2 uc2Var2 = md2Var.M4;
        int i6 = (int) this.b;
        int i7 = (int) T1;
        int W1 = pl.W1(1.0f - md2Var.getVideoTranscriptionProgress(), pl.M(30.0f), pl.M(32.0f));
        int W12 = pl.W1(1.0f - md2Var.getVideoTranscriptionProgress(), pl.M(24.0f), pl.M(32.0f));
        int W13 = pl.W1(1.0f - md2Var.getVideoTranscriptionProgress(), pl.M(8.0f), pl.M(16.0f));
        Rect rect = uc2Var2.u;
        if (W1 == rect.width() && W12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f8 = W1 / 2.0f;
            float f9 = W13;
            float f10 = W12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            uc2Var2.G = (float) ((Math.atan((f8 - f9) / f10) * 180.0d) / 3.141592653589793d);
            uc2Var2.H = (float) ((Math.atan(f8 / (f10 - f9)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + W1, i7 + W12);
        int min = Math.min(Math.min(W1, W12) / 2, W13);
        uc2Var2.E = min;
        uc2Var2.F = min << 1;
        uc2 uc2Var3 = md2Var.M4;
        if (md2Var.v2()) {
            i4 = wtb.Ta;
        } else {
            i4 = wtb.Zc;
        }
        int v0 = wtb.v0(i4, md2Var.gc);
        if (md2Var.T5.P3()) {
            i5 = wtb.Jc;
        } else {
            i5 = wtb.tk;
        }
        int v02 = wtb.v0(i5, md2Var.gc);
        if (md2Var.M1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = md2Var.getVideoTranscriptionProgress();
        }
        int f11 = mo2.f(videoTranscriptionProgress, v0, v02);
        wtb.v0(wtb.y6, md2Var.gc);
        md2Var.T5.O3();
        if (md2Var.M1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - md2Var.getVideoTranscriptionProgress();
        }
        l79 l79Var = uc2Var3.p;
        l79 l79Var2 = uc2Var3.n;
        if (uc2Var3.b != f11) {
            z = true;
        } else {
            z = false;
        }
        uc2Var3.b = f11;
        uc2Var3.c = f11;
        int o = mo2.o(f11, (int) (Color.alpha(f11) * 0.156f));
        uc2Var3.a = o;
        uc2Var3.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f11);
        if (wtb.I.o()) {
            f6 = 0.3f;
        } else {
            f6 = 0.2f;
        }
        uc2Var3.d = wtb.v(o, mo2.o(f11, (int) (alpha * f6)));
        Paint paint2 = uc2Var3.f;
        if (paint2 == null) {
            paint2 = new Paint();
            uc2Var3.f = paint2;
        }
        paint2.setColor(uc2Var3.a);
        uc2Var3.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || uc2Var3.q == null) {
            int M8 = pl.M(f4);
            int i8 = uc2Var3.d;
            fg0 i0 = wtb.i0(M8, M8, M8, M8, 0, i8, i8);
            uc2Var3.q = i0;
            i0.setCallback(uc2Var3.r);
        }
        if (z) {
            l79Var2.a0 = true;
            l79Var2.M(uc2Var3.c, "Artboard Outlines");
            l79Var2.j();
            l79Var2.F(true);
            l79Var2.R(0L);
            int alpha2 = Color.alpha(f11);
            uc2Var3.m = alpha2;
            l79Var2.setAlpha(alpha2);
            l79Var.a0 = true;
            l79Var.M(uc2Var3.c, "Artboard Outlines");
            l79Var.j();
            l79Var.F(true);
            l79Var.R(0L);
            int alpha3 = Color.alpha(f11);
            uc2Var3.o = alpha3;
            l79Var.setAlpha(alpha3);
        }
        if (uc2Var3.g == null) {
            Paint paint3 = new Paint(1);
            uc2Var3.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            uc2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        uc2Var3.g.setColor(f11);
        md2Var.M4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = pl.M(44.0f);
        md2 md2Var = this.a;
        canvas.translate(i, md2Var.getMediaOffsetY() + M + md2Var.kb + f);
        md2Var.O4.draw(canvas);
        canvas.restore();
        u87 u87Var = md2Var.T5;
        if (u87Var.D != 0 && u87Var.k.media_unread) {
            Paint paint = wtb.S1;
            if (u87Var.P3()) {
                i2 = wtb.tc;
            } else {
                i2 = wtb.re;
            }
            paint.setColor(wtb.v0(i2, md2Var.gc));
            canvas.drawCircle(pl.M(6.0f) + i + md2Var.Q4, md2Var.getMediaOffsetY() + pl.M(51.0f) + md2Var.kb, pl.M(3.0f), wtb.S1);
        }
    }

    public final void d(u87 u87Var, boolean z) {
        boolean z2;
        boolean z3;
        m87 m87Var;
        int M;
        p87 p87Var;
        md2 md2Var = this.a;
        ha9 ha9Var = md2Var.O;
        int i = 0;
        if (!md2Var.x6 && u87Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        md2Var.I9 = z2;
        if ((md2Var.k6 && !u87Var.P3() && (u87Var.Q1() < 0 || u87Var.Q1() == 2666000)) || (((u87Var.p3() && u87Var.A4()) || (u87Var.z3() && u87Var.k.fwd_from.from_id == null)) && ((m87Var = md2Var.M) == null || (m87Var.l & 4) != 0))) {
            z3 = true;
        } else {
            z3 = false;
        }
        md2Var.y9 = z3;
        if (pl.Q1()) {
            int Q0 = pl.Q0();
            if (md2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = Q0 - pl.M(i + 50);
            md2Var.e7 = Math.min(pl.M(270.0f), M);
        } else {
            int parentWidth = md2Var.getParentWidth();
            if (md2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - pl.M(i + 50);
            md2Var.e7 = Math.min(pl.M(270.0f), M);
        }
        if (md2Var.M != null) {
            md2Var.e7 = M;
        }
        int w0 = md2Var.w0(M, u87Var);
        md2Var.setMessageObjectInternal(u87Var);
        md2Var.v0 = pl.M(82.0f) + md2Var.kb;
        if (pl.M(76.0f) + w0 >= (md2Var.e7 - md2Var.Q9) - pl.M(12.0f)) {
            md2Var.v0 = pl.M(14.0f) + md2Var.v0;
        }
        if (md2Var.M != null && (p87Var = md2Var.L) != null && p87Var.d.size() > 1) {
            if ((md2Var.M.l & 4) == 0) {
                md2Var.v0 -= pl.M(6.0f);
                md2Var.X1 -= pl.M(6.0f);
            }
            if ((md2Var.M.l & 8) == 0) {
                md2Var.v0 -= pl.M(6.0f);
            }
        }
        if (md2Var.J) {
            md2Var.kb -= pl.M(1.0f);
        }
        ha9Var.getClass();
        ha9Var.o(M - pl.M(24.0f), 3);
        if (!ha9Var.p) {
            ha9Var.n = pl.M(12.0f) + ha9Var.m;
            md2Var.Z2(u87Var);
            int i2 = ha9Var.o;
            if (i2 > md2Var.e7) {
                md2Var.e7 = i2;
            }
            if (pl.M(24.0f) + ha9Var.r + md2Var.Q9 > md2Var.e7) {
                ha9Var.n = pl.M(12.0f) + ha9Var.n;
                ha9Var.k -= pl.M(12.0f);
            }
            if (!u87Var.G0 && u87Var.z != null) {
                ha9Var.k = pl.M(14.0f) + ha9Var.k;
            }
            md2Var.v0 += ha9Var.n;
        }
    }

    public final void e(u87 u87Var, boolean z) {
        int min;
        float f;
        md2 md2Var = this.a;
        ha9 ha9Var = md2Var.O;
        boolean z2 = true;
        md2Var.I9 = !md2Var.x6;
        int i = 0;
        if ((!md2Var.k6 || u87Var.P3() || (u87Var.Q1() >= 0 && u87Var.Q1() != 2666000)) && ((!u87Var.p3() || !u87Var.A4()) && ((!u87Var.z3() || u87Var.k.fwd_from.from_id != null) && (!md2Var.b7 || u87Var.P3() || (!md2Var.o6 && (!md2Var.p6 || !md2Var.Z6)))))) {
            z2 = false;
        }
        md2Var.y9 = z2;
        if (pl.Q1()) {
            int Q0 = pl.Q0();
            if (md2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(Q0 - pl.M(i + 50), pl.M(270.0f));
            md2Var.e7 = min;
        } else {
            int parentWidth = md2Var.getParentWidth();
            if (md2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - pl.M(i + 50), pl.M(270.0f));
            md2Var.e7 = min;
        }
        md2Var.w0(min, u87Var);
        md2Var.setMessageObjectInternal(u87Var);
        int M = pl.M(70.0f);
        int i2 = md2Var.kb;
        md2Var.v0 = M + i2;
        if (md2Var.J) {
            md2Var.kb = i2 - pl.M(1.0f);
        }
        ha9Var.getClass();
        if (u87Var.P3()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        ha9Var.o(min - pl.M(f), 3);
        if (!ha9Var.p) {
            ha9Var.n = ha9Var.m;
            if (TextUtils.isEmpty(u87Var.z)) {
                ha9Var.n = pl.M(12.0f) + ha9Var.n;
            } else {
                ha9Var.n = pl.M(8.0f) + ha9Var.n;
            }
            int i3 = ha9Var.o;
            if (i3 > md2Var.e7) {
                md2Var.e7 = i3;
            }
            int M2 = pl.M(6.0f) + md2Var.Q9;
            if (u87.b4(u87Var.k) && !u87Var.n4()) {
                M2 -= pl.M(3.0f);
            } else if (u87Var.P3()) {
                M2 += pl.M(20.5f);
            }
            int extraTimeX = md2Var.getExtraTimeX() + M2;
            if (!md2Var.y2() && ha9Var.r + extraTimeX >= md2Var.e7) {
                ha9Var.n = pl.M(12.0f) + ha9Var.n;
                ha9Var.k -= pl.M(12.0f);
            }
            md2Var.v0 += ha9Var.n;
        }
    }
}
