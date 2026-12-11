package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class qeb extends View {
    public final xd8 a;
    public boolean b;
    public final fn c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public pm f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public qeb(Context context, xd8 xd8Var) {
        super(context);
        this.c = new fn(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = xd8Var;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.e.I();
        this.s = true;
        pm pmVar = this.f;
        if (pmVar != null) {
            pmVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.K();
        this.e.K();
        this.s = false;
        pm pmVar = this.f;
        if (pmVar != null) {
            pmVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qeb.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(sc9 sc9Var) {
        boolean z;
        String str;
        String str2;
        if (sc9Var != null && ((str2 = sc9Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (sc9Var != null && (str = sc9Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        pm pmVar = this.f;
        if (pmVar != null) {
            pmVar.o(this);
        }
        this.f = null;
        if (sc9Var != null) {
            if (sc9Var.g != 0) {
                pm pmVar2 = new pm(3, djc.t0, sc9Var.g);
                this.f = pmVar2;
                if (this.s) {
                    pmVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(djc.t0).r.get(sc9Var.f);
                if (tL_availableReaction != null) {
                    this.d.d0(vs5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", ur3.f(tL_availableReaction.static_icon, jwb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
