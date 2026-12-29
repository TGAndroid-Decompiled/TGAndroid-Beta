package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class cy2 implements View.OnClickListener {
    public final byte a;
    public final oy2 b;

    public cy2(oy2 oy2Var, byte b) {
        this.a = b;
        this.b = oy2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        oy2 oy2Var = this.b;
        switch (b) {
            case 0:
                oy2Var.K = false;
                oy2Var.z.invalidate();
                oy2Var.b();
                return;
            case 1:
                Activity activity = oy2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.O() != null && launchActivity.O().getLastFragment() != null) {
                        launchActivity.O().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.u0(new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(5)));
                }
                oy2Var.K = false;
                oy2Var.z.invalidate();
                oy2Var.b();
                return;
            case 2:
                my2 my2Var = oy2Var.l;
                if (my2Var != null) {
                    my2Var.I1();
                }
                oy2Var.d();
                return;
            default:
                my2 my2Var2 = oy2Var.l;
                if (my2Var2 != null) {
                    my2Var2.M();
                }
                oy2Var.d();
                return;
        }
    }
}
