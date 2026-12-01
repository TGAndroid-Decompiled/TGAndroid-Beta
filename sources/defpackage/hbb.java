package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class hbb extends View {
    public final va8 a;
    public boolean b;
    public final lm c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public vl f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public hbb(Context context, va8 va8Var) {
        super(context);
        this.c = new lm(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = va8Var;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hbb.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(m99 m99Var) {
        boolean z;
        String str;
        String str2;
        if (m99Var != null && ((str2 = m99Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (m99Var != null && (str = m99Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        vl vlVar = this.f;
        if (vlVar != null) {
            vlVar.o(this);
        }
        this.f = null;
        if (m99Var != null) {
            if (m99Var.g != 0) {
                vl vlVar2 = new vl(3, bgc.t0, m99Var.g);
                this.f = vlVar2;
                if (this.s) {
                    vlVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ov6.d0(bgc.t0).r.get(m99Var.f);
                if (tL_availableReaction != null) {
                    this.d.d0(jq5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", sq3.f(tL_availableReaction.static_icon, ctb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
