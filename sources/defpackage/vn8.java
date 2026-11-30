package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class vn8 extends k99 {
    public final Context c;
    public final wn8 d;

    public vn8(wn8 wn8Var, Context context) {
        this.d = wn8Var;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return !((yn8) this.d.n.d.get(na9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(na9 na9Var, int i) {
        boolean z;
        jo8 jo8Var = (jo8) na9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        yn8 yn8Var = (yn8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        jo8Var.a(yn8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        jo8Var.c(z2, false);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        un8 un8Var = new un8(this, this.c);
        un8Var.setCirclePaintProvider(new ka8(this, un8Var, (byte) 8));
        return new na9(un8Var);
    }
}
