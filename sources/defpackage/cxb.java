package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
public final class cxb extends bf7 implements SubMenu {
    public final ff7 A;
    public final bf7 z;

    public cxb(Context context, bf7 bf7Var, ff7 ff7Var) {
        super(context);
        this.z = bf7Var;
        this.A = ff7Var;
    }

    @Override
    public final boolean d(ff7 ff7Var) {
        return this.z.d(ff7Var);
    }

    @Override
    public final boolean e(bf7 bf7Var, MenuItem menuItem) {
        if (!super.e(bf7Var, menuItem) && !this.z.e(bf7Var, menuItem)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean f(ff7 ff7Var) {
        return this.z.f(ff7Var);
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
        return bxb.i(i, "android:menu:actionviewstates:");
    }

    @Override
    public final bf7 k() {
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
