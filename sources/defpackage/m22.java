package defpackage;

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class m22 extends o22 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final x22 d;

    public m22(x22 x22Var, Context context) {
        super(context);
        this.d = x22Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        stb stbVar = x22Var.a;
        f35 f35Var = new f35(context);
        f35Var.d = stbVar;
        f35Var.U = true;
        TextView textView = f35Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        f35Var.b.setVisibility(8);
        f35Var.b(false);
        bf0 bf0Var = new bf0(context);
        f35Var.c = bf0Var;
        f35Var.addView(bf0Var, sye.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        f35Var.x = wtb.v0(wtb.Tl, stbVar);
        f35Var.s = wtb.v0(wtb.Rl, stbVar);
        f35Var.w = wtb.v0(wtb.Sl, stbVar);
        f35Var.a();
        this.a = f35Var;
        f35Var.getBackupImageView().a.h1 = new pn0((byte) 29);
        addView(this.a, sye.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.f2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        l79 y = this.a.getBackupImageView().getImageReceiver().y();
        if (z) {
            if (z2 && y != null) {
                y.G(0);
                y.L(-1);
                y.P(false, 0.0f);
                y.start();
            }
        } else if (y != null) {
            y.stop();
            y.P(false, 0.0f);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
    }
}
