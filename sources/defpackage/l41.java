package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ActionBar.e;
public final class l41 implements View.OnLayoutChangeListener {
    public final boolean a;
    public final u51 b;

    public l41(u51 u51Var, boolean z) {
        this.b = u51Var;
        this.a = z;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        q41 q41Var;
        int i9;
        u51 u51Var = this.b;
        y41 y41Var = u51Var.e;
        y41Var.removeOnLayoutChangeListener(this);
        if (u51Var.m) {
            y41Var.onShow();
            e eVar = u51Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof b4d)) {
                eVar = ((b4d) eVar).j0();
            }
            FrameLayout frameLayout = u51Var.h;
            if (eVar == null || (q41Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(2131296353);
                    if (tag instanceof q41) {
                        q41Var = (q41) tag;
                    }
                }
                q41Var = null;
            }
            u51Var.q = q41Var;
            if (q41Var == null && eVar != null) {
                q41Var = new ui0(eVar, (byte) 1);
                u51Var.q = q41Var;
            }
            h8b h8bVar = u51Var.d;
            if (h8bVar == null || !h8bVar.f) {
                if (q41Var != null) {
                    i9 = q41Var.e(u51Var.a);
                } else {
                    i9 = 0;
                }
                u51Var.p = i9;
            }
            q41 q41Var2 = u51Var.q;
            if (q41Var2 != null) {
                q41Var2.g(u51Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(u51Var);
            }
            if (cq7.g1().getBoolean("view_animations", true) && !u51Var.t) {
                if (y41Var != null && u51Var.r == null) {
                    u51Var.r = y41Var.createTransition();
                }
                y41Var.transitionRunningEnter = true;
                y41Var.delegate = u51Var.q;
                y41Var.invalidate();
                x41 x41Var = u51Var.r;
                Objects.requireNonNull(y41Var);
                x41Var.g(y41Var, new i41(y41Var, (byte) 1), new pu0(this, (byte) 13), new m82((byte) 2, this, z));
                return;
            }
            q41 q41Var3 = u51Var.q;
            y41Var.delegate = q41Var3;
            if (q41Var3 != null && !z) {
                q41Var3.b(y41Var.getHeight());
            }
            u51Var.l();
            y41Var.onEnterTransitionStart();
            y41Var.onEnterTransitionEnd();
            if (u51Var.v) {
                u51Var.i(true);
            }
        }
    }
}
