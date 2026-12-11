package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class qs1 extends FragmentContextView {
    public final byte X0;
    public final hw1 Y0;

    public qs1(hw1 hw1Var, Context context, hw1 hw1Var2, ewb ewbVar, byte b) {
        super(context, hw1Var2, null, true, ewbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = hw1Var;
                super(context, hw1Var2, null, false, ewbVar);
                return;
            default:
                this.Y0 = hw1Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        hw1 hw1Var = this.Y0;
        switch (b) {
            case 0:
                d12 d12Var = hw1Var.b1;
                FrameLayout frameLayout = hw1Var.p2;
                if (i == 0) {
                    z = true;
                }
                d12Var.j(frameLayout, z, true);
                return;
            default:
                d12 d12Var2 = hw1Var.b1;
                FrameLayout frameLayout2 = hw1Var.n2;
                if (i == 0) {
                    z = true;
                }
                d12Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
