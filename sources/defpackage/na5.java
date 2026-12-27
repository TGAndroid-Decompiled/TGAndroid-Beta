package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class na5 implements qf7 {
    public final wi0 a;
    public final wn0 b;
    public final krd c;
    public final int d;
    public FrameLayout e;
    public View f;
    public w4b h;
    public boolean n;

    public na5(wi0 wi0Var, wn0 wn0Var, krd krdVar, int i) {
        this.a = wi0Var;
        this.b = wn0Var;
        this.c = krdVar;
        this.d = i;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(w4b w4bVar, t7 t7Var) {
        boolean z;
        int i = 0;
        if (w4bVar != null) {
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
    public final boolean c(t7 t7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    public final boolean e(FrameLayout frameLayout, View view, w4b w4bVar, y66 y66Var) {
        FrameLayout frameLayout2;
        if (w4bVar == null || w4bVar.L || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(y66Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = w4bVar;
        y66Var.p = new sz0(w4bVar, (byte) 2);
        w4bVar.h(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) y66Var.H);
        return true;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return this.b.l();
    }

    @Override
    public final wn0 getButtonsGlassColorProvider() {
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
    public final wn0 getMenuGlassColorProvider() {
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
    public final krd getMenuResourcesProvider() {
        return this.c;
    }

    @Override
    public final int getMenuRise() {
        return an.M(8.0f);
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
    public final w4b getOpenMenuOverlay() {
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
        qz6.a(this, rectF);
        return 0.0f;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override
    public final eo0 m(w4b w4bVar) {
        eo0 c = this.a.e.c(w4bVar, null, false);
        c.q(this.b);
        g19.s(c, an.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        cb5 cb5Var = this.a.f;
        if (cb5Var != null) {
            cb5Var.l(f);
        }
    }
}
