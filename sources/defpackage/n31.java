package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ActionBar.e;
public final class n31 implements View.OnLayoutChangeListener {
    public final boolean a;
    public final w41 b;

    public n31(w41 w41Var, boolean z) {
        this.b = w41Var;
        this.a = z;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        s31 s31Var;
        int i9;
        w41 w41Var = this.b;
        a41 a41Var = w41Var.e;
        a41Var.removeOnLayoutChangeListener(this);
        if (w41Var.m) {
            a41Var.onShow();
            e eVar = w41Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof c3d)) {
                eVar = ((c3d) eVar).j0();
            }
            FrameLayout frameLayout = w41Var.h;
            if (eVar == null || (s31Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(2131296353);
                    if (tag instanceof s31) {
                        s31Var = (s31) tag;
                    }
                }
                s31Var = null;
            }
            w41Var.q = s31Var;
            if (s31Var == null && eVar != null) {
                s31Var = new th0(eVar, (byte) 1);
                w41Var.q = s31Var;
            }
            j7b j7bVar = w41Var.d;
            if (j7bVar == null || !j7bVar.f) {
                if (s31Var != null) {
                    i9 = s31Var.e(w41Var.a);
                } else {
                    i9 = 0;
                }
                w41Var.p = i9;
            }
            s31 s31Var2 = w41Var.q;
            if (s31Var2 != null) {
                s31Var2.g(w41Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(w41Var);
            }
            if (ep7.e1().getBoolean("view_animations", true) && !w41Var.t) {
                if (a41Var != null && w41Var.r == null) {
                    w41Var.r = a41Var.createTransition();
                }
                a41Var.transitionRunningEnter = true;
                a41Var.delegate = w41Var.q;
                a41Var.invalidate();
                z31 z31Var = w41Var.r;
                Objects.requireNonNull(a41Var);
                z31Var.j(a41Var, new k31(a41Var, (byte) 1), new rt0(this, (byte) 11), new r72((byte) 2, this, z));
                return;
            }
            s31 s31Var3 = w41Var.q;
            a41Var.delegate = s31Var3;
            if (s31Var3 != null && !z) {
                s31Var3.b(a41Var.getHeight());
            }
            w41Var.l();
            a41Var.onEnterTransitionStart();
            a41Var.onEnterTransitionEnd();
            if (w41Var.v) {
                w41Var.i(true);
            }
        }
    }
}
