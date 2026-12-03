package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class t76 implements md, bc9 {
    public final byte a;
    public final i86 b;

    public t76(i86 i86Var, byte b) {
        this.a = b;
        this.b = i86Var;
    }

    @Override
    public final boolean c(int i, View view) {
        i86 i86Var = this.b;
        i86Var.j1.getOnItemClickListener().c(i, view);
        if (i86Var.Y1 != 19) {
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
        i86 i86Var = this.b;
        switch (b) {
            case 0:
                i86Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                i86Var.dismiss();
                pdVar.dismiss();
                return;
            default:
                pdVar.dismiss();
                i86Var.U0();
                return;
        }
    }
}
