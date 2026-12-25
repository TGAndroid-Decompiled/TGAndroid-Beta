package defpackage;

import android.view.MenuItem;
public final class if7 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final jf7 b;

    public if7(jf7 jf7Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = jf7Var;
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
