package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class ea1 extends FragmentContextView {
    public final byte a1;
    public final ss7 b1;

    public ea1(l6f l6fVar, Context context, l6f l6fVar2) {
        super(context, l6fVar2, null, false, null);
        this.a1 = (byte) 2;
        this.b1 = l6fVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        ss7 ss7Var = this.b1;
        switch (b) {
            case 0:
                la1 la1Var = (la1) ss7Var;
                ml3 ml3Var = la1Var.L;
                FrameLayout frameLayout = la1Var.M;
                if (i == 0) {
                    z = true;
                }
                ml3Var.j(frameLayout, z, true);
                return;
            case 1:
                tla tlaVar = (tla) ss7Var;
                ml3 ml3Var2 = tlaVar.G0;
                FrameLayout frameLayout2 = tlaVar.H0;
                if (i == 0) {
                    z = true;
                }
                ml3Var2.j(frameLayout2, z, true);
                return;
            default:
                l6f l6fVar = (l6f) ss7Var;
                ml3 ml3Var3 = l6fVar.Y0;
                FrameLayout frameLayout3 = l6fVar.J0;
                if (i == 0) {
                    z = true;
                }
                ml3Var3.j(frameLayout3, z, true);
                return;
        }
    }

    public ea1(ss7 ss7Var, Context context, e eVar, FrameLayout frameLayout, wue wueVar, byte b) {
        super(context, eVar, frameLayout, false, wueVar);
        this.a1 = b;
        this.b1 = ss7Var;
    }
}
