package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class ko3 extends FragmentContextView {
    public final byte a1;
    public final eq3 b1;

    public ko3(eq3 eq3Var, Context context, eq3 eq3Var2, byte b) {
        super(context, eq3Var2, true);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = eq3Var;
                super(context, eq3Var2, false);
                return;
            default:
                this.b1 = eq3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        eq3 eq3Var = this.b1;
        switch (b) {
            case 0:
                hq3 hq3Var = eq3Var.O1;
                FrameLayout frameLayout = eq3Var.L1;
                if (i == 0) {
                    z = true;
                }
                hq3Var.j(frameLayout, z, true);
                return;
            default:
                hq3 hq3Var2 = eq3Var.O1;
                FrameLayout frameLayout2 = eq3Var.N1;
                if (i == 0) {
                    z = true;
                }
                hq3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
