package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.tgnet.TLRPC;
public final class bg2 {
    public final wf2 a;
    public af0 b;
    public eod c;
    public int d;
    public Drawable e;

    public bg2(wf2 wf2Var) {
        this.a = wf2Var;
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
        wf2 wf2Var = this.a;
        boolean V4 = wf2Var.W5.V4();
        vh7 vh7Var = wf2Var.W5;
        if (vh7Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            if (vh7Var.a4()) {
                drawable = ord.I4;
            } else {
                drawable = ord.J4;
            }
            if (this.e == null) {
                Resources resources = wf2Var.getContext().getResources();
                if (wf2Var.W5.V4()) {
                    i5 = 2131231191;
                } else {
                    i5 = 2131231097;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (wf2Var.W5.a4()) {
                i4 = ord.Gb;
            } else {
                i4 = ord.od;
            }
            int u0 = ord.u0(i4, wf2Var.pc);
            if (this.d != u0) {
                Drawable drawable3 = this.e;
                this.d = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (vh7Var.a4()) {
            drawable = ord.I4;
            if (wf2Var.W5.V4()) {
                wf2Var.K2();
                drawable2 = wf2Var.g2("drawableMsgOutCallVideo");
            } else {
                if (wf2Var.K2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = wf2Var.g2(str);
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = wf2Var.W5.k.action.reason;
            if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) {
                drawable = ord.K4;
            } else {
                drawable = ord.J4;
            }
            if (wf2Var.K2()) {
                drawable2 = ord.B4[V4 ? 1 : 0];
            } else {
                drawable2 = ord.A4[V4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (wf2Var.W5.a4()) {
            ord.I2.setColor(ord.u0(ord.Qc, wf2Var.pc));
            TextPaint textPaint = ord.M2;
            if (wf2Var.K2()) {
                i3 = ord.Yb;
            } else {
                i3 = ord.dc;
            }
            textPaint.setColor(ord.u0(i3, wf2Var.pc));
        } else {
            ord.I2.setColor(ord.u0(ord.Pc, wf2Var.pc));
            TextPaint textPaint2 = ord.M2;
            if (wf2Var.K2()) {
                i = ord.Zd;
            } else {
                i = ord.Yd;
            }
            textPaint2.setColor(ord.u0(i, wf2Var.pc));
        }
        wf2Var.ba = true;
        if (wf2Var.W5.a4()) {
            M = an.M(16.0f) + (wf2Var.l7 - wf2Var.j7);
        } else if (wf2Var.o3()) {
            M = an.M(74.0f);
        } else {
            M = an.M(25.0f);
        }
        wf2Var.Y3 = M;
        if (qo6.a0) {
            M = de9.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i6 = M;
        if (wf2Var.r2 != null) {
            canvas.save();
            canvas.translate(i6, an.M(12.0f) + wf2Var.tb);
            wf2Var.r2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (wf2Var.k3 != null) {
            canvas.save();
            if (qo6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(an.M(f) + i6, an.M(37.0f) + wf2Var.tb);
            wf2Var.k3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            if (!qo6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(an.M(6.0f) + an.M(f2) + i6 + wf2Var.l3, an.M(36.0f) + wf2Var.tb);
            this.b.g(canvas);
            canvas.translate(this.b.A + an.M(5.0f), an.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, ord.M2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (qo6.a0 && (staticLayout = wf2Var.k3) != null) {
            i2 = staticLayout.getWidth() - drawable4.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        ai0.o((i6 + i2) - an.M(1.0f), an.M(37.0f) + wf2Var.tb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = wf2Var.M2[0];
        if (drawable6 != null && wf2Var.O2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = wf2Var.I;
        boolean z2 = wf2Var.H;
        if (!z) {
            if (!z2) {
                wf2Var.Z3 = an.M(18.5f);
            } else {
                wf2Var.Z3 = an.M(17.0f);
            }
        } else if (z2) {
            wf2Var.Z3 = an.M(18.0f);
        } else {
            wf2Var.Z3 = an.M(19.0f);
        }
        int i8 = wf2Var.Y3;
        if (!qo6.a0) {
            i7 = wf2Var.j7 - an.M(70.0f);
        }
        ai0.o(an.M(!V4 ? 1 : 0) + i8 + i7, wf2Var.Z3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.vh7 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg2.b(vh7, boolean):void");
    }
}
