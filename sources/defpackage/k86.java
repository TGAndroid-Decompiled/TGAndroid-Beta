package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class k86 implements td, sd9 {
    public final byte a;
    public final z86 b;

    public k86(z86 z86Var, byte b) {
        this.a = b;
        this.b = z86Var;
    }

    @Override
    public final boolean d(int i, View view) {
        z86 z86Var = this.b;
        z86Var.j1.getOnItemClickListener().d(i, view);
        if (z86Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        z86 z86Var = this.b;
        switch (b) {
            case 0:
                z86Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                z86Var.dismiss();
                wdVar.dismiss();
                return;
            default:
                wdVar.dismiss();
                z86Var.U0();
                return;
        }
    }
}
