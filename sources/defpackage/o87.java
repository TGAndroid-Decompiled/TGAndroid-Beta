package defpackage;

import android.view.ActionProvider;
public final class o87 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public ae3 b;

    public o87(r87 r87Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        ae3 ae3Var = this.b;
        if (ae3Var != null) {
            j87 j87Var = ((n87) ae3Var.b).n;
            j87Var.h = true;
            j87Var.p(true);
        }
    }
}
