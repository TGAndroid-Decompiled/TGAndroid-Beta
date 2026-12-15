package defpackage;

import android.view.MenuItem;
public final class u87 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final v87 b;

    public u87(v87 v87Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = v87Var;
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
