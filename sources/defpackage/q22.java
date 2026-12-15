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
        cyb cybVar = b32Var.a;
        s55 s55Var = new s55(context);
        s55Var.d = cybVar;
        s55Var.U = true;
        TextView textView = s55Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        s55Var.b.setVisibility(8);
        s55Var.b(false);
        mf0 mf0Var = new mf0(context);
        s55Var.c = mf0Var;
        s55Var.addView(mf0Var, l3f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        s55Var.x = gyb.u0(gyb.Ll, cybVar);
        s55Var.s = gyb.u0(gyb.Jl, cybVar);
        s55Var.w = gyb.u0(gyb.Kl, cybVar);
        s55Var.a();
        this.a = s55Var;
        s55Var.getBackupImageView().a.h1 = new ao0((byte) 29);
        addView(this.a, l3f.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.f2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        gb9 y = this.a.getBackupImageView().getImageReceiver().y();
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
