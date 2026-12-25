package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class ah6 implements we, kn9 {
    public final byte a;
    public final ph6 b;

    public ah6(ph6 ph6Var, byte b) {
        this.a = b;
        this.b = ph6Var;
    }

    @Override
    public final boolean d(int i, View view) {
        ph6 ph6Var = this.b;
        ph6Var.m1.getOnItemClickListener().d(i, view);
        if (ph6Var.b2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ph6 ph6Var = this.b;
        switch (b) {
            case 0:
                ph6Var.E2.presentFragment(new PremiumPreviewFragment(0, null));
                ph6Var.dismiss();
                efVar.dismiss();
                return;
            default:
                efVar.dismiss();
                ph6Var.V0();
                return;
        }
    }
}
