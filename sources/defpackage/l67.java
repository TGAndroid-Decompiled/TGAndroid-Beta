package defpackage;

import android.view.MenuItem;
public final class l67 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final m67 b;

    public l67(m67 m67Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = m67Var;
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
