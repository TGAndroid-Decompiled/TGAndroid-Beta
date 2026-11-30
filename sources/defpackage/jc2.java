package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.tgnet.TLRPC;
public final class jc2 {
    public final ec2 a;
    public ic0 b;
    public enb c;
    public int d;
    public Drawable e;

    public jc2(ec2 ec2Var) {
        this.a = ec2Var;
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
        ec2 ec2Var = this.a;
        boolean I4 = ec2Var.Q5.I4();
        y57 y57Var = ec2Var.Q5;
        if (y57Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            if (y57Var.O3()) {
                drawable = pqb.O4;
            } else {
                drawable = pqb.P4;
            }
            if (this.e == null) {
                Resources resources = ec2Var.getContext().getResources();
                if (ec2Var.Q5.I4()) {
                    i5 = 2131231189;
                } else {
                    i5 = 2131231096;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (ec2Var.Q5.O3()) {
                i4 = pqb.Mb;
            } else {
                i4 = pqb.ud;
            }
            int v0 = pqb.v0(i4, ec2Var.dc);
            if (this.d != v0) {
                Drawable drawable3 = this.e;
                this.d = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (y57Var.O3()) {
            drawable = pqb.O4;
            if (ec2Var.Q5.I4()) {
                ec2Var.A2();
                drawable2 = ec2Var.b2("drawableMsgOutCallVideo");
            } else {
                if (ec2Var.A2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = ec2Var.b2(str);
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = ec2Var.Q5.k.action.reason;
            if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) {
                drawable = pqb.Q4;
            } else {
                drawable = pqb.P4;
            }
            if (ec2Var.A2()) {
                drawable2 = pqb.H4[I4 ? 1 : 0];
            } else {
                drawable2 = pqb.G4[I4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (ec2Var.Q5.O3()) {
            pqb.O2.setColor(pqb.v0(pqb.Wc, ec2Var.dc));
            TextPaint textPaint = pqb.S2;
            if (ec2Var.A2()) {
                i3 = pqb.ec;
            } else {
                i3 = pqb.jc;
            }
            textPaint.setColor(pqb.v0(i3, ec2Var.dc));
        } else {
            pqb.O2.setColor(pqb.v0(pqb.Vc, ec2Var.dc));
            TextPaint textPaint2 = pqb.S2;
            if (ec2Var.A2()) {
                i = pqb.fe;
            } else {
                i = pqb.ee;
            }
            textPaint2.setColor(pqb.v0(i, ec2Var.dc));
        }
        ec2Var.T9 = true;
        if (ec2Var.Q5.O3()) {
            M = gl.M(16.0f) + (ec2Var.d7 - ec2Var.b7);
        } else if (ec2Var.b3()) {
            M = gl.M(74.0f);
        } else {
            M = gl.M(25.0f);
        }
        ec2Var.S3 = M;
        if (sc6.a0) {
            M = ck9.w(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i6 = M;
        if (ec2Var.o2 != null) {
            canvas.save();
            canvas.translate(i6, gl.M(12.0f) + ec2Var.hb);
            ec2Var.o2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (ec2Var.e3 != null) {
            canvas.save();
            if (sc6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(gl.M(f) + i6, gl.M(37.0f) + ec2Var.hb);
            ec2Var.e3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            if (!sc6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(gl.M(6.0f) + gl.M(f2) + i6 + ec2Var.f3, gl.M(36.0f) + ec2Var.hb);
            this.b.g(canvas);
            canvas.translate(this.b.A + gl.M(5.0f), gl.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, pqb.S2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (sc6.a0 && (staticLayout = ec2Var.e3) != null) {
            i2 = staticLayout.getWidth() - drawable4.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        jf0.u((i6 + i2) - gl.M(1.0f), gl.M(37.0f) + ec2Var.hb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = ec2Var.J2[0];
        if (drawable6 != null && ec2Var.L2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = ec2Var.G;
        boolean z2 = ec2Var.F;
        if (!z) {
            if (!z2) {
                ec2Var.T3 = gl.M(18.5f);
            } else {
                ec2Var.T3 = gl.M(17.0f);
            }
        } else if (z2) {
            ec2Var.T3 = gl.M(18.0f);
        } else {
            ec2Var.T3 = gl.M(19.0f);
        }
        int i8 = ec2Var.S3;
        if (!sc6.a0) {
            i7 = ec2Var.b7 - gl.M(70.0f);
        }
        jf0.u(gl.M(!I4 ? 1 : 0) + i8 + i7, ec2Var.T3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.y57 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc2.b(y57, boolean):void");
    }
}
