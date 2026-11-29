package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class e9b extends View {
    public final v88 a;
    public boolean b;
    public final mn c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public wm f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public e9b(Context context, v88 v88Var) {
        super(context);
        this.c = new mn(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = v88Var;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.e.I();
        this.s = true;
        wm wmVar = this.f;
        if (wmVar != null) {
            wmVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.K();
        this.e.K();
        this.s = false;
        wm wmVar = this.f;
        if (wmVar != null) {
            wmVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e9b.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(l79 l79Var) {
        boolean z;
        String str;
        String str2;
        if (l79Var != null && ((str2 = l79Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (l79Var != null && (str = l79Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        wm wmVar = this.f;
        if (wmVar != null) {
            wmVar.o(this);
        }
        this.f = null;
        if (l79Var != null) {
            if (l79Var.g != 0) {
                wm wmVar2 = new wm(3, aec.t0, l79Var.g);
                this.f = wmVar2;
                if (this.s) {
                    wmVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(aec.t0).r.get(l79Var.f);
                if (tL_availableReaction != null) {
                    this.d.d0(ep5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", sq3.f(tL_availableReaction.static_icon, brb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
