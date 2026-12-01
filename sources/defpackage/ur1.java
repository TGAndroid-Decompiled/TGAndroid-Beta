package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class ur1 extends FragmentContextView {
    public final byte X0;
    public final ov1 Y0;

    public ur1(ov1 ov1Var, Context context, ov1 ov1Var2, ysb ysbVar, byte b) {
        super(context, ov1Var2, null, true, ysbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = ov1Var;
                super(context, ov1Var2, null, false, ysbVar);
                return;
            default:
                this.Y0 = ov1Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        ov1 ov1Var = this.Y0;
        switch (b) {
            case 0:
                k02 k02Var = ov1Var.b1;
                FrameLayout frameLayout = ov1Var.p2;
                if (i == 0) {
                    z = true;
                }
                k02Var.j(frameLayout, z, true);
                return;
            default:
                k02 k02Var2 = ov1Var.b1;
                FrameLayout frameLayout2 = ov1Var.n2;
                if (i == 0) {
                    z = true;
                }
                k02Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
