package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class uk3 extends FragmentContextView {
    public final byte X0;
    public final om3 Y0;

    public uk3(om3 om3Var, Context context, om3 om3Var2, byte b) {
        super(context, om3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = om3Var;
                super(context, om3Var2, false);
                return;
            default:
                this.Y0 = om3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        om3 om3Var = this.Y0;
        switch (b) {
            case 0:
                rm3 rm3Var = om3Var.L1;
                FrameLayout frameLayout = om3Var.I1;
                if (i == 0) {
                    z = true;
                }
                rm3Var.j(frameLayout, z, true);
                return;
            default:
                rm3 rm3Var2 = om3Var.L1;
                FrameLayout frameLayout2 = om3Var.K1;
                if (i == 0) {
                    z = true;
                }
                rm3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
