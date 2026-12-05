package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class gs8 extends sd9 {
    public final Context c;
    public final hs8 d;

    public gs8(hs8 hs8Var, Context context) {
        this.d = hs8Var;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return !((js8) this.d.n.d.get(ue9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        us8 us8Var = (us8) ue9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        js8 js8Var = (js8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        us8Var.a(js8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        us8Var.c(z2, false);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        fs8 fs8Var = new fs8(this, this.c);
        fs8Var.setCirclePaintProvider(new ue8(this, fs8Var, (byte) 8));
        return new ue9(fs8Var);
    }
}
