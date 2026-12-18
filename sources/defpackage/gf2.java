package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.tgnet.TLRPC;
public final class gf2 {
    public final bf2 a;
    public ce0 b;
    public y2c c;
    public int d;
    public Drawable e;

    public gf2(bf2 bf2Var) {
        this.a = bf2Var;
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
        bf2 bf2Var = this.a;
        boolean O4 = bf2Var.W5.O4();
        ug7 ug7Var = bf2Var.W5;
        if (ug7Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            if (ug7Var.T3()) {
                drawable = j6c.I4;
            } else {
                drawable = j6c.J4;
            }
            if (this.e == null) {
                Resources resources = bf2Var.getContext().getResources();
                if (bf2Var.W5.O4()) {
                    i5 = 2131231190;
                } else {
                    i5 = 2131231096;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (bf2Var.W5.T3()) {
                i4 = j6c.Gb;
            } else {
                i4 = j6c.od;
            }
            int u0 = j6c.u0(i4, bf2Var.pc);
            if (this.d != u0) {
                Drawable drawable3 = this.e;
                this.d = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (ug7Var.T3()) {
            drawable = j6c.I4;
            if (bf2Var.W5.O4()) {
                bf2Var.B2();
                drawable2 = bf2Var.c2("drawableMsgOutCallVideo");
            } else {
                if (bf2Var.B2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = bf2Var.c2(str);
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = bf2Var.W5.k.action.reason;
            if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) {
                drawable = j6c.K4;
            } else {
                drawable = j6c.J4;
            }
            if (bf2Var.B2()) {
                drawable2 = j6c.B4[O4 ? 1 : 0];
            } else {
                drawable2 = j6c.A4[O4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (bf2Var.W5.T3()) {
            j6c.I2.setColor(j6c.u0(j6c.Qc, bf2Var.pc));
            TextPaint textPaint = j6c.M2;
            if (bf2Var.B2()) {
                i3 = j6c.Yb;
            } else {
                i3 = j6c.dc;
            }
            textPaint.setColor(j6c.u0(i3, bf2Var.pc));
        } else {
            j6c.I2.setColor(j6c.u0(j6c.Pc, bf2Var.pc));
            TextPaint textPaint2 = j6c.M2;
            if (bf2Var.B2()) {
                i = j6c.Zd;
            } else {
                i = j6c.Yd;
            }
            textPaint2.setColor(j6c.u0(i, bf2Var.pc));
        }
        bf2Var.ba = true;
        if (bf2Var.W5.T3()) {
            M = cm.M(16.0f) + (bf2Var.l7 - bf2Var.j7);
        } else if (bf2Var.f3()) {
            M = cm.M(74.0f);
        } else {
            M = cm.M(25.0f);
        }
        bf2Var.Y3 = M;
        if (on6.a0) {
            M = le9.w(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i6 = M;
        if (bf2Var.r2 != null) {
            canvas.save();
            canvas.translate(i6, cm.M(12.0f) + bf2Var.tb);
            bf2Var.r2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (bf2Var.k3 != null) {
            canvas.save();
            if (on6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(cm.M(f) + i6, cm.M(37.0f) + bf2Var.tb);
            bf2Var.k3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            if (!on6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(cm.M(6.0f) + cm.M(f2) + i6 + bf2Var.l3, cm.M(36.0f) + bf2Var.tb);
            this.b.g(canvas);
            canvas.translate(this.b.A + cm.M(5.0f), cm.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, j6c.M2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (on6.a0 && (staticLayout = bf2Var.k3) != null) {
            i2 = staticLayout.getWidth() - drawable4.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        ch0.r((i6 + i2) - cm.M(1.0f), cm.M(37.0f) + bf2Var.tb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = bf2Var.M2[0];
        if (drawable6 != null && bf2Var.O2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = bf2Var.I;
        boolean z2 = bf2Var.H;
        if (!z) {
            if (!z2) {
                bf2Var.Z3 = cm.M(18.5f);
            } else {
                bf2Var.Z3 = cm.M(17.0f);
            }
        } else if (z2) {
            bf2Var.Z3 = cm.M(18.0f);
        } else {
            bf2Var.Z3 = cm.M(19.0f);
        }
        int i8 = bf2Var.Y3;
        if (!on6.a0) {
            i7 = bf2Var.j7 - cm.M(70.0f);
        }
        ch0.r(cm.M(!O4 ? 1 : 0) + i8 + i7, bf2Var.Z3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.ug7 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf2.b(ug7, boolean):void");
    }
}
