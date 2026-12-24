package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class cc1 extends FragmentContextView {
    public final byte a1 = 0;
    public final e b1;

    public cc1(qkc qkcVar, Context context, qkc qkcVar2) {
        super(context, qkcVar2, null, false, null);
        this.b1 = qkcVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        e eVar = this.b1;
        switch (b) {
            case 0:
                mc1 mc1Var = (mc1) eVar;
                jq3 jq3Var = mc1Var.L;
                FrameLayout frameLayout = mc1Var.M;
                if (i == 0) {
                    z = true;
                }
                jq3Var.j(frameLayout, z, true);
                return;
            default:
                qkc qkcVar = (qkc) eVar;
                jq3 jq3Var2 = qkcVar.Y0;
                FrameLayout frameLayout2 = qkcVar.J0;
                if (i == 0) {
                    z = true;
                }
                jq3Var2.j(frameLayout2, z, true);
                return;
        }
    }

    public cc1(mc1 mc1Var, Context context, mc1 mc1Var2, ac1 ac1Var, h8c h8cVar) {
        super(context, mc1Var2, ac1Var, false, h8cVar);
        this.b1 = mc1Var;
    }
}
