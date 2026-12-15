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
        yxb yxbVar = b32Var.a;
        p55 p55Var = new p55(context);
        p55Var.d = yxbVar;
        p55Var.U = true;
        TextView textView = p55Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        p55Var.b.setVisibility(8);
        p55Var.b(false);
        mf0 mf0Var = new mf0(context);
        p55Var.c = mf0Var;
        p55Var.addView(mf0Var, h3f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        p55Var.x = cyb.u0(cyb.Ll, yxbVar);
        p55Var.s = cyb.u0(cyb.Jl, yxbVar);
        p55Var.w = cyb.u0(cyb.Kl, yxbVar);
        p55Var.a();
        this.a = p55Var;
        p55Var.getBackupImageView().a.h1 = new ao0((byte) 29);
        addView(this.a, h3f.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.f2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        db9 y = this.a.getBackupImageView().getImageReceiver().y();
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
