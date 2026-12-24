package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class ch6 implements we, ko9 {
    public final byte a;
    public final rh6 b;

    public ch6(rh6 rh6Var, byte b) {
        this.a = b;
        this.b = rh6Var;
    }

    @Override
    public final boolean d(int i, View view) {
        rh6 rh6Var = this.b;
        rh6Var.m1.getOnItemClickListener().d(i, view);
        if (rh6Var.b2 != 19) {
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
        rh6 rh6Var = this.b;
        switch (b) {
            case 0:
                rh6Var.E2.presentFragment(new PremiumPreviewFragment(0, null));
                rh6Var.dismiss();
                efVar.dismiss();
                return;
            default:
                efVar.dismiss();
                rh6Var.V0();
                return;
        }
    }
}
