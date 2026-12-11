package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class gk3 extends FragmentContextView {
    public final byte X0;
    public final am3 Y0;

    public gk3(am3 am3Var, Context context, am3 am3Var2, byte b) {
        super(context, am3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = am3Var;
                super(context, am3Var2, false);
                return;
            default:
                this.Y0 = am3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        am3 am3Var = this.Y0;
        switch (b) {
            case 0:
                dm3 dm3Var = am3Var.L1;
                FrameLayout frameLayout = am3Var.I1;
                if (i == 0) {
                    z = true;
                }
                dm3Var.j(frameLayout, z, true);
                return;
            default:
                dm3 dm3Var2 = am3Var.L1;
                FrameLayout frameLayout2 = am3Var.K1;
                if (i == 0) {
                    z = true;
                }
                dm3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
