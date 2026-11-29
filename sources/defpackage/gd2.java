package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.tgnet.TLRPC;
public final class gd2 {
    public final bd2 a;
    public id0 b;
    public qnb c;
    public int d;
    public Drawable e;

    public gd2(bd2 bd2Var) {
        this.a = bd2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        String str;
        int i;
        int L;
        int i2;
        StaticLayout staticLayout;
        float f;
        int i3;
        int i4;
        int i5;
        bd2 bd2Var = this.a;
        boolean I4 = bd2Var.Q5.I4();
        s67 s67Var = bd2Var.Q5;
        if (s67Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            if (s67Var.O3()) {
                drawable = brb.O4;
            } else {
                drawable = brb.P4;
            }
            if (this.e == null) {
                Resources resources = bd2Var.getContext().getResources();
                if (bd2Var.Q5.I4()) {
                    i5 = 2131231187;
                } else {
                    i5 = 2131231094;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (bd2Var.Q5.O3()) {
                i4 = brb.Mb;
            } else {
                i4 = brb.ud;
            }
            int v0 = brb.v0(i4, bd2Var.dc);
            if (this.d != v0) {
                Drawable drawable3 = this.e;
                this.d = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (s67Var.O3()) {
            drawable = brb.O4;
            if (bd2Var.Q5.I4()) {
                bd2Var.A2();
                drawable2 = bd2Var.b2("drawableMsgOutCallVideo");
            } else {
                if (bd2Var.A2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = bd2Var.b2(str);
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = bd2Var.Q5.k.action.reason;
            if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) {
                drawable = brb.Q4;
            } else {
                drawable = brb.P4;
            }
            if (bd2Var.A2()) {
                drawable2 = brb.H4[I4 ? 1 : 0];
            } else {
                drawable2 = brb.G4[I4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (bd2Var.Q5.O3()) {
            brb.O2.setColor(brb.v0(brb.Wc, bd2Var.dc));
            TextPaint textPaint = brb.S2;
            if (bd2Var.A2()) {
                i3 = brb.ec;
            } else {
                i3 = brb.jc;
            }
            textPaint.setColor(brb.v0(i3, bd2Var.dc));
        } else {
            brb.O2.setColor(brb.v0(brb.Vc, bd2Var.dc));
            TextPaint textPaint2 = brb.S2;
            if (bd2Var.A2()) {
                i = brb.fe;
            } else {
                i = brb.ee;
            }
            textPaint2.setColor(brb.v0(i, bd2Var.dc));
        }
        bd2Var.T9 = true;
        if (bd2Var.Q5.O3()) {
            L = hm.L(16.0f) + (bd2Var.d7 - bd2Var.b7);
        } else if (bd2Var.b3()) {
            L = hm.L(74.0f);
        } else {
            L = hm.L(25.0f);
        }
        bd2Var.S3 = L;
        if (nd6.a0) {
            L = mk9.w(12.0f, drawable5.getIntrinsicWidth(), L);
        }
        int i6 = L;
        if (bd2Var.o2 != null) {
            canvas.save();
            canvas.translate(i6, hm.L(12.0f) + bd2Var.hb);
            bd2Var.o2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (bd2Var.e3 != null) {
            canvas.save();
            if (nd6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(hm.L(f) + i6, hm.L(37.0f) + bd2Var.hb);
            bd2Var.e3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            if (!nd6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(hm.L(6.0f) + hm.L(f2) + i6 + bd2Var.f3, hm.L(36.0f) + bd2Var.hb);
            this.b.g(canvas);
            canvas.translate(this.b.A + hm.L(5.0f), hm.L(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, brb.S2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (nd6.a0 && (staticLayout = bd2Var.e3) != null) {
            i2 = staticLayout.getWidth() - drawable4.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        jg0.s((i6 + i2) - hm.L(1.0f), hm.L(37.0f) + bd2Var.hb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = bd2Var.J2[0];
        if (drawable6 != null && bd2Var.L2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = bd2Var.G;
        boolean z2 = bd2Var.F;
        if (!z) {
            if (!z2) {
                bd2Var.T3 = hm.L(18.5f);
            } else {
                bd2Var.T3 = hm.L(17.0f);
            }
        } else if (z2) {
            bd2Var.T3 = hm.L(18.0f);
        } else {
            bd2Var.T3 = hm.L(19.0f);
        }
        int i8 = bd2Var.S3;
        if (!nd6.a0) {
            i7 = bd2Var.b7 - hm.L(70.0f);
        }
        jg0.s(hm.L(!I4 ? 1 : 0) + i8 + i7, bd2Var.T3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.s67 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd2.b(s67, boolean):void");
    }
}
