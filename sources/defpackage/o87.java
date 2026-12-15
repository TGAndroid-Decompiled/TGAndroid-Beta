package defpackage;

import android.view.MenuItem;
public final class o87 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final p87 b;

    public o87(p87 p87Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = p87Var;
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
