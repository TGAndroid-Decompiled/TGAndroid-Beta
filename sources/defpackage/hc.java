package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public abstract class hc implements kf7 {
    public final int a;
    public final View b;
    public final e4b c;
    public final z6c d;
    public final pq2 e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public boolean h;
    public Drawable n;
    public final int[] r = new int[2];
    public int s = Integer.MIN_VALUE;
    public final gc w = new gc(this, (byte) 0);
    public ViewTreeObserver x;

    public hc(int i, View view, pq2 pq2Var, z6c z6cVar) {
        this.a = i;
        this.b = view;
        this.e = pq2Var;
        this.c = (e4b) pq2Var.b;
        this.d = z6cVar;
        this.f = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 4, z6cVar, view.getContext());
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(e4b e4bVar, t7 t7Var) {
        boolean z;
        float f;
        boolean z2;
        boolean z3 = this.h;
        if (e4bVar != null) {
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
        fd fdVar = (fd) this;
        int i = yc.h;
        if (d7c.q1(0.06f, d7c.u0(d7c.Fe, fdVar.d)) != 0 && (z2 = this.h) != z3) {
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
        gc gcVar = this.w;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.x.removeOnPreDrawListener(gcVar);
            }
            this.x = null;
        }
        if (this.h) {
            int[] iArr = this.r;
            view.getLocationInWindow(iArr);
            this.s = iArr[1];
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            this.x = viewTreeObserver2;
            viewTreeObserver2.addOnPreDrawListener(gcVar);
        }
        if (!this.h) {
            bd bdVar = fdVar.H;
            if (bdVar.a.isFocused()) {
                cn.x1(bdVar.a);
            }
            bdVar.a.clearFocus();
        }
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        View view = this.b;
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        return true;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return ((it1) this.e.f).i();
    }

    @Override
    public final zn0 getButtonsGlassColorProvider() {
        return (it1) this.e.f;
    }

    @Override
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public final zn0 getMenuGlassColorProvider() {
        return (zn0) this.e.e;
    }

    @Override
    public final View getMenuHostView() {
        return this.b;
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
    public final z6c getMenuResourcesProvider() {
        return this.d;
    }

    @Override
    public final int getMenuRise() {
        return 0;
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
        return this.b;
    }

    @Override
    public final e4b getOpenMenuOverlay() {
        if (this.h) {
            return this.c;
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
    public final float j(RectF rectF) {
        jz6.a(this, rectF);
        return 0.0f;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override
    public final ho0 m(e4b e4bVar) {
        pq2 pq2Var = this.e;
        ho0 c = ((jo0) pq2Var.c).c(e4bVar, null, false);
        c.q((zn0) pq2Var.e);
        k09.s(c, cn.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        gb5 gb5Var = (gb5) this.e.d;
        if (gb5Var != null) {
            gb5Var.l(f);
        }
    }
}
