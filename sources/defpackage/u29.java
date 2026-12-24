package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class u29 extends to9 {
    public final Context c;
    public final v29 d;

    public u29(v29 v29Var, Context context) {
        this.d = v29Var;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return !((x29) this.d.n.d.get(vp9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        i39 i39Var = (i39) vp9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        x29 x29Var = (x29) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        i39Var.a(x29Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        i39Var.c(z2, false);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        t29 t29Var = new t29(this, this.c);
        t29Var.setCirclePaintProvider(new ol8(this, t29Var, (byte) 12));
        return new vp9(t29Var);
    }
}
