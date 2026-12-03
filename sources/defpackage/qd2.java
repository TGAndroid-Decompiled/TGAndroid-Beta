package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.tgnet.TLRPC;
public final class qd2 {
    public final ld2 a;
    public fd0 b;
    public mqb c;
    public int d;
    public Drawable e;

    public qd2(ld2 ld2Var) {
        this.a = ld2Var;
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
        ld2 ld2Var = this.a;
        boolean I4 = ld2Var.T5.I4();
        s87 s87Var = ld2Var.T5;
        if (s87Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            if (s87Var.O3()) {
                drawable = wtb.O4;
            } else {
                drawable = wtb.P4;
            }
            if (this.e == null) {
                Resources resources = ld2Var.getContext().getResources();
                if (ld2Var.T5.I4()) {
                    i5 = 2131231189;
                } else {
                    i5 = 2131231096;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (ld2Var.T5.O3()) {
                i4 = wtb.Mb;
            } else {
                i4 = wtb.ud;
            }
            int v0 = wtb.v0(i4, ld2Var.gc);
            if (this.d != v0) {
                Drawable drawable3 = this.e;
                this.d = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (s87Var.O3()) {
            drawable = wtb.O4;
            if (ld2Var.T5.I4()) {
                ld2Var.A2();
                drawable2 = ld2Var.b2("drawableMsgOutCallVideo");
            } else {
                if (ld2Var.A2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = ld2Var.b2(str);
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = ld2Var.T5.k.action.reason;
            if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) {
                drawable = wtb.Q4;
            } else {
                drawable = wtb.P4;
            }
            if (ld2Var.A2()) {
                drawable2 = wtb.H4[I4 ? 1 : 0];
            } else {
                drawable2 = wtb.G4[I4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (ld2Var.T5.O3()) {
            wtb.O2.setColor(wtb.v0(wtb.Wc, ld2Var.gc));
            TextPaint textPaint = wtb.S2;
            if (ld2Var.A2()) {
                i3 = wtb.ec;
            } else {
                i3 = wtb.jc;
            }
            textPaint.setColor(wtb.v0(i3, ld2Var.gc));
        } else {
            wtb.O2.setColor(wtb.v0(wtb.Vc, ld2Var.gc));
            TextPaint textPaint2 = wtb.S2;
            if (ld2Var.A2()) {
                i = wtb.fe;
            } else {
                i = wtb.ee;
            }
            textPaint2.setColor(wtb.v0(i, ld2Var.gc));
        }
        ld2Var.W9 = true;
        if (ld2Var.T5.O3()) {
            M = ol.M(16.0f) + (ld2Var.g7 - ld2Var.e7);
        } else if (ld2Var.b3()) {
            M = ol.M(74.0f);
        } else {
            M = ol.M(25.0f);
        }
        ld2Var.V3 = M;
        if (of6.a0) {
            M = cn9.w(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i6 = M;
        if (ld2Var.o2 != null) {
            canvas.save();
            canvas.translate(i6, ol.M(12.0f) + ld2Var.kb);
            ld2Var.o2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (ld2Var.h3 != null) {
            canvas.save();
            if (of6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(ol.M(f) + i6, ol.M(37.0f) + ld2Var.kb);
            ld2Var.h3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            if (!of6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(ol.M(6.0f) + ol.M(f2) + i6 + ld2Var.i3, ol.M(36.0f) + ld2Var.kb);
            this.b.g(canvas);
            canvas.translate(this.b.A + ol.M(5.0f), ol.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, wtb.S2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (of6.a0 && (staticLayout = ld2Var.h3) != null) {
            i2 = staticLayout.getWidth() - drawable4.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        gg0.s((i6 + i2) - ol.M(1.0f), ol.M(37.0f) + ld2Var.kb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = ld2Var.J2[0];
        if (drawable6 != null && ld2Var.L2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = ld2Var.G;
        boolean z2 = ld2Var.F;
        if (!z) {
            if (!z2) {
                ld2Var.W3 = ol.M(18.5f);
            } else {
                ld2Var.W3 = ol.M(17.0f);
            }
        } else if (z2) {
            ld2Var.W3 = ol.M(18.0f);
        } else {
            ld2Var.W3 = ol.M(19.0f);
        }
        int i8 = ld2Var.V3;
        if (!of6.a0) {
            i7 = ld2Var.e7 - ol.M(70.0f);
        }
        gg0.s(ol.M(!I4 ? 1 : 0) + i8 + i7, ld2Var.W3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.s87 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd2.b(s87, boolean):void");
    }
}
