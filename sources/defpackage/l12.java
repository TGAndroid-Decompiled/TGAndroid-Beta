package defpackage;

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class l12 extends n12 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final s12 d;

    public l12(s12 s12Var, Context context) {
        super(context);
        this.d = s12Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        int i = s12.G4;
        trb trbVar = s12Var.J0;
        m15 m15Var = new m15(context);
        m15Var.d = trbVar;
        m15Var.R = true;
        TextView textView = m15Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        m15Var.b.setVisibility(8);
        m15Var.b(false);
        de0 de0Var = new de0(context);
        m15Var.c = de0Var;
        m15Var.addView(de0Var, rwe.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        m15Var.x = xrb.v0(xrb.Tl, trbVar);
        m15Var.s = xrb.v0(xrb.Rl, trbVar);
        m15Var.w = xrb.v0(xrb.Sl, trbVar);
        m15Var.a();
        this.a = m15Var;
        m15Var.getBackupImageView().a.h1 = new rm0((byte) 29);
        addView(this.a, rwe.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.T2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        p59 y = this.a.getBackupImageView().getImageReceiver().y();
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
