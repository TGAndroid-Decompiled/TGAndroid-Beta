package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class u03 implements View.OnClickListener {
    public final byte a;
    public final h13 b;

    public u03(h13 h13Var, byte b) {
        this.a = b;
        this.b = h13Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        h13 h13Var = this.b;
        switch (b) {
            case 0:
                h13Var.K = false;
                h13Var.z.invalidate();
                h13Var.b();
                return;
            case 1:
                Activity activity = h13Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.O() != null && launchActivity.O().getLastFragment() != null) {
                        launchActivity.O().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.u0(new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(5)));
                }
                h13Var.K = false;
                h13Var.z.invalidate();
                h13Var.b();
                return;
            case 2:
                f13 f13Var = h13Var.l;
                if (f13Var != null) {
                    f13Var.R();
                }
                h13Var.d();
                return;
            default:
                f13 f13Var2 = h13Var.l;
                if (f13Var2 != null) {
                    f13Var2.v();
                }
                h13Var.d();
                return;
        }
    }
}
