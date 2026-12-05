package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class f86 implements nd, jd9 {
    public final byte a;
    public final u86 b;

    public f86(u86 u86Var, byte b) {
        this.a = b;
        this.b = u86Var;
    }

    @Override
    public final boolean c(int i, View view) {
        u86 u86Var = this.b;
        u86Var.j1.getOnItemClickListener().c(i, view);
        if (u86Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        u86 u86Var = this.b;
        switch (b) {
            case 0:
                u86Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                u86Var.dismiss();
                qdVar.dismiss();
                return;
            default:
                qdVar.dismiss();
                u86Var.U0();
                return;
        }
    }
}
