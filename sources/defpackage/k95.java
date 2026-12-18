package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class k95 implements me7 {
    public final zh0 a;
    public final zm0 b;
    public final f6c c;
    public final int d;
    public FrameLayout e;
    public View f;
    public i3b h;
    public boolean n;

    public k95(zh0 zh0Var, zm0 zm0Var, f6c f6cVar, int i) {
        this.a = zh0Var;
        this.b = zm0Var;
        this.c = f6cVar;
        this.d = i;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(i3b i3bVar, t7 t7Var) {
        boolean z;
        int i = 0;
        if (i3bVar != null) {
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

    public final boolean d(FrameLayout frameLayout, View view, i3b i3bVar, y56 y56Var) {
        FrameLayout frameLayout2;
        if (i3bVar == null || i3bVar.L || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(y56Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = i3bVar;
        y56Var.p = new yy0(i3bVar, (byte) 2);
        i3bVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) y56Var.H);
        return true;
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return this.b.j();
    }

    @Override
    public final zm0 getButtonsGlassColorProvider() {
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
    public final zm0 getMenuGlassColorProvider() {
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
    public final f6c getMenuResourcesProvider() {
        return this.c;
    }

    @Override
    public final int getMenuRise() {
        return cm.M(8.0f);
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
    public final i3b getOpenMenuOverlay() {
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
        return false;
    }

    @Override
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override
    public final hn0 k(i3b i3bVar) {
        hn0 c = this.a.e.c(i3bVar, null, false);
        c.q(this.b);
        wz8.s(c, cm.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        z95 z95Var = this.a.f;
        if (z95Var != null) {
            z95Var.j(f);
        }
    }
}
