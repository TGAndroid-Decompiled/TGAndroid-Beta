package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class st8 extends gf9 {
    public final Context c;
    public final tt8 d;

    public st8(tt8 tt8Var, Context context) {
        this.d = tt8Var;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return !((vt8) this.d.n.d.get(ig9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        hu8 hu8Var = (hu8) ig9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        vt8 vt8Var = (vt8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        hu8Var.a(vt8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        hu8Var.c(z2, false);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        rt8 rt8Var = new rt8(this, this.c);
        rt8Var.setCirclePaintProvider(new gg8(this, rt8Var, (byte) 8));
        return new ig9(rt8Var);
    }
}
