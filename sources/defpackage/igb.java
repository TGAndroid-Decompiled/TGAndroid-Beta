package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class igb extends View {
    public final ff8 a;
    public boolean b;
    public final gn c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public qm f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public igb(Context context, ff8 ff8Var) {
        super(context);
        this.c = new gn(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = ff8Var;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.e.I();
        this.s = true;
        qm qmVar = this.f;
        if (qmVar != null) {
            qmVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.K();
        this.e.K();
        this.s = false;
        qm qmVar = this.f;
        if (qmVar != null) {
            qmVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.igb.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(ae9 ae9Var) {
        boolean z;
        String str;
        String str2;
        if (ae9Var != null && ((str2 = ae9Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (ae9Var != null && (str = ae9Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        qm qmVar = this.f;
        if (qmVar != null) {
            qmVar.o(this);
        }
        this.f = null;
        if (ae9Var != null) {
            if (ae9Var.g != 0) {
                qm qmVar2 = new qm(3, ilc.t0, ae9Var.g);
                this.f = qmVar2;
                if (this.s) {
                    qmVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sy6.d0(ilc.t0).r.get(ae9Var.f);
                if (tL_availableReaction != null) {
                    this.d.d0(vt5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", ls3.f(tL_availableReaction.static_icon, gyb.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
