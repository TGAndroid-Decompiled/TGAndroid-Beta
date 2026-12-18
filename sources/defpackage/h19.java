package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class h19 extends an9 {
    public final Context c;
    public final i19 d;

    public h19(i19 i19Var, Context context) {
        this.d = i19Var;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return !((k19) this.d.n.d.get(co9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        v19 v19Var = (v19) co9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        k19 k19Var = (k19) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        v19Var.a(k19Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        v19Var.c(z2, false);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        g19 g19Var = new g19(this, this.c);
        g19Var.setCirclePaintProvider(new kk8(this, g19Var, (byte) 11));
        return new co9(g19Var);
    }
}
