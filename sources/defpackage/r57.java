package defpackage;

import android.view.MenuItem;
public final class r57 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final s57 b;

    public r57(s57 s57Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = s57Var;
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
