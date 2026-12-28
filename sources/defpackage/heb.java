package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class heb extends View {
    public final ze8 a;
    public boolean b;
    public final sn c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public cn f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public heb(Context context, ze8 ze8Var) {
        super(context);
        this.c = new sn(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = ze8Var;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.heb.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(id9 id9Var) {
        boolean z;
        String str;
        String str2;
        if (id9Var != null && ((str2 = id9Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (id9Var != null && (str = id9Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        cn cnVar = this.f;
        if (cnVar != null) {
            cnVar.o(this);
        }
        this.f = null;
        if (id9Var != null) {
            if (id9Var.g != 0) {
                cn cnVar2 = new cn(3, b6f.w0, id9Var.g);
                this.f = cnVar2;
                if (this.s) {
                    cnVar2.b(this);
                }
            } else {
                dqb dqbVar = (dqb) sy6.e0(b6f.w0).r.get(id9Var.f);
                if (dqbVar != null) {
                    this.d.b0(yt5.b(dqbVar.center_icon), "40_40_lastreactframe", at3.f(dqbVar.static_icon, aje.U6, 1.0f, null), "webp", dqbVar, 1);
                }
            }
        }
        invalidate();
    }
}
