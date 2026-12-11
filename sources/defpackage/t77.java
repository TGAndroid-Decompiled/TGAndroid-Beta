package defpackage;

import android.view.MenuItem;
public final class t77 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final u77 b;

    public t77(u77 u77Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = u77Var;
        this.a = onActionExpandListener;
    }

    @Override
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.a.onMenuItemActionCollapse(this.b.f(menuItem));
    }

    @Override
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.a.onMenuItemActionExpand(this.b.f(menuItem));
    }
}
