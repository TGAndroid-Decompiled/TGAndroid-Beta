package defpackage;

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class p42 extends r42 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final a52 d;

    public p42(a52 a52Var, Context context) {
        super(context);
        this.d = a52Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        h8c h8cVar = a52Var.a;
        ob5 ob5Var = new ob5(context);
        ob5Var.d = h8cVar;
        ob5Var.a0 = true;
        TextView textView = ob5Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        ob5Var.b.setVisibility(8);
        ob5Var.b(false);
        yg0 yg0Var = new yg0(context);
        ob5Var.c = yg0Var;
        ob5Var.addView(yg0Var, mgf.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        ob5Var.x = l8c.u0(l8c.Ll, h8cVar);
        ob5Var.s = l8c.u0(l8c.Jl, h8cVar);
        ob5Var.w = l8c.u0(l8c.Kl, h8cVar);
        ob5Var.a();
        this.a = ob5Var;
        ob5Var.getBackupImageView().a.k1 = new b02((byte) 2);
        addView(this.a, mgf.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.i2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        vj9 x = this.a.getBackupImageView().getImageReceiver().x();
        if (z) {
            if (z2 && x != null) {
                x.G(0);
                x.L(-1);
                x.P(false, 0.0f);
                x.start();
            }
        } else if (x != null) {
            x.stop();
            x.P(false, 0.0f);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
    }
}
