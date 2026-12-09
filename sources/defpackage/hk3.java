package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class hk3 extends FragmentContextView {
    public final byte X0;
    public final bm3 Y0;

    public hk3(bm3 bm3Var, Context context, bm3 bm3Var2, byte b) {
        super(context, bm3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = bm3Var;
                super(context, bm3Var2, false);
                return;
            default:
                this.Y0 = bm3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        bm3 bm3Var = this.Y0;
        switch (b) {
            case 0:
                em3 em3Var = bm3Var.L1;
                FrameLayout frameLayout = bm3Var.I1;
                if (i == 0) {
                    z = true;
                }
                em3Var.j(frameLayout, z, true);
                return;
            default:
                em3 em3Var2 = bm3Var.L1;
                FrameLayout frameLayout2 = bm3Var.K1;
                if (i == 0) {
                    z = true;
                }
                em3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
