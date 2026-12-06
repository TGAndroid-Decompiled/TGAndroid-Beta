package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.tgnet.TLRPC;
public final class vd2 {
    public final qd2 a;
    public ld0 b;
    public hsb c;
    public int d;
    public Drawable e;

    public vd2(qd2 qd2Var) {
        this.a = qd2Var;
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
        qd2 qd2Var = this.a;
        boolean J4 = qd2Var.S5.J4();
        k97 k97Var = qd2Var.S5;
        if (k97Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            if (k97Var.P3()) {
                drawable = svb.O4;
            } else {
                drawable = svb.P4;
            }
            if (this.e == null) {
                Resources resources = qd2Var.getContext().getResources();
                if (qd2Var.S5.J4()) {
                    i5 = 2131231189;
                } else {
                    i5 = 2131231096;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (qd2Var.S5.P3()) {
                i4 = svb.Mb;
            } else {
                i4 = svb.ud;
            }
            int w0 = svb.w0(i4, qd2Var.fc);
            if (this.d != w0) {
                Drawable drawable3 = this.e;
                this.d = w0;
                drawable3.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (k97Var.P3()) {
            drawable = svb.O4;
            if (qd2Var.S5.J4()) {
                qd2Var.y2();
                drawable2 = qd2Var.a2("drawableMsgOutCallVideo");
            } else {
                if (qd2Var.y2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = qd2Var.a2(str);
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = qd2Var.S5.k.action.reason;
            if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) {
                drawable = svb.Q4;
            } else {
                drawable = svb.P4;
            }
            if (qd2Var.y2()) {
                drawable2 = svb.H4[J4 ? 1 : 0];
            } else {
                drawable2 = svb.G4[J4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (qd2Var.S5.P3()) {
            svb.O2.setColor(svb.w0(svb.Wc, qd2Var.fc));
            TextPaint textPaint = svb.S2;
            if (qd2Var.y2()) {
                i3 = svb.ec;
            } else {
                i3 = svb.jc;
            }
            textPaint.setColor(svb.w0(i3, qd2Var.fc));
        } else {
            svb.O2.setColor(svb.w0(svb.Vc, qd2Var.fc));
            TextPaint textPaint2 = svb.S2;
            if (qd2Var.y2()) {
                i = svb.fe;
            } else {
                i = svb.ee;
            }
            textPaint2.setColor(svb.w0(i, qd2Var.fc));
        }
        qd2Var.V9 = true;
        if (qd2Var.S5.P3()) {
            M = ul.M(16.0f) + (qd2Var.f7 - qd2Var.d7);
        } else if (qd2Var.Z2()) {
            M = ul.M(74.0f);
        } else {
            M = ul.M(25.0f);
        }
        qd2Var.U3 = M;
        if (fg6.a0) {
            M = to9.w(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i6 = M;
        if (qd2Var.n2 != null) {
            canvas.save();
            canvas.translate(i6, ul.M(12.0f) + qd2Var.jb);
            qd2Var.n2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (qd2Var.g3 != null) {
            canvas.save();
            if (fg6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(ul.M(f) + i6, ul.M(37.0f) + qd2Var.jb);
            qd2Var.g3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            if (!fg6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(ul.M(6.0f) + ul.M(f2) + i6 + qd2Var.h3, ul.M(36.0f) + qd2Var.jb);
            this.b.g(canvas);
            canvas.translate(this.b.A + ul.M(5.0f), ul.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, svb.S2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (fg6.a0 && (staticLayout = qd2Var.g3) != null) {
            i2 = staticLayout.getWidth() - drawable4.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        mg0.s((i6 + i2) - ul.M(1.0f), ul.M(37.0f) + qd2Var.jb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = qd2Var.I2[0];
        if (drawable6 != null && qd2Var.K2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = qd2Var.F;
        boolean z2 = qd2Var.E;
        if (!z) {
            if (!z2) {
                qd2Var.V3 = ul.M(18.5f);
            } else {
                qd2Var.V3 = ul.M(17.0f);
            }
        } else if (z2) {
            qd2Var.V3 = ul.M(18.0f);
        } else {
            qd2Var.V3 = ul.M(19.0f);
        }
        int i8 = qd2Var.U3;
        if (!fg6.a0) {
            i7 = qd2Var.d7 - ul.M(70.0f);
        }
        mg0.s(ul.M(!J4 ? 1 : 0) + i8 + i7, qd2Var.V3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.k97 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.b(k97, boolean):void");
    }
}
