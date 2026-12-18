package defpackage;

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class s32 extends u32 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final d42 d;

    public s32(d42 d42Var, Context context) {
        super(context);
        this.d = d42Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        f6c f6cVar = d42Var.a;
        fa5 fa5Var = new fa5(context);
        fa5Var.d = f6cVar;
        fa5Var.a0 = true;
        TextView textView = fa5Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        fa5Var.b.setVisibility(8);
        fa5Var.b(false);
        xf0 xf0Var = new xf0(context);
        fa5Var.c = xf0Var;
        fa5Var.addView(xf0Var, zdf.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        fa5Var.x = j6c.u0(j6c.Ll, f6cVar);
        fa5Var.s = j6c.u0(j6c.Jl, f6cVar);
        fa5Var.w = j6c.u0(j6c.Kl, f6cVar);
        fa5Var.a();
        this.a = fa5Var;
        fa5Var.getBackupImageView().a.k1 = new dz1((byte) 2);
        addView(this.a, zdf.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.i2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        bi9 x = this.a.getBackupImageView().getImageReceiver().x();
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
