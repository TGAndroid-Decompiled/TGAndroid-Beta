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
        stb stbVar = w22Var.a;
        e35 e35Var = new e35(context);
        e35Var.d = stbVar;
        e35Var.U = true;
        TextView textView = e35Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        e35Var.b.setVisibility(8);
        e35Var.b(false);
        af0 af0Var = new af0(context);
        e35Var.c = af0Var;
        e35Var.addView(af0Var, tye.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        e35Var.x = xtb.v0(xtb.Tl, stbVar);
        e35Var.s = xtb.v0(xtb.Rl, stbVar);
        e35Var.w = xtb.v0(xtb.Sl, stbVar);
        e35Var.a();
        this.a = e35Var;
        e35Var.getBackupImageView().a.h1 = new on0((byte) 29);
        addView(this.a, tye.c(-1.0f, -1));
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
