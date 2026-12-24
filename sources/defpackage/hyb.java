package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
public final class hyb extends qf7 implements SubMenu {
    public final uf7 A;
    public final qf7 z;

    public hyb(Context context, qf7 qf7Var, uf7 uf7Var) {
        super(context);
        this.z = qf7Var;
        this.A = uf7Var;
    }

    @Override
    public final boolean d(uf7 uf7Var) {
        return this.z.d(uf7Var);
    }

    @Override
    public final boolean e(qf7 qf7Var, MenuItem menuItem) {
        if (!super.e(qf7Var, menuItem) && !this.z.e(qf7Var, menuItem)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean f(uf7 uf7Var) {
        return this.z.f(uf7Var);
    }

    @Override
    public final MenuItem getItem() {
        return this.A;
    }

    @Override
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return dg9.m(i, "android:menu:actionviewstates:");
    }

    @Override
    public final qf7 k() {
        return this.z.k();
    }

    @Override
    public final boolean m() {
        return this.z.m();
    }

    @Override
    public final boolean n() {
        return this.z.n();
    }

    @Override
    public final boolean o() {
        return this.z.o();
    }

    @Override
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }
}
