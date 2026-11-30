package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class dab extends View {
    public final r98 a;
    public boolean b;
    public final mm c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public wl f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public dab(Context context, r98 r98Var) {
        super(context);
        this.c = new mm(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = r98Var;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.e.I();
        this.s = true;
        wl wlVar = this.f;
        if (wlVar != null) {
            wlVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.K();
        this.e.K();
        this.s = false;
        wl wlVar = this.f;
        if (wlVar != null) {
            wlVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dab.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(k89 k89Var) {
        boolean z;
        String str;
        String str2;
        if (k89Var != null && ((str2 = k89Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (k89Var != null && (str = k89Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        wl wlVar = this.f;
        if (wlVar != null) {
            wlVar.o(this);
        }
        this.f = null;
        if (k89Var != null) {
            if (k89Var.g != 0) {
                wl wlVar2 = new wl(3, wec.t0, k89Var.g);
                this.f = wlVar2;
                if (this.s) {
                    wlVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(wec.t0).r.get(k89Var.f);
                if (tL_availableReaction != null) {
                    this.d.d0(mp5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", yp3.f(tL_availableReaction.static_icon, xrb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
