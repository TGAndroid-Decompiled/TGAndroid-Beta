package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class h12 extends j12 {
    public s8d b;
    public mkb c;
    public final s12 d;

    public h12(s12 s12Var, Context context) {
        super(context);
        this.d = s12Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        wue wueVar = s12Var.a;
        n45 n45Var = new n45(context);
        n45Var.d = wueVar;
        n45Var.a0 = true;
        TextView textView = n45Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        n45Var.b.setVisibility(8);
        n45Var.b(false);
        wf0 wf0Var = new wf0(context);
        n45Var.c = wf0Var;
        n45Var.addView(wf0Var, g2i.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        n45Var.x = ave.u0(ave.Ll, wueVar);
        n45Var.s = ave.u0(ave.Jl, wueVar);
        n45Var.w = ave.u0(ave.Kl, wueVar);
        n45Var.a();
        this.a = n45Var;
        n45Var.getBackupImageView().a.k1 = new zw1((byte) 2);
        addView(this.a, g2i.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2;
        if (this.c != null && (-this.b.id) == this.d.i2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.f(z2, z);
        a79 x = this.a.getBackupImageView().getImageReceiver().x();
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
