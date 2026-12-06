package defpackage;

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class q22 extends s22 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final b32 d;

    public q22(b32 b32Var, Context context) {
        super(context);
        this.d = b32Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        nvb nvbVar = b32Var.a;
        t35 t35Var = new t35(context);
        t35Var.d = nvbVar;
        t35Var.U = true;
        TextView textView = t35Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        t35Var.b.setVisibility(8);
        t35Var.b(false);
        gf0 gf0Var = new gf0(context);
        t35Var.c = gf0Var;
        t35Var.addView(gf0Var, n0f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        t35Var.x = svb.w0(svb.Rl, nvbVar);
        t35Var.s = svb.w0(svb.Pl, nvbVar);
        t35Var.w = svb.w0(svb.Ql, nvbVar);
        t35Var.a();
        this.a = t35Var;
        t35Var.getBackupImageView().a.h1 = new un0((byte) 29);
        addView(this.a, n0f.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.f2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        d99 y = this.a.getBackupImageView().getImageReceiver().y();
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
