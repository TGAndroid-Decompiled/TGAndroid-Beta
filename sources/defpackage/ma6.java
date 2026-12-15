package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class ma6 implements vd, tf9 {
    public final byte a;
    public final bb6 b;

    public ma6(bb6 bb6Var, byte b) {
        this.a = b;
        this.b = bb6Var;
    }

    @Override
    public final boolean c(int i, View view) {
        bb6 bb6Var = this.b;
        bb6Var.j1.getOnItemClickListener().c(i, view);
        if (bb6Var.Y1 != 19) {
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
        bb6 bb6Var = this.b;
        switch (b) {
            case 0:
                bb6Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                bb6Var.dismiss();
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                bb6Var.U0();
                return;
        }
    }
}
