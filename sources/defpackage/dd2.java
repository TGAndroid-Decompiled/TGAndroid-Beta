package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.tgnet.TLRPC;
public final class dd2 {
    public final yc2 a;
    public sc0 b;
    public upb c;
    public int d;
    public Drawable e;

    public dd2(yc2 yc2Var) {
        this.a = yc2Var;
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
        yc2 yc2Var = this.a;
        boolean I4 = yc2Var.Q5.I4();
        z77 z77Var = yc2Var.Q5;
        if (z77Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            if (z77Var.O3()) {
                drawable = etb.O4;
            } else {
                drawable = etb.P4;
            }
            if (this.e == null) {
                Resources resources = yc2Var.getContext().getResources();
                if (yc2Var.Q5.I4()) {
                    i5 = 2131231189;
                } else {
                    i5 = 2131231096;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (yc2Var.Q5.O3()) {
                i4 = etb.Mb;
            } else {
                i4 = etb.ud;
            }
            int v0 = etb.v0(i4, yc2Var.dc);
            if (this.d != v0) {
                Drawable drawable3 = this.e;
                this.d = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (z77Var.O3()) {
            drawable = etb.O4;
            if (yc2Var.Q5.I4()) {
                yc2Var.A2();
                drawable2 = yc2Var.b2("drawableMsgOutCallVideo");
            } else {
                if (yc2Var.A2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = yc2Var.b2(str);
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = yc2Var.Q5.k.action.reason;
            if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) {
                drawable = etb.Q4;
            } else {
                drawable = etb.P4;
            }
            if (yc2Var.A2()) {
                drawable2 = etb.H4[I4 ? 1 : 0];
            } else {
                drawable2 = etb.G4[I4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (yc2Var.Q5.O3()) {
            etb.O2.setColor(etb.v0(etb.Wc, yc2Var.dc));
            TextPaint textPaint = etb.S2;
            if (yc2Var.A2()) {
                i3 = etb.ec;
            } else {
                i3 = etb.jc;
            }
            textPaint.setColor(etb.v0(i3, yc2Var.dc));
        } else {
            etb.O2.setColor(etb.v0(etb.Vc, yc2Var.dc));
            TextPaint textPaint2 = etb.S2;
            if (yc2Var.A2()) {
                i = etb.fe;
            } else {
                i = etb.ee;
            }
            textPaint2.setColor(etb.v0(i, yc2Var.dc));
        }
        yc2Var.T9 = true;
        if (yc2Var.Q5.O3()) {
            M = gl.M(16.0f) + (yc2Var.d7 - yc2Var.b7);
        } else if (yc2Var.b3()) {
            M = gl.M(74.0f);
        } else {
            M = gl.M(25.0f);
        }
        yc2Var.S3 = M;
        if (ue6.a0) {
            M = nm9.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i6 = M;
        if (yc2Var.o2 != null) {
            canvas.save();
            canvas.translate(i6, gl.M(12.0f) + yc2Var.hb);
            yc2Var.o2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (yc2Var.e3 != null) {
            canvas.save();
            if (ue6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(gl.M(f) + i6, gl.M(37.0f) + yc2Var.hb);
            yc2Var.e3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            if (!ue6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(gl.M(6.0f) + gl.M(f2) + i6 + yc2Var.f3, gl.M(36.0f) + yc2Var.hb);
            this.b.g(canvas);
            canvas.translate(this.b.A + gl.M(5.0f), gl.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, etb.S2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (ue6.a0 && (staticLayout = yc2Var.e3) != null) {
            i2 = staticLayout.getWidth() - drawable4.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        tf0.s((i6 + i2) - gl.M(1.0f), gl.M(37.0f) + yc2Var.hb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = yc2Var.J2[0];
        if (drawable6 != null && yc2Var.L2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = yc2Var.G;
        boolean z2 = yc2Var.F;
        if (!z) {
            if (!z2) {
                yc2Var.T3 = gl.M(18.5f);
            } else {
                yc2Var.T3 = gl.M(17.0f);
            }
        } else if (z2) {
            yc2Var.T3 = gl.M(18.0f);
        } else {
            yc2Var.T3 = gl.M(19.0f);
        }
        int i8 = yc2Var.S3;
        if (!ue6.a0) {
            i7 = yc2Var.b7 - gl.M(70.0f);
        }
        tf0.s(gl.M(!I4 ? 1 : 0) + i8 + i7, yc2Var.T3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.z77 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd2.b(z77, boolean):void");
    }
}
