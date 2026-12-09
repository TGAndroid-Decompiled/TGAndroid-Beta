package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.tgnet.TLRPC;
public final class ae2 {
    public final vd2 a;
    public qd0 b;
    public dtb c;
    public int d;
    public Drawable e;

    public ae2(vd2 vd2Var) {
        this.a = vd2Var;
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
        vd2 vd2Var = this.a;
        boolean J4 = vd2Var.S5.J4();
        pa7 pa7Var = vd2Var.S5;
        if (pa7Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            if (pa7Var.P3()) {
                drawable = nwb.O4;
            } else {
                drawable = nwb.P4;
            }
            if (this.e == null) {
                Resources resources = vd2Var.getContext().getResources();
                if (vd2Var.S5.J4()) {
                    i5 = 2131231189;
                } else {
                    i5 = 2131231096;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (vd2Var.S5.P3()) {
                i4 = nwb.Mb;
            } else {
                i4 = nwb.ud;
            }
            int w0 = nwb.w0(i4, vd2Var.fc);
            if (this.d != w0) {
                Drawable drawable3 = this.e;
                this.d = w0;
                drawable3.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (pa7Var.P3()) {
            drawable = nwb.O4;
            if (vd2Var.S5.J4()) {
                vd2Var.y2();
                drawable2 = vd2Var.a2("drawableMsgOutCallVideo");
            } else {
                if (vd2Var.y2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = vd2Var.a2(str);
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = vd2Var.S5.k.action.reason;
            if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) {
                drawable = nwb.Q4;
            } else {
                drawable = nwb.P4;
            }
            if (vd2Var.y2()) {
                drawable2 = nwb.H4[J4 ? 1 : 0];
            } else {
                drawable2 = nwb.G4[J4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (vd2Var.S5.P3()) {
            nwb.O2.setColor(nwb.w0(nwb.Wc, vd2Var.fc));
            TextPaint textPaint = nwb.S2;
            if (vd2Var.y2()) {
                i3 = nwb.ec;
            } else {
                i3 = nwb.jc;
            }
            textPaint.setColor(nwb.w0(i3, vd2Var.fc));
        } else {
            nwb.O2.setColor(nwb.w0(nwb.Vc, vd2Var.fc));
            TextPaint textPaint2 = nwb.S2;
            if (vd2Var.y2()) {
                i = nwb.fe;
            } else {
                i = nwb.ee;
            }
            textPaint2.setColor(nwb.w0(i, vd2Var.fc));
        }
        vd2Var.V9 = true;
        if (vd2Var.S5.P3()) {
            M = bm.M(16.0f) + (vd2Var.f7 - vd2Var.d7);
        } else if (vd2Var.Z2()) {
            M = bm.M(74.0f);
        } else {
            M = bm.M(25.0f);
        }
        vd2Var.U3 = M;
        if (kh6.a0) {
            M = op9.w(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i6 = M;
        if (vd2Var.n2 != null) {
            canvas.save();
            canvas.translate(i6, bm.M(12.0f) + vd2Var.jb);
            vd2Var.n2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (vd2Var.g3 != null) {
            canvas.save();
            if (kh6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(bm.M(f) + i6, bm.M(37.0f) + vd2Var.jb);
            vd2Var.g3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            if (!kh6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(bm.M(6.0f) + bm.M(f2) + i6 + vd2Var.h3, bm.M(36.0f) + vd2Var.jb);
            this.b.g(canvas);
            canvas.translate(this.b.A + bm.M(5.0f), bm.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, nwb.S2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (kh6.a0 && (staticLayout = vd2Var.g3) != null) {
            i2 = staticLayout.getWidth() - drawable4.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        rg0.r((i6 + i2) - bm.M(1.0f), bm.M(37.0f) + vd2Var.jb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = vd2Var.I2[0];
        if (drawable6 != null && vd2Var.K2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = vd2Var.F;
        boolean z2 = vd2Var.E;
        if (!z) {
            if (!z2) {
                vd2Var.V3 = bm.M(18.5f);
            } else {
                vd2Var.V3 = bm.M(17.0f);
            }
        } else if (z2) {
            vd2Var.V3 = bm.M(18.0f);
        } else {
            vd2Var.V3 = bm.M(19.0f);
        }
        int i8 = vd2Var.U3;
        if (!kh6.a0) {
            i7 = vd2Var.d7 - bm.M(70.0f);
        }
        rg0.r(bm.M(!J4 ? 1 : 0) + i8 + i7, vd2Var.V3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.pa7 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae2.b(pa7, boolean):void");
    }
}
