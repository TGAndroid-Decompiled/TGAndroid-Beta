package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class nw2 implements View.OnClickListener {
    public final byte a;
    public final ax2 b;

    public nw2(ax2 ax2Var, byte b) {
        this.a = b;
        this.b = ax2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ax2 ax2Var = this.b;
        switch (b) {
            case 0:
                ax2Var.K = false;
                ax2Var.z.invalidate();
                ax2Var.b();
                return;
            case 1:
                Activity activity = ax2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                        launchActivity.N().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.t0(new PremiumPreviewFragment(0, PremiumPreviewFragment.n0(5)));
                }
                ax2Var.K = false;
                ax2Var.z.invalidate();
                ax2Var.b();
                return;
            case 2:
                yw2 yw2Var = ax2Var.l;
                if (yw2Var != null) {
                    yw2Var.N();
                }
                ax2Var.d();
                return;
            default:
                yw2 yw2Var2 = ax2Var.l;
                if (yw2Var2 != null) {
                    yw2Var2.p();
                }
                ax2Var.d();
                return;
        }
    }
}
