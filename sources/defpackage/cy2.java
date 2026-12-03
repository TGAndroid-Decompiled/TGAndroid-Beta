package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class cy2 implements View.OnClickListener {
    public final byte a;
    public final py2 b;

    public cy2(py2 py2Var, byte b) {
        this.a = b;
        this.b = py2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        py2 py2Var = this.b;
        switch (b) {
            case 0:
                py2Var.K = false;
                py2Var.z.invalidate();
                py2Var.b();
                return;
            case 1:
                Activity activity = py2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                        launchActivity.N().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.t0(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(5)));
                }
                py2Var.K = false;
                py2Var.z.invalidate();
                py2Var.b();
                return;
            case 2:
                ny2 ny2Var = py2Var.l;
                if (ny2Var != null) {
                    ny2Var.N();
                }
                py2Var.d();
                return;
            default:
                ny2 ny2Var2 = py2Var.l;
                if (ny2Var2 != null) {
                    ny2Var2.p();
                }
                py2Var.d();
                return;
        }
    }
}
