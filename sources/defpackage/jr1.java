package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class jr1 extends FragmentContextView {
    public final byte X0;
    public final cv1 Y0;

    public jr1(cv1 cv1Var, Context context, cv1 cv1Var2, kqb kqbVar, byte b) {
        super(context, cv1Var2, null, true, kqbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = cv1Var;
                super(context, cv1Var2, null, false, kqbVar);
                return;
            default:
                this.Y0 = cv1Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        cv1 cv1Var = this.Y0;
        switch (b) {
            case 0:
                zz1 zz1Var = cv1Var.b1;
                FrameLayout frameLayout = cv1Var.p2;
                if (i == 0) {
                    z = true;
                }
                zz1Var.j(frameLayout, z, true);
                return;
            default:
                zz1 zz1Var2 = cv1Var.b1;
                FrameLayout frameLayout2 = cv1Var.n2;
                if (i == 0) {
                    z = true;
                }
                zz1Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
