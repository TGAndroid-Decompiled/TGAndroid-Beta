package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class li3 extends FragmentContextView {
    public final byte X0;
    public final gk3 Y0;

    public li3(gk3 gk3Var, Context context, gk3 gk3Var2, byte b) {
        super(context, gk3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = gk3Var;
                super(context, gk3Var2, false);
                return;
            default:
                this.Y0 = gk3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        gk3 gk3Var = this.Y0;
        switch (b) {
            case 0:
                jk3 jk3Var = gk3Var.L1;
                FrameLayout frameLayout = gk3Var.I1;
                if (i == 0) {
                    z = true;
                }
                jk3Var.j(frameLayout, z, true);
                return;
            default:
                jk3 jk3Var2 = gk3Var.L1;
                FrameLayout frameLayout2 = gk3Var.K1;
                if (i == 0) {
                    z = true;
                }
                jk3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
