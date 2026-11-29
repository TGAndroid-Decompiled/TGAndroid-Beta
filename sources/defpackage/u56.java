package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class u56 implements fe, k99 {
    public final byte a;
    public final j66 b;

    public u56(j66 j66Var, byte b) {
        this.a = b;
        this.b = j66Var;
    }

    @Override
    public final boolean d(int i, View view) {
        j66 j66Var = this.b;
        j66Var.n1.getOnItemClickListener().d(i, view);
        if (j66Var.c2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        j66 j66Var = this.b;
        switch (b) {
            case 0:
                j66Var.F2.presentFragment(new PremiumPreviewFragment(0, null));
                j66Var.dismiss();
                ieVar.dismiss();
                return;
            default:
                ieVar.dismiss();
                j66Var.a1();
                return;
        }
    }
}
