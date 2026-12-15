package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class na6 implements vd, uf9 {
    public final byte a;
    public final cb6 b;

    public na6(cb6 cb6Var, byte b) {
        this.a = b;
        this.b = cb6Var;
    }

    @Override
    public final boolean c(int i, View view) {
        cb6 cb6Var = this.b;
        cb6Var.j1.getOnItemClickListener().c(i, view);
        if (cb6Var.Y1 != 19) {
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
        cb6 cb6Var = this.b;
        switch (b) {
            case 0:
                cb6Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                cb6Var.dismiss();
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                cb6Var.U0();
                return;
        }
    }
}
