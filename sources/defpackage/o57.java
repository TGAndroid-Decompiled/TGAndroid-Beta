package defpackage;

import android.view.ActionProvider;
public final class o57 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public li4 b;

    public o57(r57 r57Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        li4 li4Var = this.b;
        if (li4Var != null) {
            j57 j57Var = ((n57) li4Var.b).n;
            j57Var.h = true;
            j57Var.p(true);
        }
    }
}
