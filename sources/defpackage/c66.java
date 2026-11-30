package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class c66 implements fd, ha9 {
    public final byte a;
    public final s66 b;

    public c66(s66 s66Var, byte b) {
        this.a = b;
        this.b = s66Var;
    }

    @Override
    public final boolean d(int i, View view) {
        s66 s66Var = this.b;
        s66Var.n1.getOnItemClickListener().d(i, view);
        if (s66Var.c2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        s66 s66Var = this.b;
        switch (b) {
            case 0:
                s66Var.F2.presentFragment(new PremiumPreviewFragment(0, null));
                s66Var.dismiss();
                idVar.dismiss();
                return;
            default:
                idVar.dismiss();
                s66Var.a1();
                return;
        }
    }
}
