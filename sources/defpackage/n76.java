package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class n76 implements te, hb9 {
    public final byte a;
    public final z76 b;

    public n76(z76 z76Var, byte b) {
        this.a = b;
        this.b = z76Var;
    }

    @Override
    public final boolean f(int i, View view) {
        z76 z76Var = this.b;
        z76Var.m1.getOnItemClickListener().f(i, view);
        if (z76Var.b2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        z76 z76Var = this.b;
        switch (b) {
            case 0:
                z76Var.E2.presentFragment(new PremiumPreviewFragment(0, null));
                z76Var.dismiss();
                bfVar.dismiss();
                return;
            default:
                bfVar.dismiss();
                z76Var.V0();
                return;
        }
    }
}
