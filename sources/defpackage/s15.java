package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class s15 implements s57 {
    public final pg0 a;
    public final zl0 b;
    public final vsb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public qqa h;
    public boolean n;
    public boolean r;

    public s15(pg0 pg0Var, zl0 zl0Var, vsb vsbVar, int i) {
        this.a = pg0Var;
        this.b = zl0Var;
        this.c = vsbVar;
        this.d = i;
    }

    @Override
    public final boolean a() {
        return this.n;
    }

    @Override
    public final void b(qqa qqaVar, r7 r7Var) {
        boolean z;
        int i = 0;
        if (qqaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.r = z;
        FrameLayout frameLayout = this.e;
        if (z) {
            i = 4;
        }
        frameLayout.setVisibility(i);
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final boolean e(r7 r7Var) {
        return false;
    }

    public final boolean f(FrameLayout frameLayout, View view, boolean z, qqa qqaVar, hx5 hx5Var) {
        FrameLayout frameLayout2;
        if (qqaVar == null || qqaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(hx5Var.F instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.r && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.n = z;
        this.h = qqaVar;
        hx5Var.p = new nx0(qqaVar, (byte) 1);
        qqaVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) hx5Var.F);
        return true;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        zl0 zl0Var = this.b;
        return zl0Var.a(zl0Var.e);
    }

    @Override
    public final ml0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public final ml0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override
    public final View getMenuHostView() {
        return this.e;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final vsb getMenuResourcesProvider() {
        return this.c;
    }

    @Override
    public final int getMenuRise() {
        return gl.M(8.0f);
    }

    @Override
    public final View getMenuView() {
        return this.f;
    }

    @Override
    public final qqa getOpenMenuOverlay() {
        if (this.r) {
            return this.h;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j(r7 r7Var) {
        return true;
    }

    @Override
    public final ul0 k(qqa qqaVar) {
        ul0 c = this.a.d.c(qqaVar, null, false);
        c.q(this.b);
        vo8.r(c, gl.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        e25 e25Var = this.a.e;
        if (e25Var != null) {
            e25Var.k(f);
        }
    }
}
