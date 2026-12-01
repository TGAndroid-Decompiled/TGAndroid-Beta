package defpackage;

import android.view.MenuItem;
public final class q57 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final r57 b;

    public q57(r57 r57Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = r57Var;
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
