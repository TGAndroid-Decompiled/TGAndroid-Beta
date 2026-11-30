package defpackage;

import android.view.MenuItem;
public final class q37 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final r37 b;

    public q37(r37 r37Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = r37Var;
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
