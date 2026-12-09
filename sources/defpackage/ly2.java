package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class ly2 implements View.OnClickListener {
    public final byte a;
    public final yy2 b;

    public ly2(yy2 yy2Var, byte b) {
        this.a = b;
        this.b = yy2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        yy2 yy2Var = this.b;
        switch (b) {
            case 0:
                yy2Var.K = false;
                yy2Var.z.invalidate();
                yy2Var.b();
                return;
            case 1:
                Activity activity = yy2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                        launchActivity.N().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.t0(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(5)));
                }
                yy2Var.K = false;
                yy2Var.z.invalidate();
                yy2Var.b();
                return;
            case 2:
                wy2 wy2Var = yy2Var.l;
                if (wy2Var != null) {
                    wy2Var.N();
                }
                yy2Var.d();
                return;
            default:
                wy2 wy2Var2 = yy2Var.l;
                if (wy2Var2 != null) {
                    wy2Var2.p();
                }
                yy2Var.d();
                return;
        }
    }
}
