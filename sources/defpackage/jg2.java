package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.tgnet.TLRPC;
public final class jg2 {
    public final eg2 a;
    public cf0 b;
    public z4c c;
    public int d;
    public Drawable e;

    public jg2(eg2 eg2Var) {
        this.a = eg2Var;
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
        eg2 eg2Var = this.a;
        boolean V4 = eg2Var.W5.V4();
        fi7 fi7Var = eg2Var.W5;
        if (fi7Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            if (fi7Var.a4()) {
                drawable = l8c.I4;
            } else {
                drawable = l8c.J4;
            }
            if (this.e == null) {
                Resources resources = eg2Var.getContext().getResources();
                if (eg2Var.W5.V4()) {
                    i5 = 2131231191;
                } else {
                    i5 = 2131231097;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (eg2Var.W5.a4()) {
                i4 = l8c.Gb;
            } else {
                i4 = l8c.od;
            }
            int u0 = l8c.u0(i4, eg2Var.pc);
            if (this.d != u0) {
                Drawable drawable3 = this.e;
                this.d = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (fi7Var.a4()) {
            drawable = l8c.I4;
            if (eg2Var.W5.V4()) {
                eg2Var.J2();
                drawable2 = eg2Var.f2("drawableMsgOutCallVideo");
            } else {
                if (eg2Var.J2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = eg2Var.f2(str);
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = eg2Var.W5.k.action.reason;
            if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) {
                drawable = l8c.K4;
            } else {
                drawable = l8c.J4;
            }
            if (eg2Var.J2()) {
                drawable2 = l8c.B4[V4 ? 1 : 0];
            } else {
                drawable2 = l8c.A4[V4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (eg2Var.W5.a4()) {
            l8c.I2.setColor(l8c.u0(l8c.Qc, eg2Var.pc));
            TextPaint textPaint = l8c.M2;
            if (eg2Var.J2()) {
                i3 = l8c.Yb;
            } else {
                i3 = l8c.dc;
            }
            textPaint.setColor(l8c.u0(i3, eg2Var.pc));
        } else {
            l8c.I2.setColor(l8c.u0(l8c.Pc, eg2Var.pc));
            TextPaint textPaint2 = l8c.M2;
            if (eg2Var.J2()) {
                i = l8c.Zd;
            } else {
                i = l8c.Yd;
            }
            textPaint2.setColor(l8c.u0(i, eg2Var.pc));
        }
        eg2Var.ba = true;
        if (eg2Var.W5.a4()) {
            M = cn.M(16.0f) + (eg2Var.l7 - eg2Var.j7);
        } else if (eg2Var.n3()) {
            M = cn.M(74.0f);
        } else {
            M = cn.M(25.0f);
        }
        eg2Var.Y3 = M;
        if (xo6.a0) {
            M = dg9.w(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i6 = M;
        if (eg2Var.r2 != null) {
            canvas.save();
            canvas.translate(i6, cn.M(12.0f) + eg2Var.tb);
            eg2Var.r2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (eg2Var.k3 != null) {
            canvas.save();
            if (xo6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(cn.M(f) + i6, cn.M(37.0f) + eg2Var.tb);
            eg2Var.k3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            if (!xo6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(cn.M(6.0f) + cn.M(f2) + i6 + eg2Var.l3, cn.M(36.0f) + eg2Var.tb);
            this.b.g(canvas);
            canvas.translate(this.b.A + cn.M(5.0f), cn.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, l8c.M2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (xo6.a0 && (staticLayout = eg2Var.k3) != null) {
            i2 = staticLayout.getWidth() - drawable4.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        di0.o((i6 + i2) - cn.M(1.0f), cn.M(37.0f) + eg2Var.tb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = eg2Var.M2[0];
        if (drawable6 != null && eg2Var.O2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = eg2Var.I;
        boolean z2 = eg2Var.H;
        if (!z) {
            if (!z2) {
                eg2Var.Z3 = cn.M(18.5f);
            } else {
                eg2Var.Z3 = cn.M(17.0f);
            }
        } else if (z2) {
            eg2Var.Z3 = cn.M(18.0f);
        } else {
            eg2Var.Z3 = cn.M(19.0f);
        }
        int i8 = eg2Var.Y3;
        if (!xo6.a0) {
            i7 = eg2Var.j7 - cn.M(70.0f);
        }
        di0.o(cn.M(!V4 ? 1 : 0) + i8 + i7, eg2Var.Z3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.fi7 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg2.b(fi7, boolean):void");
    }
}
