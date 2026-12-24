package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class cib extends View {
    public final tg8 a;
    public boolean b;
    public final gn c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public qm f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public cib(Context context, tg8 tg8Var) {
        super(context);
        this.c = new gn(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = tg8Var;
        imageReceiver.z1 = true;
        imageReceiver.y = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.e.H();
        this.s = true;
        qm qmVar = this.f;
        if (qmVar != null) {
            qmVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.e.J();
        this.s = false;
        qm qmVar = this.f;
        if (qmVar != null) {
            qmVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cib.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(vf9 vf9Var) {
        boolean z;
        String str;
        String str2;
        if (vf9Var != null && ((str2 = vf9Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (vf9Var != null && (str = vf9Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        qm qmVar = this.f;
        if (qmVar != null) {
            qmVar.o(this);
        }
        this.f = null;
        if (vf9Var != null) {
            if (vf9Var.g != 0) {
                qm qmVar2 = new qm(3, znc.t0, vf9Var.g);
                this.f = qmVar2;
                if (this.s) {
                    qmVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(znc.t0).r.get(vf9Var.f);
                if (tL_availableReaction != null) {
                    this.d.b0(gu5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", os3.f(tL_availableReaction.static_icon, p0c.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
