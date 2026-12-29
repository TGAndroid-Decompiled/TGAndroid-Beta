package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class sa1 extends FragmentContextView {
    public final byte a1;
    public final ax7 b1;

    public sa1(xxe xxeVar, Context context, xxe xxeVar2) {
        super(context, xxeVar2, null, false, null);
        this.a1 = (byte) 2;
        this.b1 = xxeVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        ax7 ax7Var = this.b1;
        switch (b) {
            case 0:
                ab1 ab1Var = (ab1) ax7Var;
                dn3 dn3Var = ab1Var.L;
                FrameLayout frameLayout = ab1Var.M;
                if (i == 0) {
                    z = true;
                }
                dn3Var.j(frameLayout, z, true);
                return;
            case 1:
                nsa nsaVar = (nsa) ax7Var;
                dn3 dn3Var2 = nsaVar.G0;
                FrameLayout frameLayout2 = nsaVar.H0;
                if (i == 0) {
                    z = true;
                }
                dn3Var2.j(frameLayout2, z, true);
                return;
            default:
                xxe xxeVar = (xxe) ax7Var;
                dn3 dn3Var3 = xxeVar.Y0;
                FrameLayout frameLayout3 = xxeVar.J0;
                if (i == 0) {
                    z = true;
                }
                dn3Var3.j(frameLayout3, z, true);
                return;
        }
    }

    public sa1(ax7 ax7Var, Context context, e eVar, FrameLayout frameLayout, ule uleVar, byte b) {
        super(context, eVar, frameLayout, false, uleVar);
        this.a1 = b;
        this.b1 = ax7Var;
    }
}
