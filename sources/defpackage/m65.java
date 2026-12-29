package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class m65 implements y97 {
    public final di0 a;
    public final an0 b;
    public final ule c;
    public final int d;
    public FrameLayout e;
    public View f;
    public pva h;
    public boolean n;

    public m65(di0 di0Var, an0 an0Var, ule uleVar, int i) {
        this.a = di0Var;
        this.b = an0Var;
        this.c = uleVar;
        this.d = i;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(pva pvaVar, r7 r7Var) {
        boolean z;
        int i = 0;
        if (pvaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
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
        return false;
    }

    public final boolean e(FrameLayout frameLayout, View view, pva pvaVar, h16 h16Var) {
        FrameLayout frameLayout2;
        if (pvaVar == null || pvaVar.L || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(h16Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = pvaVar;
        h16Var.p = new sy0(pvaVar, (byte) 2);
        pvaVar.h(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) h16Var.H);
        return true;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean g(r7 r7Var) {
        return false;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return this.b.l();
    }

    @Override
    public final an0 getButtonsGlassColorProvider() {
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
    public final an0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override
    public final View getMenuHostView() {
        return this.e;
    }

    @Override
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override
    public final View getMenuLiftedView() {
        return null;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final ule getMenuResourcesProvider() {
        return this.c;
    }

    @Override
    public final int getMenuRise() {
        return nm.M(8.0f);
    }

    @Override
    public final int getMenuShiftX() {
        return 0;
    }

    @Override
    public final int getMenuShiftY() {
        return 0;
    }

    @Override
    public final View getMenuView() {
        return this.f;
    }

    @Override
    public final pva getOpenMenuOverlay() {
        if (this.n) {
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
        return true;
    }

    @Override
    public final float j(RectF rectF) {
        zt6.a(this, rectF);
        return 0.0f;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l(r7 r7Var) {
        return true;
    }

    @Override
    public final in0 m(pva pvaVar) {
        in0 c = this.a.e.c(pvaVar, null, false);
        c.q(this.b);
        nu8.s(c, nm.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        b75 b75Var = this.a.f;
        if (b75Var != null) {
            b75Var.k(f);
        }
    }
}
