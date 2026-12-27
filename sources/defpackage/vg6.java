package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class vg6 implements ve, eo9 {
    public final byte a;
    public final kh6 b;

    public vg6(kh6 kh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
    }

    @Override
    public final boolean e(int i, View view) {
        kh6 kh6Var = this.b;
        kh6Var.m1.getOnItemClickListener().e(i, view);
        if (kh6Var.b2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                kh6Var.E2.presentFragment(new PremiumPreviewFragment(0, null));
                kh6Var.dismiss();
                dfVar.dismiss();
                return;
            default:
                dfVar.dismiss();
                kh6Var.V0();
                return;
        }
    }
}
