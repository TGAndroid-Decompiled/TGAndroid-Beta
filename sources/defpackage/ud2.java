package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
public final class ud2 {
    public final pd2 a;
    public he0 b;
    public mie c;
    public int d;
    public Drawable e;

    public ud2(pd2 pd2Var) {
        this.a = pd2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        String str;
        int i;
        int M;
        int i2;
        StaticLayout staticLayout;
        float f;
        int i3;
        int i4;
        int i5;
        pd2 pd2Var = this.a;
        boolean X4 = pd2Var.W5.X4();
        dc7 dc7Var = pd2Var.W5;
        if (dc7Var.k.action instanceof yec) {
            if (dc7Var.c4()) {
                drawable = yle.I4;
            } else {
                drawable = yle.J4;
            }
            if (this.e == null) {
                Resources resources = pd2Var.getContext().getResources();
                if (pd2Var.W5.X4()) {
                    i5 = 2131231191;
                } else {
                    i5 = 2131231097;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (pd2Var.W5.c4()) {
                i4 = yle.Gb;
            } else {
                i4 = yle.od;
            }
            int u0 = yle.u0(i4, pd2Var.Dc);
            if (this.d != u0) {
                Drawable drawable3 = this.e;
                this.d = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (dc7Var.c4()) {
            drawable = yle.I4;
            if (pd2Var.W5.X4()) {
                pd2Var.M2();
                drawable2 = pd2Var.i2("drawableMsgOutCallVideo");
            } else {
                if (pd2Var.M2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = pd2Var.i2(str);
            }
        } else {
            plc plcVar = pd2Var.W5.k.action.reason;
            if (!(plcVar instanceof tlc) && !(plcVar instanceof qlc)) {
                drawable = yle.K4;
            } else {
                drawable = yle.J4;
            }
            if (pd2Var.M2()) {
                drawable2 = yle.B4[X4 ? 1 : 0];
            } else {
                drawable2 = yle.A4[X4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (pd2Var.W5.c4()) {
            yle.I2.setColor(yle.u0(yle.Qc, pd2Var.Dc));
            TextPaint textPaint = yle.M2;
            if (pd2Var.M2()) {
                i3 = yle.Yb;
            } else {
                i3 = yle.dc;
            }
            textPaint.setColor(yle.u0(i3, pd2Var.Dc));
        } else {
            yle.I2.setColor(yle.u0(yle.Pc, pd2Var.Dc));
            TextPaint textPaint2 = yle.M2;
            if (pd2Var.M2()) {
                i = yle.Zd;
            } else {
                i = yle.Yd;
            }
            textPaint2.setColor(yle.u0(i, pd2Var.Dc));
        }
        pd2Var.oa = true;
        if (pd2Var.W5.c4()) {
            M = nm.M(16.0f) + (pd2Var.l7 - pd2Var.j7);
        } else if (pd2Var.q3()) {
            M = nm.M(74.0f);
        } else {
            M = nm.M(25.0f);
        }
        pd2Var.Y3 = M;
        if (fj6.a0) {
            M = y69.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i6 = M;
        if (pd2Var.r2 != null) {
            canvas.save();
            canvas.translate(i6, nm.M(12.0f) + pd2Var.Gb);
            pd2Var.r2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (pd2Var.k3 != null) {
            canvas.save();
            if (fj6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(nm.M(f) + i6, nm.M(37.0f) + pd2Var.Gb);
            pd2Var.k3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            if (!fj6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(nm.M(6.0f) + nm.M(f2) + i6 + pd2Var.l3, nm.M(36.0f) + pd2Var.Gb);
            this.b.g(canvas);
            canvas.translate(this.b.A + nm.M(5.0f), nm.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, yle.M2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (fj6.a0 && (staticLayout = pd2Var.k3) != null) {
            i2 = staticLayout.getWidth() - drawable4.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        hh0.r((i6 + i2) - nm.M(1.0f), nm.M(37.0f) + pd2Var.Gb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = pd2Var.M2[0];
        if (drawable6 != null && pd2Var.O2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = pd2Var.I;
        boolean z2 = pd2Var.H;
        if (!z) {
            if (!z2) {
                pd2Var.Z3 = nm.M(18.5f);
            } else {
                pd2Var.Z3 = nm.M(17.0f);
            }
        } else if (z2) {
            pd2Var.Z3 = nm.M(18.0f);
        } else {
            pd2Var.Z3 = nm.M(19.0f);
        }
        int i8 = pd2Var.Y3;
        if (!fj6.a0) {
            i7 = pd2Var.j7 - nm.M(70.0f);
        }
        hh0.r(nm.M(!X4 ? 1 : 0) + i8 + i7, pd2Var.Z3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.dc7 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud2.b(dc7, boolean):void");
    }
}
