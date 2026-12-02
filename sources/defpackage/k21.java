package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ActionBar.e;
public final class k21 implements View.OnLayoutChangeListener {
    public final boolean a;
    public final t31 b;

    public k21(t31 t31Var, boolean z) {
        this.b = t31Var;
        this.a = z;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        p21 p21Var;
        int i9;
        t31 t31Var = this.b;
        x21 x21Var = t31Var.e;
        x21Var.removeOnLayoutChangeListener(this);
        if (t31Var.m) {
            x21Var.onShow();
            e eVar = t31Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof joc)) {
                eVar = ((joc) eVar).c0();
            }
            FrameLayout frameLayout = t31Var.h;
            if (eVar == null || (p21Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(2131296353);
                    if (tag instanceof p21) {
                        p21Var = (p21) tag;
                    }
                }
                p21Var = null;
            }
            t31Var.q = p21Var;
            if (p21Var == null && eVar != null) {
                p21Var = new wg0(eVar, (byte) 1);
                t31Var.q = p21Var;
            }
            nva nvaVar = t31Var.d;
            if (nvaVar == null || !nvaVar.f) {
                if (p21Var != null) {
                    i9 = p21Var.e(t31Var.a);
                } else {
                    i9 = 0;
                }
                t31Var.p = i9;
            }
            p21 p21Var2 = t31Var.q;
            if (p21Var2 != null) {
                p21Var2.g(t31Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(t31Var);
            }
            if (zg7.e1().getBoolean("view_animations", true) && !t31Var.t) {
                if (x21Var != null && t31Var.r == null) {
                    t31Var.r = x21Var.createTransition();
                }
                x21Var.transitionRunningEnter = true;
                x21Var.delegate = t31Var.q;
                x21Var.invalidate();
                w21 w21Var = t31Var.r;
                Objects.requireNonNull(x21Var);
                w21Var.c(x21Var, new h21(x21Var, (byte) 1), new ss0(this, (byte) 11), new j62((byte) 2, this, z));
                return;
            }
            p21 p21Var3 = t31Var.q;
            x21Var.delegate = p21Var3;
            if (p21Var3 != null && !z) {
                p21Var3.b(x21Var.getHeight());
            }
            t31Var.l();
            x21Var.onEnterTransitionStart();
            x21Var.onEnterTransitionEnd();
            if (t31Var.v) {
                t31Var.i(true);
            }
        }
    }
}
