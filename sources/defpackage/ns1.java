package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class ns1 extends FragmentContextView {
    public final byte X0;
    public final gw1 Y0;

    public ns1(gw1 gw1Var, Context context, gw1 gw1Var2, nvb nvbVar, byte b) {
        super(context, gw1Var2, null, true, nvbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = gw1Var;
                super(context, gw1Var2, null, false, nvbVar);
                return;
            default:
                this.Y0 = gw1Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        gw1 gw1Var = this.Y0;
        switch (b) {
            case 0:
                c12 c12Var = gw1Var.b1;
                FrameLayout frameLayout = gw1Var.p2;
                if (i == 0) {
                    z = true;
                }
                c12Var.j(frameLayout, z, true);
                return;
            default:
                c12 c12Var2 = gw1Var.b1;
                FrameLayout frameLayout2 = gw1Var.n2;
                if (i == 0) {
                    z = true;
                }
                c12Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
