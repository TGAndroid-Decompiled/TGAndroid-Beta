package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class eq8 extends pb9 {
    public final Context c;
    public final fq8 d;

    public eq8(fq8 fq8Var, Context context) {
        this.d = fq8Var;
        this.c = context;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return !((hq8) this.d.n.d.get(vc9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        boolean z;
        sq8 sq8Var = (sq8) vc9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        hq8 hq8Var = (hq8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        sq8Var.a(hq8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        sq8Var.c(z2, false);
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        dq8 dq8Var = new dq8(this, this.c);
        dq8Var.setCirclePaintProvider(new sc8(this, dq8Var, (byte) 8));
        return new vc9(dq8Var);
    }
}
