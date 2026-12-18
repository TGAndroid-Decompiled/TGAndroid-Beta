package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class tf6 implements wd, rm9 {
    public final byte a;
    public final ig6 b;

    public tf6(ig6 ig6Var, byte b) {
        this.a = b;
        this.b = ig6Var;
    }

    @Override
    public final boolean d(int i, View view) {
        ig6 ig6Var = this.b;
        ig6Var.m1.getOnItemClickListener().d(i, view);
        if (ig6Var.b2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        ig6 ig6Var = this.b;
        switch (b) {
            case 0:
                ig6Var.E2.presentFragment(new PremiumPreviewFragment(0, null));
                ig6Var.dismiss();
                eeVar.dismiss();
                return;
            default:
                eeVar.dismiss();
                ig6Var.U0();
                return;
        }
    }
}
