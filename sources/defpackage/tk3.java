package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class tk3 extends FragmentContextView {
    public final byte X0;
    public final nm3 Y0;

    public tk3(nm3 nm3Var, Context context, nm3 nm3Var2, byte b) {
        super(context, nm3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = nm3Var;
                super(context, nm3Var2, false);
                return;
            default:
                this.Y0 = nm3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        nm3 nm3Var = this.Y0;
        switch (b) {
            case 0:
                qm3 qm3Var = nm3Var.L1;
                FrameLayout frameLayout = nm3Var.I1;
                if (i == 0) {
                    z = true;
                }
                qm3Var.j(frameLayout, z, true);
                return;
            default:
                qm3 qm3Var2 = nm3Var.L1;
                FrameLayout frameLayout2 = nm3Var.K1;
                if (i == 0) {
                    z = true;
                }
                qm3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
