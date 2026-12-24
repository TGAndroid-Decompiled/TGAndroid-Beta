package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class gw8 extends ai9 {
    public final Context c;
    public final hw8 d;

    public gw8(hw8 hw8Var, Context context) {
        this.d = hw8Var;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return !((jw8) this.d.n.d.get(cj9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        uw8 uw8Var = (uw8) cj9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        jw8 jw8Var = (jw8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        uw8Var.a(jw8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        uw8Var.c(z2, false);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        fw8 fw8Var = new fw8(this, this.c);
        fw8Var.setCirclePaintProvider(new if8(this, fw8Var, (byte) 11));
        return new cj9(fw8Var);
    }
}
