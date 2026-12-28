package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
public final class td2 {
    public final od2 a;
    public he0 b;
    public qfe c;
    public int d;
    public Drawable e;

    public td2(od2 od2Var) {
        this.a = od2Var;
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
        od2 od2Var = this.a;
        boolean W4 = od2Var.W5.W4();
        xa7 xa7Var = od2Var.W5;
        if (xa7Var.k.action instanceof gcc) {
            if (xa7Var.b4()) {
                drawable = aje.I4;
            } else {
                drawable = aje.J4;
            }
            if (this.e == null) {
                Resources resources = od2Var.getContext().getResources();
                if (od2Var.W5.W4()) {
                    i5 = 2131231191;
                } else {
                    i5 = 2131231097;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (od2Var.W5.b4()) {
                i4 = aje.Gb;
            } else {
                i4 = aje.od;
            }
            int u0 = aje.u0(i4, od2Var.pc);
            if (this.d != u0) {
                Drawable drawable3 = this.e;
                this.d = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (xa7Var.b4()) {
            drawable = aje.I4;
            if (od2Var.W5.W4()) {
                od2Var.K2();
                drawable2 = od2Var.g2("drawableMsgOutCallVideo");
            } else {
                if (od2Var.K2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = od2Var.g2(str);
            }
        } else {
            xic xicVar = od2Var.W5.k.action.reason;
            if (!(xicVar instanceof bjc) && !(xicVar instanceof yic)) {
                drawable = aje.K4;
            } else {
                drawable = aje.J4;
            }
            if (od2Var.K2()) {
                drawable2 = aje.B4[W4 ? 1 : 0];
            } else {
                drawable2 = aje.A4[W4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (od2Var.W5.b4()) {
            aje.I2.setColor(aje.u0(aje.Qc, od2Var.pc));
            TextPaint textPaint = aje.M2;
            if (od2Var.K2()) {
                i3 = aje.Yb;
            } else {
                i3 = aje.dc;
            }
            textPaint.setColor(aje.u0(i3, od2Var.pc));
        } else {
            aje.I2.setColor(aje.u0(aje.Pc, od2Var.pc));
            TextPaint textPaint2 = aje.M2;
            if (od2Var.K2()) {
                i = aje.Zd;
            } else {
                i = aje.Yd;
            }
            textPaint2.setColor(aje.u0(i, od2Var.pc));
        }
        od2Var.ba = true;
        if (od2Var.W5.b4()) {
            M = nm.M(16.0f) + (od2Var.l7 - od2Var.j7);
        } else if (od2Var.o3()) {
            M = nm.M(74.0f);
        } else {
            M = nm.M(25.0f);
        }
        od2Var.Y3 = M;
        if (ki6.a0) {
            M = g59.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i6 = M;
        if (od2Var.r2 != null) {
            canvas.save();
            canvas.translate(i6, nm.M(12.0f) + od2Var.tb);
            od2Var.r2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (od2Var.k3 != null) {
            canvas.save();
            if (ki6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(nm.M(f) + i6, nm.M(37.0f) + od2Var.tb);
            od2Var.k3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            if (!ki6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(nm.M(6.0f) + nm.M(f2) + i6 + od2Var.l3, nm.M(36.0f) + od2Var.tb);
            this.b.g(canvas);
            canvas.translate(this.b.A + nm.M(5.0f), nm.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, aje.M2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (ki6.a0 && (staticLayout = od2Var.k3) != null) {
            i2 = staticLayout.getWidth() - drawable4.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        hh0.r((i6 + i2) - nm.M(1.0f), nm.M(37.0f) + od2Var.tb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = od2Var.M2[0];
        if (drawable6 != null && od2Var.O2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = od2Var.I;
        boolean z2 = od2Var.H;
        if (!z) {
            if (!z2) {
                od2Var.Z3 = nm.M(18.5f);
            } else {
                od2Var.Z3 = nm.M(17.0f);
            }
        } else if (z2) {
            od2Var.Z3 = nm.M(18.0f);
        } else {
            od2Var.Z3 = nm.M(19.0f);
        }
        int i8 = od2Var.Y3;
        if (!ki6.a0) {
            i7 = od2Var.j7 - nm.M(70.0f);
        }
        hh0.r(nm.M(!W4 ? 1 : 0) + i8 + i7, od2Var.Z3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.xa7 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td2.b(xa7, boolean):void");
    }
}
