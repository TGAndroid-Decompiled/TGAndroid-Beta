package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class ra1 extends FragmentContextView {
    public final byte a1;
    public final uv7 b1;

    public ra1(uue uueVar, Context context, uue uueVar2) {
        super(context, uueVar2, null, false, null);
        this.a1 = (byte) 2;
        this.b1 = uueVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        uv7 uv7Var = this.b1;
        switch (b) {
            case 0:
                za1 za1Var = (za1) uv7Var;
                cn3 cn3Var = za1Var.L;
                FrameLayout frameLayout = za1Var.M;
                if (i == 0) {
                    z = true;
                }
                cn3Var.j(frameLayout, z, true);
                return;
            case 1:
                uqa uqaVar = (uqa) uv7Var;
                cn3 cn3Var2 = uqaVar.G0;
                FrameLayout frameLayout2 = uqaVar.H0;
                if (i == 0) {
                    z = true;
                }
                cn3Var2.j(frameLayout2, z, true);
                return;
            default:
                uue uueVar = (uue) uv7Var;
                cn3 cn3Var3 = uueVar.Y0;
                FrameLayout frameLayout3 = uueVar.J0;
                if (i == 0) {
                    z = true;
                }
                cn3Var3.j(frameLayout3, z, true);
                return;
        }
    }

    public ra1(uv7 uv7Var, Context context, e eVar, FrameLayout frameLayout, wie wieVar, byte b) {
        super(context, eVar, frameLayout, false, wieVar);
        this.a1 = b;
        this.b1 = uv7Var;
    }
}
