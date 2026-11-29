package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class do8 extends t99 {
    public final Context c;
    public final eo8 d;

    public do8(eo8 eo8Var, Context context) {
        this.d = eo8Var;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return !((go8) this.d.n.d.get(xa9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        ro8 ro8Var = (ro8) xa9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        go8 go8Var = (go8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        ro8Var.a(go8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        ro8Var.c(z2, false);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        co8 co8Var = new co8(this, this.c);
        co8Var.setCirclePaintProvider(new va8(this, co8Var, (byte) 8));
        return new xa9(co8Var);
    }
}
