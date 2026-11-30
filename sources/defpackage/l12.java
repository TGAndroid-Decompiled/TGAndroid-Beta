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
        kqb kqbVar = s12Var.J0;
        r05 r05Var = new r05(context);
        r05Var.d = kqbVar;
        r05Var.R = true;
        TextView textView = r05Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        r05Var.b.setVisibility(8);
        r05Var.b(false);
        de0 de0Var = new de0(context);
        r05Var.c = de0Var;
        r05Var.addView(de0Var, que.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        r05Var.x = pqb.v0(pqb.Tl, kqbVar);
        r05Var.s = pqb.v0(pqb.Rl, kqbVar);
        r05Var.w = pqb.v0(pqb.Sl, kqbVar);
        r05Var.a();
        this.a = r05Var;
        r05Var.getBackupImageView().a.h1 = new rm0((byte) 29);
        addView(this.a, que.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.T2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        j49 y = this.a.getBackupImageView().getImageReceiver().y();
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
