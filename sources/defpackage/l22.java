package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class l22 extends n22 {
    public k2d b;
    public wrb c;
    public final w22 d;

    public l22(w22 w22Var, Context context) {
        super(context);
        this.d = w22Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        ule uleVar = w22Var.a;
        h75 h75Var = new h75(context);
        h75Var.d = uleVar;
        h75Var.a0 = true;
        TextView textView = h75Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        h75Var.b.setVisibility(8);
        h75Var.b(false);
        cg0 cg0Var = new cg0(context);
        h75Var.c = cg0Var;
        h75Var.addView(cg0Var, euh.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        h75Var.x = yle.u0(yle.Ll, uleVar);
        h75Var.s = yle.u0(yle.Jl, uleVar);
        h75Var.w = yle.u0(yle.Kl, uleVar);
        h75Var.a();
        this.a = h75Var;
        h75Var.getBackupImageView().a.k1 = new ay1((byte) 2);
        addView(this.a, euh.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.i2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        ic9 x = this.a.getBackupImageView().getImageReceiver().x();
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
