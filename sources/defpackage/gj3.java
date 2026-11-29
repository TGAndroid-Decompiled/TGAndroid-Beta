package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class gj3 extends FragmentContextView {
    public final byte X0;
    public final bl3 Y0;

    public gj3(bl3 bl3Var, Context context, bl3 bl3Var2, byte b) {
        super(context, bl3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = bl3Var;
                super(context, bl3Var2, false);
                return;
            default:
                this.Y0 = bl3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        bl3 bl3Var = this.Y0;
        switch (b) {
            case 0:
                el3 el3Var = bl3Var.L1;
                FrameLayout frameLayout = bl3Var.I1;
                if (i == 0) {
                    z = true;
                }
                el3Var.j(frameLayout, z, true);
                return;
            default:
                el3 el3Var2 = bl3Var.L1;
                FrameLayout frameLayout2 = bl3Var.K1;
                if (i == 0) {
                    z = true;
                }
                el3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
