package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class qdb extends View {
    public final uc8 a;
    public boolean b;
    public final um c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public em f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public qdb(Context context, uc8 uc8Var) {
        super(context);
        this.c = new um(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = uc8Var;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.e.I();
        this.s = true;
        em emVar = this.f;
        if (emVar != null) {
            emVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.K();
        this.e.K();
        this.s = false;
        em emVar = this.f;
        if (emVar != null) {
            emVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qdb.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(nb9 nb9Var) {
        boolean z;
        String str;
        String str2;
        if (nb9Var != null && ((str2 = nb9Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (nb9Var != null && (str = nb9Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        em emVar = this.f;
        if (emVar != null) {
            emVar.o(this);
        }
        this.f = null;
        if (nb9Var != null) {
            if (nb9Var.g != 0) {
                em emVar2 = new em(3, nic.t0, nb9Var.g);
                this.f = emVar2;
                if (this.s) {
                    emVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(nic.t0).r.get(nb9Var.f);
                if (tL_availableReaction != null) {
                    this.d.d0(lr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", nr3.f(tL_availableReaction.static_icon, lvb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
