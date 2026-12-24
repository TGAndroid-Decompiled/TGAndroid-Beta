package defpackage;

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class j22 extends l22 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final u22 d;

    public j22(u22 u22Var, Context context) {
        super(context);
        this.d = u22Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        k0c k0cVar = u22Var.a;
        b65 b65Var = new b65(context);
        b65Var.d = k0cVar;
        b65Var.U = true;
        TextView textView = b65Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        b65Var.b.setVisibility(8);
        b65Var.b(false);
        mf0 mf0Var = new mf0(context);
        b65Var.c = mf0Var;
        b65Var.addView(mf0Var, n6f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        b65Var.x = p0c.u0(p0c.Ll, k0cVar);
        b65Var.s = p0c.u0(p0c.Jl, k0cVar);
        b65Var.w = p0c.u0(p0c.Kl, k0cVar);
        b65Var.a();
        this.a = b65Var;
        b65Var.getBackupImageView().a.h1 = new yn0((byte) 29);
        addView(this.a, n6f.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.f2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        cd9 x = this.a.getBackupImageView().getImageReceiver().x();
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
