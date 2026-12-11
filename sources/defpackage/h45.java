package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class h45 implements v77 {
    public final oh0 a;
    public final jm0 b;
    public final ewb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public zta h;
    public boolean n;

    public h45(oh0 oh0Var, jm0 jm0Var, ewb ewbVar, int i) {
        this.a = oh0Var;
        this.b = jm0Var;
        this.c = ewbVar;
        this.d = i;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(zta ztaVar, t7 t7Var) {
        boolean z;
        int i = 0;
        if (ztaVar != null) {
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

    public final boolean d(FrameLayout frameLayout, View view, zta ztaVar, uz5 uz5Var) {
        FrameLayout frameLayout2;
        if (ztaVar == null || ztaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(uz5Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = ztaVar;
        uz5Var.p = new ky0(ztaVar, (byte) 2);
        ztaVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) uz5Var.H);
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
        return this.b.b2();
    }

    @Override
    public final jm0 getButtonsGlassColorProvider() {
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
    public final jm0 getMenuGlassColorProvider() {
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
    public final ewb getMenuResourcesProvider() {
        return this.c;
    }

    @Override
    public final int getMenuRise() {
        return am.M(8.0f);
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
    public final zta getOpenMenuOverlay() {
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
    public final rm0 k(zta ztaVar) {
        rm0 c = this.a.e.c(ztaVar, null, false);
        c.q(this.b);
        zr8.r(c, am.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        t45 t45Var = this.a.f;
        if (t45Var != null) {
            t45Var.j(f);
        }
    }
}
