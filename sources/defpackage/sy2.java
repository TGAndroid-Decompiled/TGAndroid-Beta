package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class sy2 implements View.OnClickListener {
    public final byte a;
    public final fz2 b;

    public sy2(fz2 fz2Var, byte b) {
        this.a = b;
        this.b = fz2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        fz2 fz2Var = this.b;
        switch (b) {
            case 0:
                fz2Var.K = false;
                fz2Var.z.invalidate();
                fz2Var.b();
                return;
            case 1:
                Activity activity = fz2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.O() != null && launchActivity.O().getLastFragment() != null) {
                        launchActivity.O().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.u0(new PremiumPreviewFragment(0, PremiumPreviewFragment.q0(5)));
                }
                fz2Var.K = false;
                fz2Var.z.invalidate();
                fz2Var.b();
                return;
            case 2:
                dz2 dz2Var = fz2Var.l;
                if (dz2Var != null) {
                    dz2Var.N();
                }
                fz2Var.d();
                return;
            default:
                dz2 dz2Var2 = fz2Var.l;
                if (dz2Var2 != null) {
                    dz2Var2.q();
                }
                fz2Var.d();
                return;
        }
    }
}
