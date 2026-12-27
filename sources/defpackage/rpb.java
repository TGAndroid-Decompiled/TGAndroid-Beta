package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class rpb extends View {
    public final dn8 a;
    public boolean b;
    public final go c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public pn f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public rpb(Context context, dn8 dn8Var) {
        super(context);
        this.c = new go(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = dn8Var;
        imageReceiver.C1 = true;
        imageReceiver.y = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.e.H();
        this.s = true;
        pn pnVar = this.f;
        if (pnVar != null) {
            pnVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.e.J();
        this.s = false;
        pn pnVar = this.f;
        if (pnVar != null) {
            pnVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rpb.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(jm9 jm9Var) {
        boolean z;
        String str;
        String str2;
        if (jm9Var != null && ((str2 = jm9Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (jm9Var != null && (str = jm9Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        pn pnVar = this.f;
        if (pnVar != null) {
            pnVar.o(this);
        }
        this.f = null;
        if (jm9Var != null) {
            if (jm9Var.g != 0) {
                pn pnVar2 = new pn(3, mfe.w0, jm9Var.g);
                this.f = pnVar2;
                if (this.s) {
                    pnVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(mfe.w0).r.get(jm9Var.f);
                if (tL_availableReaction != null) {
                    this.d.c0(oz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", bw3.f(tL_availableReaction.static_icon, ord.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
