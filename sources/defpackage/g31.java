package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ActionBar.e;
public final class g31 implements View.OnLayoutChangeListener {
    public final boolean a;
    public final o41 b;

    public g31(o41 o41Var, boolean z) {
        this.b = o41Var;
        this.a = z;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        l31 l31Var;
        int i9;
        o41 o41Var = this.b;
        t31 t31Var = o41Var.e;
        t31Var.removeOnLayoutChangeListener(this);
        if (o41Var.m) {
            t31Var.onShow();
            e eVar = o41Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof djf)) {
                eVar = ((djf) eVar).k0();
            }
            FrameLayout frameLayout = o41Var.h;
            if (eVar == null || (l31Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(2131296353);
                    if (tag instanceof l31) {
                        l31Var = (l31) tag;
                    }
                }
                l31Var = null;
            }
            o41Var.q = l31Var;
            if (l31Var == null && eVar != null) {
                l31Var = new yh0(eVar, (byte) 1);
                o41Var.q = l31Var;
            }
            sza szaVar = o41Var.d;
            if (szaVar == null || !szaVar.f) {
                if (l31Var != null) {
                    i9 = l31Var.e(o41Var.a);
                } else {
                    i9 = 0;
                }
                o41Var.p = i9;
            }
            l31 l31Var2 = o41Var.q;
            if (l31Var2 != null) {
                l31Var2.g(o41Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(o41Var);
            }
            if (mk7.g1().getBoolean("view_animations", true) && !o41Var.t) {
                if (t31Var != null && o41Var.r == null) {
                    o41Var.r = t31Var.createTransition();
                }
                t31Var.transitionRunningEnter = true;
                t31Var.delegate = o41Var.q;
                t31Var.invalidate();
                s31 s31Var = o41Var.r;
                Objects.requireNonNull(t31Var);
                s31Var.d(t31Var, new d31(t31Var, (byte) 1), new nt0(this, (byte) 13), new i62(this, z, (byte) 2));
                return;
            }
            l31 l31Var3 = o41Var.q;
            t31Var.delegate = l31Var3;
            if (l31Var3 != null && !z) {
                l31Var3.b(t31Var.getHeight());
            }
            o41Var.l();
            t31Var.onEnterTransitionStart();
            t31Var.onEnterTransitionEnd();
            if (o41Var.v) {
                o41Var.i(true);
            }
        }
    }
}
