package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class ix2 implements View.OnClickListener {
    public final byte a;
    public final vx2 b;

    public ix2(vx2 vx2Var, byte b) {
        this.a = b;
        this.b = vx2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        vx2 vx2Var = this.b;
        switch (b) {
            case 0:
                vx2Var.K = false;
                vx2Var.z.invalidate();
                vx2Var.b();
                return;
            case 1:
                Activity activity = vx2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                        launchActivity.N().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.t0(new PremiumPreviewFragment(0, PremiumPreviewFragment.o0(5)));
                }
                vx2Var.K = false;
                vx2Var.z.invalidate();
                vx2Var.b();
                return;
            case 2:
                tx2 tx2Var = vx2Var.l;
                if (tx2Var != null) {
                    tx2Var.N();
                }
                vx2Var.d();
                return;
            default:
                tx2 tx2Var2 = vx2Var.l;
                if (tx2Var2 != null) {
                    tx2Var2.p();
                }
                vx2Var.d();
                return;
        }
    }
}
