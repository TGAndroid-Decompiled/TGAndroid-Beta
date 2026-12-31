package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class nw2 implements View.OnClickListener {
    public final byte a;
    public final zw2 b;

    public nw2(zw2 zw2Var, byte b) {
        this.a = b;
        this.b = zw2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zw2 zw2Var = this.b;
        switch (b) {
            case 0:
                zw2Var.K = false;
                zw2Var.z.invalidate();
                zw2Var.b();
                return;
            case 1:
                Activity activity = zw2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.O() != null && launchActivity.O().getLastFragment() != null) {
                        launchActivity.O().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.u0(new PremiumPreviewFragment(0, PremiumPreviewFragment.w0(5)));
                }
                zw2Var.K = false;
                zw2Var.z.invalidate();
                zw2Var.b();
                return;
            case 2:
                xw2 xw2Var = zw2Var.l;
                if (xw2Var != null) {
                    xw2Var.C1();
                }
                zw2Var.d();
                return;
            default:
                xw2 xw2Var2 = zw2Var.l;
                if (xw2Var2 != null) {
                    xw2Var2.Q();
                }
                zw2Var.d();
                return;
        }
    }
}
