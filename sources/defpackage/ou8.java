package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class ou8 extends fg9 {
    public final Context c;
    public final pu8 d;

    public ou8(pu8 pu8Var, Context context) {
        this.d = pu8Var;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return !((ru8) this.d.n.d.get(hh9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        dv8 dv8Var = (dv8) hh9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        ru8 ru8Var = (ru8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        dv8Var.a(ru8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        dv8Var.c(z2, false);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        nu8 nu8Var = new nu8(this, this.c);
        nu8Var.setCirclePaintProvider(new se8(this, nu8Var, (byte) 10));
        return new hh9(nu8Var);
    }
}
