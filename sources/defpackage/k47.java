package defpackage;

import android.view.MenuItem;
public final class k47 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final l47 b;

    public k47(l47 l47Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = l47Var;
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
