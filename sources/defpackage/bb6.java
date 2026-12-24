package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class bb6 implements vd, rh9 {
    public final byte a;
    public final qb6 b;

    public bb6(qb6 qb6Var, byte b) {
        this.a = b;
        this.b = qb6Var;
    }

    @Override
    public final boolean e(int i, View view) {
        qb6 qb6Var = this.b;
        qb6Var.j1.getOnItemClickListener().e(i, view);
        if (qb6Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        qb6 qb6Var = this.b;
        switch (b) {
            case 0:
                qb6Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                qb6Var.dismiss();
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                qb6Var.V0();
                return;
        }
    }
}
