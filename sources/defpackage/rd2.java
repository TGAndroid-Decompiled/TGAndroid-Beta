package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.tgnet.TLRPC;
public final class rd2 {
    public final md2 a;
    public gd0 b;
    public nqb c;
    public int d;
    public Drawable e;

    public rd2(md2 md2Var) {
        this.a = md2Var;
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
        md2 md2Var = this.a;
        boolean J4 = md2Var.T5.J4();
        u87 u87Var = md2Var.T5;
        if (u87Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            if (u87Var.P3()) {
                drawable = wtb.O4;
            } else {
                drawable = wtb.P4;
            }
            if (this.e == null) {
                Resources resources = md2Var.getContext().getResources();
                if (md2Var.T5.J4()) {
                    i5 = 2131231189;
                } else {
                    i5 = 2131231096;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (md2Var.T5.P3()) {
                i4 = wtb.Mb;
            } else {
                i4 = wtb.ud;
            }
            int v0 = wtb.v0(i4, md2Var.gc);
            if (this.d != v0) {
                Drawable drawable3 = this.e;
                this.d = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (u87Var.P3()) {
            drawable = wtb.O4;
            if (md2Var.T5.J4()) {
                md2Var.A2();
                drawable2 = md2Var.b2("drawableMsgOutCallVideo");
            } else {
                if (md2Var.A2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = md2Var.b2(str);
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = md2Var.T5.k.action.reason;
            if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) {
                drawable = wtb.Q4;
            } else {
                drawable = wtb.P4;
            }
            if (md2Var.A2()) {
                drawable2 = wtb.H4[J4 ? 1 : 0];
            } else {
                drawable2 = wtb.G4[J4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (md2Var.T5.P3()) {
            wtb.O2.setColor(wtb.v0(wtb.Wc, md2Var.gc));
            TextPaint textPaint = wtb.S2;
            if (md2Var.A2()) {
                i3 = wtb.ec;
            } else {
                i3 = wtb.jc;
            }
            textPaint.setColor(wtb.v0(i3, md2Var.gc));
        } else {
            wtb.O2.setColor(wtb.v0(wtb.Vc, md2Var.gc));
            TextPaint textPaint2 = wtb.S2;
            if (md2Var.A2()) {
                i = wtb.fe;
            } else {
                i = wtb.ee;
            }
            textPaint2.setColor(wtb.v0(i, md2Var.gc));
        }
        md2Var.W9 = true;
        if (md2Var.T5.P3()) {
            M = pl.M(16.0f) + (md2Var.g7 - md2Var.e7);
        } else if (md2Var.b3()) {
            M = pl.M(74.0f);
        } else {
            M = pl.M(25.0f);
        }
        md2Var.V3 = M;
        if (qf6.a0) {
            M = ep9.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i6 = M;
        if (md2Var.o2 != null) {
            canvas.save();
            canvas.translate(i6, pl.M(12.0f) + md2Var.kb);
            md2Var.o2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (md2Var.h3 != null) {
            canvas.save();
            if (qf6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(pl.M(f) + i6, pl.M(37.0f) + md2Var.kb);
            md2Var.h3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            if (!qf6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(pl.M(6.0f) + pl.M(f2) + i6 + md2Var.i3, pl.M(36.0f) + md2Var.kb);
            this.b.g(canvas);
            canvas.translate(this.b.A + pl.M(5.0f), pl.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, wtb.S2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (qf6.a0 && (staticLayout = md2Var.h3) != null) {
            i2 = staticLayout.getWidth() - drawable4.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        hg0.s((i6 + i2) - pl.M(1.0f), pl.M(37.0f) + md2Var.kb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = md2Var.J2[0];
        if (drawable6 != null && md2Var.L2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = md2Var.G;
        boolean z2 = md2Var.F;
        if (!z) {
            if (!z2) {
                md2Var.W3 = pl.M(18.5f);
            } else {
                md2Var.W3 = pl.M(17.0f);
            }
        } else if (z2) {
            md2Var.W3 = pl.M(18.0f);
        } else {
            md2Var.W3 = pl.M(19.0f);
        }
        int i8 = md2Var.V3;
        if (!qf6.a0) {
            i7 = md2Var.e7 - pl.M(70.0f);
        }
        hg0.s(pl.M(!J4 ? 1 : 0) + i8 + i7, md2Var.W3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.u87 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd2.b(u87, boolean):void");
    }
}
