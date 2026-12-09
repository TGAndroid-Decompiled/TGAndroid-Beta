package defpackage;

import android.view.MenuItem;
public final class f87 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final g87 b;

    public f87(g87 g87Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = g87Var;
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
