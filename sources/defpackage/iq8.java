package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class iq8 extends tb9 {
    public final Context c;
    public final jq8 d;

    public iq8(jq8 jq8Var, Context context) {
        this.d = jq8Var;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return !((lq8) this.d.n.d.get(zc9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        wq8 wq8Var = (wq8) zc9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        lq8 lq8Var = (lq8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        wq8Var.a(lq8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        wq8Var.c(z2, false);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        hq8 hq8Var = new hq8(this, this.c);
        hq8Var.setCirclePaintProvider(new wc8(this, hq8Var, (byte) 8));
        return new zc9(hq8Var);
    }
}
