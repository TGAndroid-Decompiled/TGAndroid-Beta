package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class hq8 extends sb9 {
    public final Context c;
    public final iq8 d;

    public hq8(iq8 iq8Var, Context context) {
        this.d = iq8Var;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return !((kq8) this.d.n.d.get(yc9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        vq8 vq8Var = (vq8) yc9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        kq8 kq8Var = (kq8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        vq8Var.a(kq8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        vq8Var.c(z2, false);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        gq8 gq8Var = new gq8(this, this.c);
        gq8Var.setCirclePaintProvider(new vc8(this, gq8Var, (byte) 8));
        return new yc9(gq8Var);
    }
}
