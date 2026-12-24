package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ActionBar.e;
public final class s21 implements View.OnLayoutChangeListener {
    public final boolean a;
    public final b41 b;

    public s21(b41 b41Var, boolean z) {
        this.b = b41Var;
        this.a = z;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        x21 x21Var;
        int i9;
        b41 b41Var = this.b;
        f31 f31Var = b41Var.e;
        f31Var.removeOnLayoutChangeListener(this);
        if (b41Var.m) {
            f31Var.onShow();
            e eVar = b41Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof bwc)) {
                eVar = ((bwc) eVar).c0();
            }
            FrameLayout frameLayout = b41Var.h;
            if (eVar == null || (x21Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(2131296353);
                    if (tag instanceof x21) {
                        x21Var = (x21) tag;
                    }
                }
                x21Var = null;
            }
            b41Var.q = x21Var;
            if (x21Var == null && eVar != null) {
                x21Var = new ih0(eVar, (byte) 1);
                b41Var.q = x21Var;
            }
            l1b l1bVar = b41Var.d;
            if (l1bVar == null || !l1bVar.f) {
                if (x21Var != null) {
                    i9 = x21Var.e(b41Var.a);
                } else {
                    i9 = 0;
                }
                b41Var.p = i9;
            }
            x21 x21Var2 = b41Var.q;
            if (x21Var2 != null) {
                x21Var2.g(b41Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(b41Var);
            }
            if (pk7.e1().getBoolean("view_animations", true) && !b41Var.t) {
                if (f31Var != null && b41Var.r == null) {
                    b41Var.r = f31Var.createTransition();
                }
                f31Var.transitionRunningEnter = true;
                f31Var.delegate = b41Var.q;
                f31Var.invalidate();
                e31 e31Var = b41Var.r;
                Objects.requireNonNull(f31Var);
                e31Var.e(f31Var, new p21(f31Var, (byte) 1), new ys0(this, (byte) 12), new j62((byte) 2, this, z));
                return;
            }
            x21 x21Var3 = b41Var.q;
            f31Var.delegate = x21Var3;
            if (x21Var3 != null && !z) {
                x21Var3.b(f31Var.getHeight());
            }
            b41Var.l();
            f31Var.onEnterTransitionStart();
            f31Var.onEnterTransitionEnd();
            if (b41Var.v) {
                b41Var.i(true);
            }
        }
    }
}
