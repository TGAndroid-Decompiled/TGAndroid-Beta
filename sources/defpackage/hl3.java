package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class hl3 extends FragmentContextView {
    public final byte a1;
    public final zm3 b1;

    public hl3(zm3 zm3Var, Context context, zm3 zm3Var2, byte b) {
        super(context, zm3Var2, true);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = zm3Var;
                super(context, zm3Var2, false);
                return;
            default:
                this.b1 = zm3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        zm3 zm3Var = this.b1;
        switch (b) {
            case 0:
                cn3 cn3Var = zm3Var.O1;
                FrameLayout frameLayout = zm3Var.L1;
                if (i == 0) {
                    z = true;
                }
                cn3Var.j(frameLayout, z, true);
                return;
            default:
                cn3 cn3Var2 = zm3Var.O1;
                FrameLayout frameLayout2 = zm3Var.N1;
                if (i == 0) {
                    z = true;
                }
                cn3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
