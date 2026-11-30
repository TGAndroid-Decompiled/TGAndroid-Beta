package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.tgnet.TLRPC;
public final class kc2 {
    public final fc2 a;
    public ic0 b;
    public mob c;
    public int d;
    public Drawable e;

    public kc2(fc2 fc2Var) {
        this.a = fc2Var;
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
        fc2 fc2Var = this.a;
        boolean I4 = fc2Var.Q5.I4();
        a77 a77Var = fc2Var.Q5;
        if (a77Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            if (a77Var.O3()) {
                drawable = xrb.O4;
            } else {
                drawable = xrb.P4;
            }
            if (this.e == null) {
                Resources resources = fc2Var.getContext().getResources();
                if (fc2Var.Q5.I4()) {
                    i5 = 2131231189;
                } else {
                    i5 = 2131231096;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (fc2Var.Q5.O3()) {
                i4 = xrb.Mb;
            } else {
                i4 = xrb.ud;
            }
            int v0 = xrb.v0(i4, fc2Var.dc);
            if (this.d != v0) {
                Drawable drawable3 = this.e;
                this.d = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (a77Var.O3()) {
            drawable = xrb.O4;
            if (fc2Var.Q5.I4()) {
                fc2Var.A2();
                drawable2 = fc2Var.b2("drawableMsgOutCallVideo");
            } else {
                if (fc2Var.A2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = fc2Var.b2(str);
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = fc2Var.Q5.k.action.reason;
            if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) {
                drawable = xrb.Q4;
            } else {
                drawable = xrb.P4;
            }
            if (fc2Var.A2()) {
                drawable2 = xrb.H4[I4 ? 1 : 0];
            } else {
                drawable2 = xrb.G4[I4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (fc2Var.Q5.O3()) {
            xrb.O2.setColor(xrb.v0(xrb.Wc, fc2Var.dc));
            TextPaint textPaint = xrb.S2;
            if (fc2Var.A2()) {
                i3 = xrb.ec;
            } else {
                i3 = xrb.jc;
            }
            textPaint.setColor(xrb.v0(i3, fc2Var.dc));
        } else {
            xrb.O2.setColor(xrb.v0(xrb.Vc, fc2Var.dc));
            TextPaint textPaint2 = xrb.S2;
            if (fc2Var.A2()) {
                i = xrb.fe;
            } else {
                i = xrb.ee;
            }
            textPaint2.setColor(xrb.v0(i, fc2Var.dc));
        }
        fc2Var.T9 = true;
        if (fc2Var.Q5.O3()) {
            M = hl.M(16.0f) + (fc2Var.d7 - fc2Var.b7);
        } else if (fc2Var.b3()) {
            M = hl.M(74.0f);
        } else {
            M = hl.M(25.0f);
        }
        fc2Var.S3 = M;
        if (xd6.a0) {
            M = jl9.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i6 = M;
        if (fc2Var.o2 != null) {
            canvas.save();
            canvas.translate(i6, hl.M(12.0f) + fc2Var.hb);
            fc2Var.o2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (fc2Var.e3 != null) {
            canvas.save();
            if (xd6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(hl.M(f) + i6, hl.M(37.0f) + fc2Var.hb);
            fc2Var.e3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            if (!xd6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(hl.M(6.0f) + hl.M(f2) + i6 + fc2Var.f3, hl.M(36.0f) + fc2Var.hb);
            this.b.g(canvas);
            canvas.translate(this.b.A + hl.M(5.0f), hl.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, xrb.S2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (xd6.a0 && (staticLayout = fc2Var.e3) != null) {
            i2 = staticLayout.getWidth() - drawable4.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        jf0.s((i6 + i2) - hl.M(1.0f), hl.M(37.0f) + fc2Var.hb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = fc2Var.J2[0];
        if (drawable6 != null && fc2Var.L2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = fc2Var.G;
        boolean z2 = fc2Var.F;
        if (!z) {
            if (!z2) {
                fc2Var.T3 = hl.M(18.5f);
            } else {
                fc2Var.T3 = hl.M(17.0f);
            }
        } else if (z2) {
            fc2Var.T3 = hl.M(18.0f);
        } else {
            fc2Var.T3 = hl.M(19.0f);
        }
        int i8 = fc2Var.S3;
        if (!xd6.a0) {
            i7 = fc2Var.b7 - hl.M(70.0f);
        }
        jf0.s(hl.M(!I4 ? 1 : 0) + i8 + i7, fc2Var.T3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.a77 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc2.b(a77, boolean):void");
    }
}
