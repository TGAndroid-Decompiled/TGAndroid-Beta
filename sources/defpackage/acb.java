package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class acb extends View {
    public final lb8 a;
    public boolean b;
    public final tm c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public dm f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public acb(Context context, lb8 lb8Var) {
        super(context);
        this.c = new tm(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = lb8Var;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.e.I();
        this.s = true;
        dm dmVar = this.f;
        if (dmVar != null) {
            dmVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.K();
        this.e.K();
        this.s = false;
        dm dmVar = this.f;
        if (dmVar != null) {
            dmVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.acb.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(ea9 ea9Var) {
        boolean z;
        String str;
        String str2;
        if (ea9Var != null && ((str2 = ea9Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (ea9Var != null && (str = ea9Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        dm dmVar = this.f;
        if (dmVar != null) {
            dmVar.o(this);
        }
        this.f = null;
        if (ea9Var != null) {
            if (ea9Var.g != 0) {
                dm dmVar2 = new dm(3, xgc.t0, ea9Var.g);
                this.f = dmVar2;
                if (this.s) {
                    dmVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(xgc.t0).r.get(ea9Var.f);
                if (tL_availableReaction != null) {
                    this.d.d0(cr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", mr3.f(tL_availableReaction.static_icon, wtb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
