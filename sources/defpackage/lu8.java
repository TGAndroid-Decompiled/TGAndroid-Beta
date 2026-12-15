package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class lu8 extends cg9 {
    public final Context c;
    public final mu8 d;

    public lu8(mu8 mu8Var, Context context) {
        this.d = mu8Var;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return !((ou8) this.d.n.d.get(eh9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        av8 av8Var = (av8) eh9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        ou8 ou8Var = (ou8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        av8Var.a(ou8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        av8Var.c(z2, false);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        ku8 ku8Var = new ku8(this, this.c);
        ku8Var.setCirclePaintProvider(new pe8(this, ku8Var, (byte) 10));
        return new eh9(ku8Var);
    }
}
