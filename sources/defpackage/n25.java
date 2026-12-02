package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class n25 implements m67 {
    public final ch0 a;
    public final lm0 b;
    public final stb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public kra h;
    public boolean n;
    public boolean r;

    public n25(ch0 ch0Var, lm0 lm0Var, stb stbVar, int i) {
        this.a = ch0Var;
        this.b = lm0Var;
        this.c = stbVar;
        this.d = i;
    }

    @Override
    public final boolean a() {
        return this.n;
    }

    @Override
    public final void b(kra kraVar, r7 r7Var) {
        boolean z;
        int i = 0;
        if (kraVar != null) {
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

    public final boolean f(FrameLayout frameLayout, View view, boolean z, kra kraVar, cy5 cy5Var) {
        FrameLayout frameLayout2;
        if (kraVar == null || kraVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(cy5Var.F instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.r && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.n = z;
        this.h = kraVar;
        cy5Var.p = new zx0(kraVar, (byte) 1);
        kraVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) cy5Var.F);
        return true;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        lm0 lm0Var = this.b;
        return lm0Var.a(lm0Var.e);
    }

    @Override
    public final yl0 getButtonsGlassColorProvider() {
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
    public final yl0 getMenuGlassColorProvider() {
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
    public final stb getMenuResourcesProvider() {
        return this.c;
    }

    @Override
    public final int getMenuRise() {
        return ol.M(8.0f);
    }

    @Override
    public final View getMenuView() {
        return this.f;
    }

    @Override
    public final kra getOpenMenuOverlay() {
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
    public final gm0 k(kra kraVar) {
        gm0 c = this.a.d.c(kraVar, null, false);
        c.q(this.b);
        op8.r(c, ol.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        z25 z25Var = this.a.e;
        if (z25Var != null) {
            z25Var.k(f);
        }
    }
}
