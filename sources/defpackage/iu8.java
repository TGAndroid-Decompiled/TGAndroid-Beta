package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class iu8 extends zf9 {
    public final Context c;
    public final ju8 d;

    public iu8(ju8 ju8Var, Context context) {
        this.d = ju8Var;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return !((lu8) this.d.n.d.get(bh9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        xu8 xu8Var = (xu8) bh9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        lu8 lu8Var = (lu8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        xu8Var.a(lu8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        xu8Var.c(z2, false);
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        hu8 hu8Var = new hu8(this, this.c);
        hu8Var.setCirclePaintProvider(new me8(this, hu8Var, (byte) 10));
        return new bh9(hu8Var);
    }
}
