package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class ka6 implements vd, qf9 {
    public final byte a;
    public final za6 b;

    public ka6(za6 za6Var, byte b) {
        this.a = b;
        this.b = za6Var;
    }

    @Override
    public final boolean c(int i, View view) {
        za6 za6Var = this.b;
        za6Var.j1.getOnItemClickListener().c(i, view);
        if (za6Var.Y1 != 19) {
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
        za6 za6Var = this.b;
        switch (b) {
            case 0:
                za6Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                za6Var.dismiss();
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                za6Var.U0();
                return;
        }
    }
}
