package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ActionBar.e;
public final class n41 implements View.OnLayoutChangeListener {
    public final boolean a;
    public final w51 b;

    public n41(w51 w51Var, boolean z) {
        this.b = w51Var;
        this.a = z;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        s41 s41Var;
        int i9;
        w51 w51Var = this.b;
        a51 a51Var = w51Var.e;
        a51Var.removeOnLayoutChangeListener(this);
        if (w51Var.m) {
            a51Var.onShow();
            e eVar = w51Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof m5d)) {
                eVar = ((m5d) eVar).j0();
            }
            FrameLayout frameLayout = w51Var.h;
            if (eVar == null || (s41Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(2131296353);
                    if (tag instanceof s41) {
                        s41Var = (s41) tag;
                    }
                }
                s41Var = null;
            }
            w51Var.q = s41Var;
            if (s41Var == null && eVar != null) {
                s41Var = new ui0(eVar, (byte) 1);
                w51Var.q = s41Var;
            }
            g9b g9bVar = w51Var.d;
            if (g9bVar == null || !g9bVar.f) {
                if (s41Var != null) {
                    i9 = s41Var.e(w51Var.a);
                } else {
                    i9 = 0;
                }
                w51Var.p = i9;
            }
            s41 s41Var2 = w51Var.q;
            if (s41Var2 != null) {
                s41Var2.g(w51Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(w51Var);
            }
            if (pq7.f1().getBoolean("view_animations", true) && !w51Var.t) {
                if (a51Var != null && w51Var.r == null) {
                    w51Var.r = a51Var.createTransition();
                }
                a51Var.transitionRunningEnter = true;
                a51Var.delegate = w51Var.q;
                a51Var.invalidate();
                z41 z41Var = w51Var.r;
                Objects.requireNonNull(a51Var);
                z41Var.g(a51Var, new k41(a51Var, (byte) 1), new qu0(this, (byte) 13), new o82((byte) 2, this, z));
                return;
            }
            s41 s41Var3 = w51Var.q;
            a51Var.delegate = s41Var3;
            if (s41Var3 != null && !z) {
                s41Var3.b(a51Var.getHeight());
            }
            w51Var.l();
            a51Var.onEnterTransitionStart();
            a51Var.onEnterTransitionEnd();
            if (w51Var.v) {
                w51Var.i(true);
            }
        }
    }
}
