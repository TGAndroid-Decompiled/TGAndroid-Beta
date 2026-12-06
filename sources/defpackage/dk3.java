package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class dk3 extends FragmentContextView {
    public final byte X0;
    public final xl3 Y0;

    public dk3(xl3 xl3Var, Context context, xl3 xl3Var2, byte b) {
        super(context, xl3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = xl3Var;
                super(context, xl3Var2, false);
                return;
            default:
                this.Y0 = xl3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        xl3 xl3Var = this.Y0;
        switch (b) {
            case 0:
                am3 am3Var = xl3Var.L1;
                FrameLayout frameLayout = xl3Var.I1;
                if (i == 0) {
                    z = true;
                }
                am3Var.j(frameLayout, z, true);
                return;
            default:
                am3 am3Var2 = xl3Var.L1;
                FrameLayout frameLayout2 = xl3Var.K1;
                if (i == 0) {
                    z = true;
                }
                am3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
