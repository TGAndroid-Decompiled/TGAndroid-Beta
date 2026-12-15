package defpackage;

import android.content.ComponentName;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import j$.util.Objects;
public final class g97 implements Menu {
    public final t06 a;
    public final mw0 b;
    public final Runnable c;
    public final gh0 d;

    public g97(t06 t06Var, yw3 yw3Var) {
        Objects.requireNonNull(yw3Var);
        mw0 mw0Var = new mw0(yw3Var, (byte) 1);
        Runnable onPremiumMenuLockClickListener = yw3Var.getOnPremiumMenuLockClickListener();
        gh0 gh0Var = new gh0(yw3Var, (byte) 4);
        this.a = t06Var;
        this.b = mw0Var;
        this.c = onPremiumMenuLockClickListener;
        this.d = gh0Var;
    }

    @Override
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        if (i2 != 2131296504 || ((Boolean) this.d.run()).booleanValue()) {
            Runnable runnable = this.c;
            if ((i2 != 2131296505 || runnable == null) && (runnable == null || !jq4.r.contains(Integer.valueOf(i2)) || !mj7.s1(glc.t0).N3())) {
                f33 f33Var = new f33(this, i2, (byte) 26);
                t06 t06Var = this.a;
                t06Var.b(0, charSequence, f33Var, false);
                if (runnable != null && jq4.r.contains(Integer.valueOf(i2))) {
                    t06Var.P(runnable);
                }
            }
        }
        return null;
    }

    @Override
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        return 0;
    }

    @Override
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return null;
    }

    @Override
    public final MenuItem findItem(int i) {
        return null;
    }

    @Override
    public final MenuItem getItem(int i) {
        return null;
    }

    @Override
    public final boolean hasVisibleItems() {
        return false;
    }

    @Override
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override
    public final boolean performIdentifierAction(int i, int i2) {
        return false;
    }

    @Override
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return false;
    }

    @Override
    public final int size() {
        return 0;
    }

    @Override
    public final SubMenu addSubMenu(int i) {
        return null;
    }

    @Override
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return null;
    }

    @Override
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return null;
    }

    @Override
    public final void clear() {
    }

    @Override
    public final void close() {
    }

    @Override
    public final void removeGroup(int i) {
    }

    @Override
    public final void removeItem(int i) {
    }

    @Override
    public final void setQwertyMode(boolean z) {
    }

    @Override
    public final void setGroupEnabled(int i, boolean z) {
    }

    @Override
    public final void setGroupVisible(int i, boolean z) {
    }

    @Override
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
    }

    @Override
    public final MenuItem add(CharSequence charSequence) {
        return null;
    }

    @Override
    public final MenuItem add(int i) {
        return null;
    }

    @Override
    public final MenuItem add(int i, int i2, int i3, int i4) {
        add(i, i2, i3, ii6.M0(i4, null));
        return null;
    }
}
