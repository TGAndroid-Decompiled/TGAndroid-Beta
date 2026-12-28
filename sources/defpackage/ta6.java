package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class ta6 implements re, af9 {
    public final byte a;
    public final gb6 b;

    public ta6(gb6 gb6Var, byte b) {
        this.a = b;
        this.b = gb6Var;
    }

    @Override
    public final boolean f(int i, View view) {
        gb6 gb6Var = this.b;
        gb6Var.m1.getOnItemClickListener().f(i, view);
        if (gb6Var.b2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        gb6 gb6Var = this.b;
        switch (b) {
            case 0:
                gb6Var.E2.presentFragment(new PremiumPreviewFragment(0, null));
                gb6Var.dismiss();
                zeVar.dismiss();
                return;
            default:
                zeVar.dismiss();
                gb6Var.V0();
                return;
        }
    }
}
