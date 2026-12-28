package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class k22 extends m22 {
    public qzc b;
    public ppb c;
    public final v22 d;

    public k22(v22 v22Var, Context context) {
        super(context);
        this.d = v22Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        wie wieVar = v22Var.a;
        g75 g75Var = new g75(context);
        g75Var.d = wieVar;
        g75Var.a0 = true;
        TextView textView = g75Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        g75Var.b.setVisibility(8);
        g75Var.b(false);
        cg0 cg0Var = new cg0(context);
        g75Var.c = cg0Var;
        g75Var.addView(cg0Var, nqh.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        g75Var.x = aje.u0(aje.Ll, wieVar);
        g75Var.s = aje.u0(aje.Jl, wieVar);
        g75Var.w = aje.u0(aje.Kl, wieVar);
        g75Var.a();
        this.a = g75Var;
        g75Var.getBackupImageView().a.k1 = new zx1((byte) 2);
        addView(this.a, nqh.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.i2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        pa9 x = this.a.getBackupImageView().getImageReceiver().x();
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
