package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class b05 implements s37 {
    public final eg0 a;
    public final ol0 b;
    public final kqb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public foa h;
    public boolean n;
    public boolean r;

    public b05(eg0 eg0Var, ol0 ol0Var, kqb kqbVar, int i) {
        this.a = eg0Var;
        this.b = ol0Var;
        this.c = kqbVar;
        this.d = i;
    }

    @Override
    public final boolean a() {
        return this.n;
    }

    @Override
    public final void b(foa foaVar, r7 r7Var) {
        boolean z;
        int i = 0;
        if (foaVar != null) {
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

    public final boolean e(FrameLayout frameLayout, View view, boolean z, foa foaVar, gv5 gv5Var) {
        FrameLayout frameLayout2;
        if (foaVar == null || foaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(gv5Var.F instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.r && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.n = z;
        this.h = foaVar;
        gv5Var.p = new cx0(foaVar, (byte) 1);
        foaVar.e(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) gv5Var.F);
        return true;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        ol0 ol0Var = this.b;
        return ol0Var.a(ol0Var.e);
    }

    @Override
    public final bl0 getButtonsGlassColorProvider() {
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
    public final bl0 getMenuGlassColorProvider() {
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
    public final kqb getMenuResourcesProvider() {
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
    public final foa getOpenMenuOverlay() {
        if (this.r) {
            return this.h;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final jl0 i(foa foaVar) {
        jl0 c = this.a.d.c(foaVar, null, false);
        c.q(this.b);
        km8.r(c, gl.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        m05 m05Var = this.a.e;
        if (m05Var != null) {
            m05Var.k(f);
        }
    }
}
