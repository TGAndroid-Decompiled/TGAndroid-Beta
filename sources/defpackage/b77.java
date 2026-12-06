package defpackage;

import android.view.MenuItem;
public final class b77 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final c77 b;

    public b77(c77 c77Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = c77Var;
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
