package defpackage;

import android.view.MenuItem;
public final class s47 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final t47 b;

    public s47(t47 t47Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = t47Var;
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
