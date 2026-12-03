package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class hs1 extends FragmentContextView {
    public final byte X0;
    public final bw1 Y0;

    public hs1(bw1 bw1Var, Context context, bw1 bw1Var2, rtb rtbVar, byte b) {
        super(context, bw1Var2, null, true, rtbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = bw1Var;
                super(context, bw1Var2, null, false, rtbVar);
                return;
            default:
                this.Y0 = bw1Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        bw1 bw1Var = this.Y0;
        switch (b) {
            case 0:
                x02 x02Var = bw1Var.b1;
                FrameLayout frameLayout = bw1Var.p2;
                if (i == 0) {
                    z = true;
                }
                x02Var.j(frameLayout, z, true);
                return;
            default:
                x02 x02Var2 = bw1Var.b1;
                FrameLayout frameLayout2 = bw1Var.n2;
                if (i == 0) {
                    z = true;
                }
                x02Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
