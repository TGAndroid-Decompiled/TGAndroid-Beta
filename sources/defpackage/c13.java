package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class c13 implements View.OnClickListener {
    public final byte a;
    public final p13 b;

    public c13(p13 p13Var, byte b) {
        this.a = b;
        this.b = p13Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        p13 p13Var = this.b;
        switch (b) {
            case 0:
                p13Var.K = false;
                p13Var.z.invalidate();
                p13Var.b();
                return;
            case 1:
                Activity activity = p13Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.O() != null && launchActivity.O().getLastFragment() != null) {
                        launchActivity.O().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.u0(new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(5)));
                }
                p13Var.K = false;
                p13Var.z.invalidate();
                p13Var.b();
                return;
            case 2:
                n13 n13Var = p13Var.l;
                if (n13Var != null) {
                    n13Var.R();
                }
                p13Var.d();
                return;
            default:
                n13 n13Var2 = p13Var.l;
                if (n13Var2 != null) {
                    n13Var2.u();
                }
                p13Var.d();
                return;
        }
    }
}
