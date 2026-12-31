package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class sj3 extends FragmentContextView {
    public final byte a1;
    public final jl3 b1;

    public sj3(jl3 jl3Var, Context context, jl3 jl3Var2, byte b) {
        super(context, jl3Var2, true);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = jl3Var;
                super(context, jl3Var2, false);
                return;
            default:
                this.b1 = jl3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        jl3 jl3Var = this.b1;
        switch (b) {
            case 0:
                ml3 ml3Var = jl3Var.O1;
                FrameLayout frameLayout = jl3Var.L1;
                if (i == 0) {
                    z = true;
                }
                ml3Var.j(frameLayout, z, true);
                return;
            default:
                ml3 ml3Var2 = jl3Var.O1;
                FrameLayout frameLayout2 = jl3Var.N1;
                if (i == 0) {
                    z = true;
                }
                ml3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
