package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class o96 implements ud, oe9 {
    public final byte a;
    public final da6 b;

    public o96(da6 da6Var, byte b) {
        this.a = b;
        this.b = da6Var;
    }

    @Override
    public final boolean d(int i, View view) {
        da6 da6Var = this.b;
        da6Var.j1.getOnItemClickListener().d(i, view);
        if (da6Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        da6 da6Var = this.b;
        switch (b) {
            case 0:
                da6Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                da6Var.dismiss();
                ceVar.dismiss();
                return;
            default:
                ceVar.dismiss();
                da6Var.U0();
                return;
        }
    }
}
