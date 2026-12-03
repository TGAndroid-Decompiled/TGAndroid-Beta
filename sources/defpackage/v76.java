package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class v76 implements nd, cc9 {
    public final byte a;
    public final k86 b;

    public v76(k86 k86Var, byte b) {
        this.a = b;
        this.b = k86Var;
    }

    @Override
    public final boolean c(int i, View view) {
        k86 k86Var = this.b;
        k86Var.j1.getOnItemClickListener().c(i, view);
        if (k86Var.Y1 != 19) {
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
        k86 k86Var = this.b;
        switch (b) {
            case 0:
                k86Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                k86Var.dismiss();
                qdVar.dismiss();
                return;
            default:
                qdVar.dismiss();
                k86Var.U0();
                return;
        }
    }
}
