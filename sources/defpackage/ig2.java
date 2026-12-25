package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.tgnet.TLRPC;
public final class ig2 {
    public final dg2 a;
    public cf0 b;
    public t3c c;
    public int d;
    public Drawable e;

    public ig2(dg2 dg2Var) {
        this.a = dg2Var;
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
        dg2 dg2Var = this.a;
        boolean V4 = dg2Var.W5.V4();
        qh7 qh7Var = dg2Var.W5;
        if (qh7Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            if (qh7Var.a4()) {
                drawable = d7c.I4;
            } else {
                drawable = d7c.J4;
            }
            if (this.e == null) {
                Resources resources = dg2Var.getContext().getResources();
                if (dg2Var.W5.V4()) {
                    i5 = 2131231191;
                } else {
                    i5 = 2131231097;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (dg2Var.W5.a4()) {
                i4 = d7c.Gb;
            } else {
                i4 = d7c.od;
            }
            int u0 = d7c.u0(i4, dg2Var.pc);
            if (this.d != u0) {
                Drawable drawable3 = this.e;
                this.d = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (qh7Var.a4()) {
            drawable = d7c.I4;
            if (dg2Var.W5.V4()) {
                dg2Var.J2();
                drawable2 = dg2Var.f2("drawableMsgOutCallVideo");
            } else {
                if (dg2Var.J2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = dg2Var.f2(str);
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = dg2Var.W5.k.action.reason;
            if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) {
                drawable = d7c.K4;
            } else {
                drawable = d7c.J4;
            }
            if (dg2Var.J2()) {
                drawable2 = d7c.B4[V4 ? 1 : 0];
            } else {
                drawable2 = d7c.A4[V4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (dg2Var.W5.a4()) {
            d7c.I2.setColor(d7c.u0(d7c.Qc, dg2Var.pc));
            TextPaint textPaint = d7c.M2;
            if (dg2Var.J2()) {
                i3 = d7c.Yb;
            } else {
                i3 = d7c.dc;
            }
            textPaint.setColor(d7c.u0(i3, dg2Var.pc));
        } else {
            d7c.I2.setColor(d7c.u0(d7c.Pc, dg2Var.pc));
            TextPaint textPaint2 = d7c.M2;
            if (dg2Var.J2()) {
                i = d7c.Zd;
            } else {
                i = d7c.Yd;
            }
            textPaint2.setColor(d7c.u0(i, dg2Var.pc));
        }
        dg2Var.ba = true;
        if (dg2Var.W5.a4()) {
            M = cn.M(16.0f) + (dg2Var.l7 - dg2Var.j7);
        } else if (dg2Var.n3()) {
            M = cn.M(74.0f);
        } else {
            M = cn.M(25.0f);
        }
        dg2Var.Y3 = M;
        if (uo6.a0) {
            M = hd9.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i6 = M;
        if (dg2Var.r2 != null) {
            canvas.save();
            canvas.translate(i6, cn.M(12.0f) + dg2Var.tb);
            dg2Var.r2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (dg2Var.k3 != null) {
            canvas.save();
            if (uo6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(cn.M(f) + i6, cn.M(37.0f) + dg2Var.tb);
            dg2Var.k3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            if (!uo6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(cn.M(6.0f) + cn.M(f2) + i6 + dg2Var.l3, cn.M(36.0f) + dg2Var.tb);
            this.b.g(canvas);
            canvas.translate(this.b.A + cn.M(5.0f), cn.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, d7c.M2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (uo6.a0 && (staticLayout = dg2Var.k3) != null) {
            i2 = staticLayout.getWidth() - drawable4.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        di0.o((i6 + i2) - cn.M(1.0f), cn.M(37.0f) + dg2Var.tb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = dg2Var.M2[0];
        if (drawable6 != null && dg2Var.O2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = dg2Var.I;
        boolean z2 = dg2Var.H;
        if (!z) {
            if (!z2) {
                dg2Var.Z3 = cn.M(18.5f);
            } else {
                dg2Var.Z3 = cn.M(17.0f);
            }
        } else if (z2) {
            dg2Var.Z3 = cn.M(18.0f);
        } else {
            dg2Var.Z3 = cn.M(19.0f);
        }
        int i8 = dg2Var.Y3;
        if (!uo6.a0) {
            i7 = dg2Var.j7 - cn.M(70.0f);
        }
        di0.o(cn.M(!V4 ? 1 : 0) + i8 + i7, dg2Var.Z3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.qh7 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig2.b(qh7, boolean):void");
    }
}
