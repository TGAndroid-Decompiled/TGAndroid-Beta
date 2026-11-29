package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public abstract class ec implements m47 {
    public final int a;
    public final View b;
    public final ooa c;
    public final wqb d;
    public final hn2 e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public boolean h;
    public Drawable n;
    public final int[] r = new int[2];
    public int s = Integer.MIN_VALUE;
    public final dc w = new dc(this, (byte) 0);
    public ViewTreeObserver x;

    public ec(int i, View view, hn2 hn2Var, wqb wqbVar) {
        this.a = i;
        this.b = view;
        this.e = hn2Var;
        this.c = (ooa) hn2Var.b;
        this.d = wqbVar;
        this.f = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 4, wqbVar, view.getContext());
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(ooa ooaVar, r7 r7Var) {
        boolean z;
        float f;
        boolean z2;
        boolean z3 = this.h;
        if (ooaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        View view = this.b;
        view.setAlpha(f);
        bd bdVar = (bd) this;
        int i = uc.h;
        if (brb.p1(0.06f, brb.v0(brb.Le, bdVar.d)) != 0 && (z2 = this.h) != z3) {
            if (z2) {
                this.n = view.getBackground();
                view.setBackground(null);
            } else {
                Drawable drawable = this.n;
                if (drawable != null) {
                    view.setBackground(drawable);
                    this.n = null;
                }
            }
        }
        ViewTreeObserver viewTreeObserver = this.x;
        dc dcVar = this.w;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.x.removeOnPreDrawListener(dcVar);
            }
            this.x = null;
        }
        if (this.h) {
            int[] iArr = this.r;
            view.getLocationInWindow(iArr);
            this.s = iArr[1];
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            this.x = viewTreeObserver2;
            viewTreeObserver2.addOnPreDrawListener(dcVar);
        }
        if (!this.h) {
            xc xcVar = bdVar.E;
            if (xcVar.a.isFocused()) {
                hm.t1(xcVar.a);
            }
            xcVar.a.clearFocus();
        }
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        View view = this.b;
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        return true;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return ((kr1) this.e.f).Q1();
    }

    @Override
    public final bm0 getButtonsGlassColorProvider() {
        return (kr1) this.e.f;
    }

    @Override
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public final bm0 getMenuGlassColorProvider() {
        return (bm0) this.e.e;
    }

    @Override
    public final View getMenuHostView() {
        return this.b;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final wqb getMenuResourcesProvider() {
        return this.d;
    }

    @Override
    public final int getMenuRise() {
        return 0;
    }

    @Override
    public final View getMenuView() {
        return this.b;
    }

    @Override
    public final ooa getOpenMenuOverlay() {
        if (this.h) {
            return this.c;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final jm0 j(ooa ooaVar) {
        hn2 hn2Var = this.e;
        jm0 c = ((lm0) hn2Var.c).c(ooaVar, null, false);
        c.q((bm0) hn2Var.e);
        um8.r(c, hm.L(22.0f), 6.0f);
        return c;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        i15 i15Var = (i15) this.e.d;
        if (i15Var != null) {
            i15Var.k(f);
        }
    }
}
