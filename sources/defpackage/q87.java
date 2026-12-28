package defpackage;

import android.view.MenuItem;
public final class q87 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final r87 b;

    public q87(r87 r87Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = r87Var;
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
