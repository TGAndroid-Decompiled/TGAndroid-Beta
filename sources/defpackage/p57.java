package defpackage;

import android.view.ActionProvider;
public final class p57 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public mi4 b;

    public p57(s57 s57Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        mi4 mi4Var = this.b;
        if (mi4Var != null) {
            k57 k57Var = ((o57) mi4Var.b).n;
            k57Var.h = true;
            k57Var.p(true);
        }
    }
}
