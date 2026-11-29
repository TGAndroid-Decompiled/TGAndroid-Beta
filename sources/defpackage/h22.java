package defpackage;

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class h22 extends j22 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final o22 d;

    public h22(o22 o22Var, Context context) {
        super(context);
        this.d = o22Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        int i = o22.G4;
        wqb wqbVar = o22Var.J0;
        n15 n15Var = new n15(context);
        n15Var.d = wqbVar;
        n15Var.R = true;
        TextView textView = n15Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        n15Var.b.setVisibility(8);
        n15Var.b(false);
        df0 df0Var = new df0(context);
        n15Var.c = df0Var;
        n15Var.addView(df0Var, dve.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        n15Var.x = brb.v0(brb.Tl, wqbVar);
        n15Var.s = brb.v0(brb.Rl, wqbVar);
        n15Var.w = brb.v0(brb.Sl, wqbVar);
        n15Var.a();
        this.a = n15Var;
        n15Var.getBackupImageView().a.h1 = new rn0((byte) 29);
        addView(this.a, dve.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.T2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        q49 y = this.a.getBackupImageView().getImageReceiver().y();
        if (z) {
            if (z2 && y != null) {
                y.F(0);
                y.K(-1);
                y.O(false, 0.0f);
                y.start();
            }
        } else if (y != null) {
            y.stop();
            y.O(false, 0.0f);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
    }
}
