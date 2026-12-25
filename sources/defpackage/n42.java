package defpackage;

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class n42 extends p42 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final y42 d;

    public n42(y42 y42Var, Context context) {
        super(context);
        this.d = y42Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        z6c z6cVar = y42Var.a;
        mb5 mb5Var = new mb5(context);
        mb5Var.d = z6cVar;
        mb5Var.a0 = true;
        TextView textView = mb5Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        mb5Var.b.setVisibility(8);
        mb5Var.b(false);
        yg0 yg0Var = new yg0(context);
        mb5Var.c = yg0Var;
        mb5Var.addView(yg0Var, eff.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        mb5Var.x = d7c.u0(d7c.Ll, z6cVar);
        mb5Var.s = d7c.u0(d7c.Jl, z6cVar);
        mb5Var.w = d7c.u0(d7c.Kl, z6cVar);
        mb5Var.a();
        this.a = mb5Var;
        mb5Var.getBackupImageView().a.k1 = new zz1((byte) 2);
        addView(this.a, eff.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.i2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        vi9 x = this.a.getBackupImageView().getImageReceiver().x();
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
