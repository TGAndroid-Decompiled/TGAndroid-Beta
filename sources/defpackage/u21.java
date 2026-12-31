package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ActionBar.e;
public final class u21 implements View.OnLayoutChangeListener {
    public final boolean a;
    public final c41 b;

    public u21(c41 c41Var, boolean z) {
        this.b = c41Var;
        this.a = z;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        z21 z21Var;
        int i9;
        c41 c41Var = this.b;
        h31 h31Var = c41Var.e;
        h31Var.removeOnLayoutChangeListener(this);
        if (c41Var.m) {
            h31Var.onShow();
            e eVar = c41Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof hrf)) {
                eVar = ((hrf) eVar).j0();
            }
            FrameLayout frameLayout = c41Var.h;
            if (eVar == null || (z21Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(2131296353);
                    if (tag instanceof z21) {
                        z21Var = (z21) tag;
                    }
                }
                z21Var = null;
            }
            c41Var.q = z21Var;
            if (z21Var == null && eVar != null) {
                z21Var = new sh0(eVar, (byte) 1);
                c41Var.q = z21Var;
            }
            ata ataVar = c41Var.d;
            if (ataVar == null || !ataVar.f) {
                if (z21Var != null) {
                    i9 = z21Var.e(c41Var.a);
                } else {
                    i9 = 0;
                }
                c41Var.p = i9;
            }
            z21 z21Var2 = c41Var.q;
            if (z21Var2 != null) {
                z21Var2.g(c41Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(c41Var);
            }
            if (gg7.g1().getBoolean("view_animations", true) && !c41Var.t) {
                if (h31Var != null && c41Var.r == null) {
                    c41Var.r = h31Var.createTransition();
                }
                h31Var.transitionRunningEnter = true;
                h31Var.delegate = c41Var.q;
                h31Var.invalidate();
                g31 g31Var = c41Var.r;
                Objects.requireNonNull(h31Var);
                g31Var.h(h31Var, new r21(h31Var, (byte) 1), new ct0(this, (byte) 13), new e52(this, z, (byte) 2));
                return;
            }
            z21 z21Var3 = c41Var.q;
            h31Var.delegate = z21Var3;
            if (z21Var3 != null && !z) {
                z21Var3.b(h31Var.getHeight());
            }
            c41Var.l();
            h31Var.onEnterTransitionStart();
            h31Var.onEnterTransitionEnd();
            if (c41Var.v) {
                c41Var.i(true);
            }
        }
    }
}
