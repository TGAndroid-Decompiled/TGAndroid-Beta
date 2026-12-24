package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ta5 implements zf7 {
    public final zi0 a;
    public final ao0 b;
    public final h8c c;
    public final int d;
    public FrameLayout e;
    public View f;
    public e5b h;
    public boolean n;

    public ta5(zi0 zi0Var, ao0 ao0Var, h8c h8cVar, int i) {
        this.a = zi0Var;
        this.b = ao0Var;
        this.c = h8cVar;
        this.d = i;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(e5b e5bVar, t7 t7Var) {
        boolean z;
        int i = 0;
        if (e5bVar != null) {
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

    public final boolean e(FrameLayout frameLayout, View view, e5b e5bVar, g76 g76Var) {
        FrameLayout frameLayout2;
        if (e5bVar == null || e5bVar.L || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(g76Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = e5bVar;
        g76Var.p = new xz0(e5bVar, (byte) 2);
        e5bVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) g76Var.H);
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
        return this.b.i();
    }

    @Override
    public final ao0 getButtonsGlassColorProvider() {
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
    public final ao0 getMenuGlassColorProvider() {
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
    public final h8c getMenuResourcesProvider() {
        return this.c;
    }

    @Override
    public final int getMenuRise() {
        return cn.M(8.0f);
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
    public final e5b getOpenMenuOverlay() {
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
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(t7 t7Var) {
        return true;
    }

    @Override
    public final io0 l(e5b e5bVar) {
        io0 c = this.a.e.c(e5bVar, null, false);
        c.q(this.b);
        j19.s(c, cn.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        ib5 ib5Var = this.a.f;
        if (ib5Var != null) {
            ib5Var.l(f);
        }
    }
}
