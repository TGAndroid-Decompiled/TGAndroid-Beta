package defpackage;

import android.view.MenuItem;
public final class k67 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final l67 b;

    public k67(l67 l67Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = l67Var;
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
