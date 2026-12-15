package defpackage;

import android.view.ActionProvider;
public final class m87 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public vl4 b;

    public m87(p87 p87Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        vl4 vl4Var = this.b;
        if (vl4Var != null) {
            h87 h87Var = ((l87) vl4Var.b).n;
            h87Var.h = true;
            h87Var.p(true);
        }
    }
}
