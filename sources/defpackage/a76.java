package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class a76 implements ed, jb9 {
    public final byte a;
    public final p76 b;

    public a76(p76 p76Var, byte b) {
        this.a = b;
        this.b = p76Var;
    }

    @Override
    public final boolean c(int i, View view) {
        p76 p76Var = this.b;
        p76Var.j1.getOnItemClickListener().c(i, view);
        if (p76Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        p76 p76Var = this.b;
        switch (b) {
            case 0:
                p76Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                p76Var.dismiss();
                hdVar.dismiss();
                return;
            default:
                hdVar.dismiss();
                p76Var.U0();
                return;
        }
    }
}
