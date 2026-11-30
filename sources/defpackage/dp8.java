package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class dp8 extends qa9 {
    public final Context c;
    public final ep8 d;

    public dp8(ep8 ep8Var, Context context) {
        this.d = ep8Var;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return !((gp8) this.d.n.d.get(ub9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        rp8 rp8Var = (rp8) ub9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        gp8 gp8Var = (gp8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        rp8Var.a(gp8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        rp8Var.c(z2, false);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        cp8 cp8Var = new cp8(this, this.c);
        cp8Var.setCirclePaintProvider(new rb8(this, cp8Var, (byte) 8));
        return new ub9(cp8Var);
    }
}
