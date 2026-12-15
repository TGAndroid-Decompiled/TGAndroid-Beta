package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.tgnet.TLRPC;
public final class de2 {
    public final yd2 a;
    public rd0 b;
    public vub c;
    public int d;
    public Drawable e;

    public de2(yd2 yd2Var) {
        this.a = yd2Var;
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
        yd2 yd2Var = this.a;
        boolean L4 = yd2Var.T5.L4();
        bb7 bb7Var = yd2Var.T5;
        if (bb7Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            if (bb7Var.Q3()) {
                drawable = eyb.I4;
            } else {
                drawable = eyb.J4;
            }
            if (this.e == null) {
                Resources resources = yd2Var.getContext().getResources();
                if (yd2Var.T5.L4()) {
                    i5 = 2131231189;
                } else {
                    i5 = 2131231096;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (yd2Var.T5.Q3()) {
                i4 = eyb.Gb;
            } else {
                i4 = eyb.od;
            }
            int u0 = eyb.u0(i4, yd2Var.ic);
            if (this.d != u0) {
                Drawable drawable3 = this.e;
                this.d = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (bb7Var.Q3()) {
            drawable = eyb.I4;
            if (yd2Var.T5.L4()) {
                yd2Var.A2();
                drawable2 = yd2Var.b2("drawableMsgOutCallVideo");
            } else {
                if (yd2Var.A2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = yd2Var.b2(str);
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = yd2Var.T5.k.action.reason;
            if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) {
                drawable = eyb.K4;
            } else {
                drawable = eyb.J4;
            }
            if (yd2Var.A2()) {
                drawable2 = eyb.B4[L4 ? 1 : 0];
            } else {
                drawable2 = eyb.A4[L4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (yd2Var.T5.Q3()) {
            eyb.I2.setColor(eyb.u0(eyb.Qc, yd2Var.ic));
            TextPaint textPaint = eyb.M2;
            if (yd2Var.A2()) {
                i3 = eyb.Yb;
            } else {
                i3 = eyb.dc;
            }
            textPaint.setColor(eyb.u0(i3, yd2Var.ic));
        } else {
            eyb.I2.setColor(eyb.u0(eyb.Pc, yd2Var.ic));
            TextPaint textPaint2 = eyb.M2;
            if (yd2Var.A2()) {
                i = eyb.Zd;
            } else {
                i = eyb.Yd;
            }
            textPaint2.setColor(eyb.u0(i, yd2Var.ic));
        }
        yd2Var.Y9 = true;
        if (yd2Var.T5.Q3()) {
            M = bm.M(16.0f) + (yd2Var.i7 - yd2Var.g7);
        } else if (yd2Var.d3()) {
            M = bm.M(74.0f);
        } else {
            M = bm.M(25.0f);
        }
        yd2Var.V3 = M;
        if (ii6.a0) {
            M = qs9.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i6 = M;
        if (yd2Var.o2 != null) {
            canvas.save();
            canvas.translate(i6, bm.M(12.0f) + yd2Var.mb);
            yd2Var.o2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (yd2Var.h3 != null) {
            canvas.save();
            if (ii6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(bm.M(f) + i6, bm.M(37.0f) + yd2Var.mb);
            yd2Var.h3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            if (!ii6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(bm.M(6.0f) + bm.M(f2) + i6 + yd2Var.i3, bm.M(36.0f) + yd2Var.mb);
            this.b.g(canvas);
            canvas.translate(this.b.A + bm.M(5.0f), bm.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, eyb.M2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (ii6.a0 && (staticLayout = yd2Var.h3) != null) {
            i2 = staticLayout.getWidth() - drawable4.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        rg0.r((i6 + i2) - bm.M(1.0f), bm.M(37.0f) + yd2Var.mb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = yd2Var.J2[0];
        if (drawable6 != null && yd2Var.L2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = yd2Var.F;
        boolean z2 = yd2Var.E;
        if (!z) {
            if (!z2) {
                yd2Var.W3 = bm.M(18.5f);
            } else {
                yd2Var.W3 = bm.M(17.0f);
            }
        } else if (z2) {
            yd2Var.W3 = bm.M(18.0f);
        } else {
            yd2Var.W3 = bm.M(19.0f);
        }
        int i8 = yd2Var.V3;
        if (!ii6.a0) {
            i7 = yd2Var.g7 - bm.M(70.0f);
        }
        rg0.r(bm.M(!L4 ? 1 : 0) + i8 + i7, yd2Var.W3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.bb7 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de2.b(bb7, boolean):void");
    }
}
