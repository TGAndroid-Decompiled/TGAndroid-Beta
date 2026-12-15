package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class pa6 implements vd, wf9 {
    public final byte a;
    public final eb6 b;

    public pa6(eb6 eb6Var, byte b) {
        this.a = b;
        this.b = eb6Var;
    }

    @Override
    public final boolean c(int i, View view) {
        eb6 eb6Var = this.b;
        eb6Var.j1.getOnItemClickListener().c(i, view);
        if (eb6Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        eb6 eb6Var = this.b;
        switch (b) {
            case 0:
                eb6Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                eb6Var.dismiss();
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                eb6Var.U0();
                return;
        }
    }
}
