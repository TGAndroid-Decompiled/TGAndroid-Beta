package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class ay2 implements View.OnClickListener {
    public final byte a;
    public final my2 b;

    public ay2(my2 my2Var, byte b) {
        this.a = b;
        this.b = my2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        my2 my2Var = this.b;
        switch (b) {
            case 0:
                my2Var.K = false;
                my2Var.z.invalidate();
                my2Var.b();
                return;
            case 1:
                Activity activity = my2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.O() != null && launchActivity.O().getLastFragment() != null) {
                        launchActivity.O().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.u0(new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(5)));
                }
                my2Var.K = false;
                my2Var.z.invalidate();
                my2Var.b();
                return;
            case 2:
                ky2 ky2Var = my2Var.l;
                if (ky2Var != null) {
                    ky2Var.H1();
                }
                my2Var.d();
                return;
            default:
                ky2 ky2Var2 = my2Var.l;
                if (ky2Var2 != null) {
                    ky2Var2.S();
                }
                my2Var.d();
                return;
        }
    }
}
