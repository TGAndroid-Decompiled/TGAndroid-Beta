package defpackage;

import android.view.MenuItem;
public final class of7 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final pf7 b;

    public of7(pf7 pf7Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = pf7Var;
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
