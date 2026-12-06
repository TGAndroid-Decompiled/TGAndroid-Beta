package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ActionBar.e;
public final class q21 implements View.OnLayoutChangeListener {
    public final boolean a;
    public final z31 b;

    public q21(z31 z31Var, boolean z) {
        this.b = z31Var;
        this.a = z;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        v21 v21Var;
        int i9;
        z31 z31Var = this.b;
        d31 d31Var = z31Var.e;
        d31Var.removeOnLayoutChangeListener(this);
        if (z31Var.m) {
            d31Var.onShow();
            e eVar = z31Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof fqc)) {
                eVar = ((fqc) eVar).c0();
            }
            FrameLayout frameLayout = z31Var.h;
            if (eVar == null || (v21Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(2131296353);
                    if (tag instanceof v21) {
                        v21Var = (v21) tag;
                    }
                }
                v21Var = null;
            }
            z31Var.q = v21Var;
            if (v21Var == null && eVar != null) {
                v21Var = new ch0(eVar, (byte) 1);
                z31Var.q = v21Var;
            }
            jxa jxaVar = z31Var.d;
            if (jxaVar == null || !jxaVar.f) {
                if (v21Var != null) {
                    i9 = v21Var.e(z31Var.a);
                } else {
                    i9 = 0;
                }
                z31Var.p = i9;
            }
            v21 v21Var2 = z31Var.q;
            if (v21Var2 != null) {
                v21Var2.g(z31Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(z31Var);
            }
            if (qh7.e1().getBoolean("view_animations", true) && !z31Var.t) {
                if (d31Var != null && z31Var.r == null) {
                    z31Var.r = d31Var.createTransition();
                }
                d31Var.transitionRunningEnter = true;
                d31Var.delegate = z31Var.q;
                d31Var.invalidate();
                c31 c31Var = z31Var.r;
                Objects.requireNonNull(d31Var);
                c31Var.c(d31Var, new n21(d31Var, (byte) 1), new ys0(this, (byte) 11), new o62((byte) 2, this, z));
                return;
            }
            v21 v21Var3 = z31Var.q;
            d31Var.delegate = v21Var3;
            if (v21Var3 != null && !z) {
                v21Var3.b(d31Var.getHeight());
            }
            z31Var.l();
            d31Var.onEnterTransitionStart();
            d31Var.onEnterTransitionEnd();
            if (z31Var.v) {
                z31Var.i(true);
            }
        }
    }
}
