package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class ns8 extends be9 {
    public final Context c;
    public final os8 d;

    public ns8(os8 os8Var, Context context) {
        this.d = os8Var;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return !((qs8) this.d.n.d.get(ef9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        bt8 bt8Var = (bt8) ef9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        qs8 qs8Var = (qs8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        bt8Var.a(qs8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        bt8Var.c(z2, false);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        ms8 ms8Var = new ms8(this, this.c);
        ms8Var.setCirclePaintProvider(new bf8(this, ms8Var, (byte) 8));
        return new ef9(ms8Var);
    }
}
