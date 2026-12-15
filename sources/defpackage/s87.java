package defpackage;

import android.view.MenuItem;
public final class s87 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final t87 b;

    public s87(t87 t87Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = t87Var;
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
