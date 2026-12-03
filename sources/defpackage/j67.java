package defpackage;

import android.view.MenuItem;
public final class j67 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final k67 b;

    public j67(k67 k67Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = k67Var;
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
