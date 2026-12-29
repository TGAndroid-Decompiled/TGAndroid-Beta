package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
public final class nob extends p97 implements SubMenu {
    public final t97 A;
    public final p97 z;

    public nob(Context context, p97 p97Var, t97 t97Var) {
        super(context);
        this.z = p97Var;
        this.A = t97Var;
    }

    @Override
    public final boolean d(t97 t97Var) {
        return this.z.d(t97Var);
    }

    @Override
    public final boolean e(p97 p97Var, MenuItem menuItem) {
        if (!super.e(p97Var, menuItem) && !this.z.e(p97Var, menuItem)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean f(t97 t97Var) {
        return this.z.f(t97Var);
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
        return mob.j(i, "android:menu:actionviewstates:");
    }

    @Override
    public final p97 k() {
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
