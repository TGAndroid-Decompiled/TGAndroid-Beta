package defpackage;

import android.view.MenuItem;
public final class v67 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final w67 b;

    public v67(w67 w67Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = w67Var;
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
