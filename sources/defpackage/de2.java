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
    public dxb c;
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
        boolean T4 = yd2Var.T5.T4();
        fc7 fc7Var = yd2Var.T5;
        if (fc7Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            if (fc7Var.Y3()) {
                drawable = p0c.I4;
            } else {
                drawable = p0c.J4;
            }
            if (this.e == null) {
                Resources resources = yd2Var.getContext().getResources();
                if (yd2Var.T5.T4()) {
                    i5 = 2131231190;
                } else {
                    i5 = 2131231096;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (yd2Var.T5.Y3()) {
                i4 = p0c.Gb;
            } else {
                i4 = p0c.od;
            }
            int u0 = p0c.u0(i4, yd2Var.ic);
            if (this.d != u0) {
                Drawable drawable3 = this.e;
                this.d = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (fc7Var.Y3()) {
            drawable = p0c.I4;
            if (yd2Var.T5.T4()) {
                yd2Var.J2();
                drawable2 = yd2Var.f2("drawableMsgOutCallVideo");
            } else {
                if (yd2Var.J2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = yd2Var.f2(str);
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = yd2Var.T5.k.action.reason;
            if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) {
                drawable = p0c.K4;
            } else {
                drawable = p0c.J4;
            }
            if (yd2Var.J2()) {
                drawable2 = p0c.B4[T4 ? 1 : 0];
            } else {
                drawable2 = p0c.A4[T4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (yd2Var.T5.Y3()) {
            p0c.I2.setColor(p0c.u0(p0c.Qc, yd2Var.ic));
            TextPaint textPaint = p0c.M2;
            if (yd2Var.J2()) {
                i3 = p0c.Yb;
            } else {
                i3 = p0c.dc;
            }
            textPaint.setColor(p0c.u0(i3, yd2Var.ic));
        } else {
            p0c.I2.setColor(p0c.u0(p0c.Pc, yd2Var.ic));
            TextPaint textPaint2 = p0c.M2;
            if (yd2Var.J2()) {
                i = p0c.Zd;
            } else {
                i = p0c.Yd;
            }
            textPaint2.setColor(p0c.u0(i, yd2Var.ic));
        }
        yd2Var.Y9 = true;
        if (yd2Var.T5.Y3()) {
            M = bm.M(16.0f) + (yd2Var.i7 - yd2Var.g7);
        } else if (yd2Var.m3()) {
            M = bm.M(74.0f);
        } else {
            M = bm.M(25.0f);
        }
        yd2Var.V3 = M;
        if (wi6.a0) {
            M = nu9.w(12.0f, drawable5.getIntrinsicWidth(), M);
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
            if (wi6.a0) {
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
            if (!wi6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(bm.M(6.0f) + bm.M(f2) + i6 + yd2Var.i3, bm.M(36.0f) + yd2Var.mb);
            this.b.g(canvas);
            canvas.translate(this.b.A + bm.M(5.0f), bm.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, p0c.M2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (wi6.a0 && (staticLayout = yd2Var.h3) != null) {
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
        if (!wi6.a0) {
            i7 = yd2Var.g7 - bm.M(70.0f);
        }
        rg0.r(bm.M(!T4 ? 1 : 0) + i8 + i7, yd2Var.W3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.fc7 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de2.b(fc7, boolean):void");
    }
}
