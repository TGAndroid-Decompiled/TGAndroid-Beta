package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class ej3 extends FragmentContextView {
    public final byte X0;
    public final yk3 Y0;

    public ej3(yk3 yk3Var, Context context, yk3 yk3Var2, byte b) {
        super(context, yk3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = yk3Var;
                super(context, yk3Var2, false);
                return;
            default:
                this.Y0 = yk3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        yk3 yk3Var = this.Y0;
        switch (b) {
            case 0:
                bl3 bl3Var = yk3Var.L1;
                FrameLayout frameLayout = yk3Var.I1;
                if (i == 0) {
                    z = true;
                }
                bl3Var.j(frameLayout, z, true);
                return;
            default:
                bl3 bl3Var2 = yk3Var.L1;
                FrameLayout frameLayout2 = yk3Var.K1;
                if (i == 0) {
                    z = true;
                }
                bl3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
