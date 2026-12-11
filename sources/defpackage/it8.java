package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class it8 extends xe9 {
    public final Context c;
    public final jt8 d;

    public it8(jt8 jt8Var, Context context) {
        this.d = jt8Var;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return !((lt8) this.d.n.d.get(zf9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        xt8 xt8Var = (xt8) zf9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        lt8 lt8Var = (lt8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        xt8Var.a(lt8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        xt8Var.c(z2, false);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        ht8 ht8Var = new ht8(this, this.c);
        ht8Var.setCirclePaintProvider(new ld8(this, ht8Var, (byte) 9));
        return new zf9(ht8Var);
    }
}
