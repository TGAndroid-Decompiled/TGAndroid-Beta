package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class ii3 extends FragmentContextView {
    public final byte X0;
    public final dk3 Y0;

    public ii3(dk3 dk3Var, Context context, dk3 dk3Var2, byte b) {
        super(context, dk3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = dk3Var;
                super(context, dk3Var2, false);
                return;
            default:
                this.Y0 = dk3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        dk3 dk3Var = this.Y0;
        switch (b) {
            case 0:
                gk3 gk3Var = dk3Var.L1;
                FrameLayout frameLayout = dk3Var.I1;
                if (i == 0) {
                    z = true;
                }
                gk3Var.j(frameLayout, z, true);
                return;
            default:
                gk3 gk3Var2 = dk3Var.L1;
                FrameLayout frameLayout2 = dk3Var.K1;
                if (i == 0) {
                    z = true;
                }
                gk3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
