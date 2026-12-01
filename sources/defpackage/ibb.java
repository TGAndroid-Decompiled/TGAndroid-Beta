package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ibb extends View {
    public final wa8 a;
    public boolean b;
    public final lm c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public vl f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public ibb(Context context, wa8 wa8Var) {
        super(context);
        this.c = new lm(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = wa8Var;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.e.I();
        this.s = true;
        vl vlVar = this.f;
        if (vlVar != null) {
            vlVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.K();
        this.e.K();
        this.s = false;
        vl vlVar = this.f;
        if (vlVar != null) {
            vlVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ibb.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(o99 o99Var) {
        boolean z;
        String str;
        String str2;
        if (o99Var != null && ((str2 = o99Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (o99Var != null && (str = o99Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        vl vlVar = this.f;
        if (vlVar != null) {
            vlVar.o(this);
        }
        this.f = null;
        if (o99Var != null) {
            if (o99Var.g != 0) {
                vl vlVar2 = new vl(3, dgc.t0, o99Var.g);
                this.f = vlVar2;
                if (this.s) {
                    vlVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(dgc.t0).r.get(o99Var.f);
                if (tL_availableReaction != null) {
                    this.d.d0(iq5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", rq3.f(tL_availableReaction.static_icon, etb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
