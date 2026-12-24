package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class mo3 extends FragmentContextView {
    public final byte a1;
    public final gq3 b1;

    public mo3(gq3 gq3Var, Context context, gq3 gq3Var2, byte b) {
        super(context, gq3Var2, true);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = gq3Var;
                super(context, gq3Var2, false);
                return;
            default:
                this.b1 = gq3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        gq3 gq3Var = this.b1;
        switch (b) {
            case 0:
                jq3 jq3Var = gq3Var.O1;
                FrameLayout frameLayout = gq3Var.L1;
                if (i == 0) {
                    z = true;
                }
                jq3Var.j(frameLayout, z, true);
                return;
            default:
                jq3 jq3Var2 = gq3Var.O1;
                FrameLayout frameLayout2 = gq3Var.N1;
                if (i == 0) {
                    z = true;
                }
                jq3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
