package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ActionBar.e;
public final class h41 implements View.OnLayoutChangeListener {
    public final boolean a;
    public final q51 b;

    public h41(q51 q51Var, boolean z) {
        this.b = q51Var;
        this.a = z;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        m41 m41Var;
        int i9;
        q51 q51Var = this.b;
        u41 u41Var = q51Var.e;
        u41Var.removeOnLayoutChangeListener(this);
        if (q51Var.m) {
            u41Var.onShow();
            e eVar = q51Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof soe)) {
                eVar = ((soe) eVar).k0();
            }
            FrameLayout frameLayout = q51Var.h;
            if (eVar == null || (m41Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(2131296353);
                    if (tag instanceof m41) {
                        m41Var = (m41) tag;
                    }
                }
                m41Var = null;
            }
            q51Var.q = m41Var;
            if (m41Var == null && eVar != null) {
                m41Var = new ri0(eVar, (byte) 1);
                q51Var.q = m41Var;
            }
            z8b z8bVar = q51Var.d;
            if (z8bVar == null || !z8bVar.f) {
                if (m41Var != null) {
                    i9 = m41Var.e(q51Var.a);
                } else {
                    i9 = 0;
                }
                q51Var.p = i9;
            }
            m41 m41Var2 = q51Var.q;
            if (m41Var2 != null) {
                m41Var2.g(q51Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(q51Var);
            }
            if (kq7.g1().getBoolean("view_animations", true) && !q51Var.t) {
                if (u41Var != null && q51Var.r == null) {
                    q51Var.r = u41Var.createTransition();
                }
                u41Var.transitionRunningEnter = true;
                u41Var.delegate = q51Var.q;
                u41Var.invalidate();
                t41 t41Var = q51Var.r;
                Objects.requireNonNull(u41Var);
                t41Var.d(u41Var, new e41(u41Var, (byte) 1), new lu0(this, (byte) 13), new h82((byte) 2, this, z));
                return;
            }
            m41 m41Var3 = q51Var.q;
            u41Var.delegate = m41Var3;
            if (m41Var3 != null && !z) {
                m41Var3.b(u41Var.getHeight());
            }
            q51Var.l();
            u41Var.onEnterTransitionStart();
            u41Var.onEnterTransitionEnd();
            if (q51Var.v) {
                q51Var.i(true);
            }
        }
    }
}
