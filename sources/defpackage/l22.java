package defpackage;

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class l22 extends n22 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final w22 d;

    public l22(w22 w22Var, Context context) {
        super(context);
        this.d = w22Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        rtb rtbVar = w22Var.a;
        d35 d35Var = new d35(context);
        d35Var.d = rtbVar;
        d35Var.U = true;
        TextView textView = d35Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        d35Var.b.setVisibility(8);
        d35Var.b(false);
        af0 af0Var = new af0(context);
        d35Var.c = af0Var;
        d35Var.addView(af0Var, sye.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        d35Var.x = wtb.v0(wtb.Tl, rtbVar);
        d35Var.s = wtb.v0(wtb.Rl, rtbVar);
        d35Var.w = wtb.v0(wtb.Sl, rtbVar);
        d35Var.a();
        this.a = d35Var;
        d35Var.getBackupImageView().a.h1 = new on0((byte) 29);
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
        k79 y = this.a.getBackupImageView().getImageReceiver().y();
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
