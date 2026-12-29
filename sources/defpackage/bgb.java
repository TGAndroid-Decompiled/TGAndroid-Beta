package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class bgb extends View {
    public final rg8 a;
    public boolean b;
    public final sn c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public cn f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public bgb(Context context, rg8 rg8Var) {
        super(context);
        this.c = new sn(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = rg8Var;
        imageReceiver.C1 = true;
        imageReceiver.y = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.e.H();
        this.s = true;
        cn cnVar = this.f;
        if (cnVar != null) {
            cnVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.e.J();
        this.s = false;
        cn cnVar = this.f;
        if (cnVar != null) {
            cnVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bgb.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(af9 af9Var) {
        boolean z;
        String str;
        String str2;
        if (af9Var != null && ((str2 = af9Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (af9Var != null && (str = af9Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        cn cnVar = this.f;
        if (cnVar != null) {
            cnVar.o(this);
        }
        this.f = null;
        if (af9Var != null) {
            if (af9Var.g != 0) {
                cn cnVar2 = new cn(3, t9f.w0, af9Var.g);
                this.f = cnVar2;
                if (this.s) {
                    cnVar2.b(this);
                }
            } else {
                lsb lsbVar = (lsb) zz6.e0(t9f.w0).r.get(af9Var.f);
                if (lsbVar != null) {
                    this.d.b0(au5.b(lsbVar.center_icon), "40_40_lastreactframe", bt3.f(lsbVar.static_icon, yle.U6, 1.0f, null), "webp", lsbVar, 1);
                }
            }
        }
        invalidate();
    }
}
