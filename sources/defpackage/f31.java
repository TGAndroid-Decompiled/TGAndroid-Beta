package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ActionBar.e;
public final class f31 implements View.OnLayoutChangeListener {
    public final boolean a;
    public final n41 b;

    public f31(n41 n41Var, boolean z) {
        this.b = n41Var;
        this.a = z;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        k31 k31Var;
        int i9;
        n41 n41Var = this.b;
        s31 s31Var = n41Var.e;
        s31Var.removeOnLayoutChangeListener(this);
        if (n41Var.m) {
            s31Var.onShow();
            e eVar = n41Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof gff)) {
                eVar = ((gff) eVar).k0();
            }
            FrameLayout frameLayout = n41Var.h;
            if (eVar == null || (k31Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(2131296353);
                    if (tag instanceof k31) {
                        k31Var = (k31) tag;
                    }
                }
                k31Var = null;
            }
            n41Var.q = k31Var;
            if (k31Var == null && eVar != null) {
                k31Var = new yh0(eVar, (byte) 1);
                n41Var.q = k31Var;
            }
            xxa xxaVar = n41Var.d;
            if (xxaVar == null || !xxaVar.f) {
                if (k31Var != null) {
                    i9 = k31Var.e(n41Var.a);
                } else {
                    i9 = 0;
                }
                n41Var.p = i9;
            }
            k31 k31Var2 = n41Var.q;
            if (k31Var2 != null) {
                k31Var2.g(n41Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(n41Var);
            }
            if (gj7.g1().getBoolean("view_animations", true) && !n41Var.t) {
                if (s31Var != null && n41Var.r == null) {
                    n41Var.r = s31Var.createTransition();
                }
                s31Var.transitionRunningEnter = true;
                s31Var.delegate = n41Var.q;
                s31Var.invalidate();
                r31 r31Var = n41Var.r;
                Objects.requireNonNull(s31Var);
                r31Var.d(s31Var, new c31(s31Var, (byte) 1), new nt0(this, (byte) 13), new h62(this, z, (byte) 2));
                return;
            }
            k31 k31Var3 = n41Var.q;
            s31Var.delegate = k31Var3;
            if (k31Var3 != null && !z) {
                k31Var3.b(s31Var.getHeight());
            }
            n41Var.l();
            s31Var.onEnterTransitionStart();
            s31Var.onEnterTransitionEnd();
            if (n41Var.v) {
                n41Var.i(true);
            }
        }
    }
}
