package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class kx2 implements View.OnClickListener {
    public final byte a;
    public final xx2 b;

    public kx2(xx2 xx2Var, byte b) {
        this.a = b;
        this.b = xx2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xx2 xx2Var = this.b;
        switch (b) {
            case 0:
                xx2Var.K = false;
                xx2Var.z.invalidate();
                xx2Var.b();
                return;
            case 1:
                Activity activity = xx2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                        launchActivity.N().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.t0(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(5)));
                }
                xx2Var.K = false;
                xx2Var.z.invalidate();
                xx2Var.b();
                return;
            case 2:
                vx2 vx2Var = xx2Var.l;
                if (vx2Var != null) {
                    vx2Var.N();
                }
                xx2Var.d();
                return;
            default:
                vx2 vx2Var2 = xx2Var.l;
                if (vx2Var2 != null) {
                    vx2Var2.q();
                }
                xx2Var.d();
                return;
        }
    }
}
