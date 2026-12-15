package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class mu8 extends dg9 {
    public final Context c;
    public final nu8 d;

    public mu8(nu8 nu8Var, Context context) {
        this.d = nu8Var;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return !((pu8) this.d.n.d.get(fh9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        bv8 bv8Var = (bv8) fh9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        pu8 pu8Var = (pu8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        bv8Var.a(pu8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        bv8Var.c(z2, false);
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        lu8 lu8Var = new lu8(this, this.c);
        lu8Var.setCirclePaintProvider(new qe8(this, lu8Var, (byte) 10));
        return new fh9(lu8Var);
    }
}
