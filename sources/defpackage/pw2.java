package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class pw2 implements View.OnClickListener {
    public final byte a;
    public final cx2 b;

    public pw2(cx2 cx2Var, byte b) {
        this.a = b;
        this.b = cx2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cx2 cx2Var = this.b;
        switch (b) {
            case 0:
                cx2Var.K = false;
                cx2Var.z.invalidate();
                cx2Var.b();
                return;
            case 1:
                Activity activity = cx2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                        launchActivity.N().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.t0(new PremiumPreviewFragment(0, PremiumPreviewFragment.o0(5)));
                }
                cx2Var.K = false;
                cx2Var.z.invalidate();
                cx2Var.b();
                return;
            case 2:
                ax2 ax2Var = cx2Var.l;
                if (ax2Var != null) {
                    ax2Var.N();
                }
                cx2Var.d();
                return;
            default:
                ax2 ax2Var2 = cx2Var.l;
                if (ax2Var2 != null) {
                    ax2Var2.p();
                }
                cx2Var.d();
                return;
        }
    }
}
