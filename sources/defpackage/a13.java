package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class a13 implements View.OnClickListener {
    public final byte a;
    public final n13 b;

    public a13(n13 n13Var, byte b) {
        this.a = b;
        this.b = n13Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        n13 n13Var = this.b;
        switch (b) {
            case 0:
                n13Var.K = false;
                n13Var.z.invalidate();
                n13Var.b();
                return;
            case 1:
                Activity activity = n13Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.O() != null && launchActivity.O().getLastFragment() != null) {
                        launchActivity.O().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.u0(new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(5)));
                }
                n13Var.K = false;
                n13Var.z.invalidate();
                n13Var.b();
                return;
            case 2:
                l13 l13Var = n13Var.l;
                if (l13Var != null) {
                    l13Var.R();
                }
                n13Var.d();
                return;
            default:
                l13 l13Var2 = n13Var.l;
                if (l13Var2 != null) {
                    l13Var2.u();
                }
                n13Var.d();
                return;
        }
    }
}
