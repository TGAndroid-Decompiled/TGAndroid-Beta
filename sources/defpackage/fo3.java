package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class fo3 extends FragmentContextView {
    public final byte a1;
    public final zp3 b1;

    public fo3(zp3 zp3Var, Context context, zp3 zp3Var2, byte b) {
        super(context, zp3Var2, true);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = zp3Var;
                super(context, zp3Var2, false);
                return;
            default:
                this.b1 = zp3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        zp3 zp3Var = this.b1;
        switch (b) {
            case 0:
                cq3 cq3Var = zp3Var.O1;
                FrameLayout frameLayout = zp3Var.L1;
                if (i == 0) {
                    z = true;
                }
                cq3Var.j(frameLayout, z, true);
                return;
            default:
                cq3 cq3Var2 = zp3Var.O1;
                FrameLayout frameLayout2 = zp3Var.N1;
                if (i == 0) {
                    z = true;
                }
                cq3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
