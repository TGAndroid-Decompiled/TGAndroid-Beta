package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ActionBar.e;
public final class n11 implements View.OnLayoutChangeListener {
    public final boolean a;
    public final w21 b;

    public n11(w21 w21Var, boolean z) {
        this.b = w21Var;
        this.a = z;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        s11 s11Var;
        int i9;
        w21 w21Var = this.b;
        a21 a21Var = w21Var.e;
        a21Var.removeOnLayoutChangeListener(this);
        if (w21Var.m) {
            a21Var.onShow();
            e eVar = w21Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof hmc)) {
                eVar = ((hmc) eVar).b0();
            }
            FrameLayout frameLayout = w21Var.h;
            if (eVar == null || (s11Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(2131296353);
                    if (tag instanceof s11) {
                        s11Var = (s11) tag;
                    }
                }
                s11Var = null;
            }
            w21Var.q = s11Var;
            if (s11Var == null && eVar != null) {
                s11Var = new zf0(eVar, (byte) 1);
                w21Var.q = s11Var;
            }
            pta ptaVar = w21Var.d;
            if (ptaVar == null || !ptaVar.f) {
                if (s11Var != null) {
                    i9 = s11Var.e(w21Var.a);
                } else {
                    i9 = 0;
                }
                w21Var.p = i9;
            }
            s11 s11Var2 = w21Var.q;
            if (s11Var2 != null) {
                s11Var2.g(w21Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(w21Var);
            }
            if (ef7.e1().getBoolean("view_animations", true) && !w21Var.t) {
                if (a21Var != null && w21Var.r == null) {
                    w21Var.r = a21Var.createTransition();
                }
                a21Var.transitionRunningEnter = true;
                a21Var.delegate = w21Var.q;
                a21Var.invalidate();
                z11 z11Var = w21Var.r;
                Objects.requireNonNull(a21Var);
                z11Var.c(a21Var, new k11(a21Var, (byte) 1), new fv0(this, (byte) 9), new d52((byte) 2, this, z));
                return;
            }
            s11 s11Var3 = w21Var.q;
            a21Var.delegate = s11Var3;
            if (s11Var3 != null && !z) {
                s11Var3.b(a21Var.getHeight());
            }
            w21Var.l();
            a21Var.onEnterTransitionStart();
            a21Var.onEnterTransitionEnd();
            if (w21Var.v) {
                w21Var.i(true);
            }
        }
    }
}
