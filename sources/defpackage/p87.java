package defpackage;

import android.view.ActionProvider;
public final class p87 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public xl4 b;

    public p87(s87 s87Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        xl4 xl4Var = this.b;
        if (xl4Var != null) {
            k87 k87Var = ((o87) xl4Var.b).n;
            k87Var.h = true;
            k87Var.p(true);
        }
    }
}
