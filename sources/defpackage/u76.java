package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class u76 implements md, cc9 {
    public final byte a;
    public final j86 b;

    public u76(j86 j86Var, byte b) {
        this.a = b;
        this.b = j86Var;
    }

    @Override
    public final boolean c(int i, View view) {
        j86 j86Var = this.b;
        j86Var.j1.getOnItemClickListener().c(i, view);
        if (j86Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        j86 j86Var = this.b;
        switch (b) {
            case 0:
                j86Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                j86Var.dismiss();
                pdVar.dismiss();
                return;
            default:
                pdVar.dismiss();
                j86Var.U0();
                return;
        }
    }
}
