package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class q96 implements vd, xe9 {
    public final byte a;
    public final fa6 b;

    public q96(fa6 fa6Var, byte b) {
        this.a = b;
        this.b = fa6Var;
    }

    @Override
    public final boolean d(int i, View view) {
        fa6 fa6Var = this.b;
        fa6Var.j1.getOnItemClickListener().d(i, view);
        if (fa6Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        fa6 fa6Var = this.b;
        switch (b) {
            case 0:
                fa6Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                fa6Var.dismiss();
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                fa6Var.U0();
                return;
        }
    }
}
