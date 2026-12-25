package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class u19 extends tn9 {
    public final Context c;
    public final v19 d;

    public u19(v19 v19Var, Context context) {
        this.d = v19Var;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return !((x19) this.d.n.d.get(vo9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        i29 i29Var = (i29) vo9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        x19 x19Var = (x19) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        i29Var.a(x19Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        i29Var.c(z2, false);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        t19 t19Var = new t19(this, this.c);
        t19Var.setCirclePaintProvider(new nk8(this, t19Var, (byte) 12));
        return new vo9(t19Var);
    }
}
