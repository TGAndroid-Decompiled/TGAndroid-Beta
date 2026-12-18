package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class hn3 extends FragmentContextView {
    public final byte a1;
    public final bp3 b1;

    public hn3(bp3 bp3Var, Context context, bp3 bp3Var2, byte b) {
        super(context, bp3Var2, true);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = bp3Var;
                super(context, bp3Var2, false);
                return;
            default:
                this.b1 = bp3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        bp3 bp3Var = this.b1;
        switch (b) {
            case 0:
                ep3 ep3Var = bp3Var.O1;
                FrameLayout frameLayout = bp3Var.L1;
                if (i == 0) {
                    z = true;
                }
                ep3Var.j(frameLayout, z, true);
                return;
            default:
                ep3 ep3Var2 = bp3Var.O1;
                FrameLayout frameLayout2 = bp3Var.N1;
                if (i == 0) {
                    z = true;
                }
                ep3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
