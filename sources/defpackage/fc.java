package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public abstract class fc implements y97 {
    public final int a;
    public final View b;
    public final pva c;
    public final ule d;
    public final vn2 e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public boolean h;
    public Drawable n;
    public final int[] r = new int[2];
    public int s = Integer.MIN_VALUE;
    public final ec w = new ec(this, (byte) 0);
    public ViewTreeObserver x;

    public fc(int i, View view, vn2 vn2Var, ule uleVar) {
        this.a = i;
        this.b = view;
        this.e = vn2Var;
        this.c = (pva) vn2Var.b;
        this.d = uleVar;
        this.f = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 4, uleVar, view.getContext());
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(pva pvaVar, r7 r7Var) {
        boolean z;
        float f;
        boolean z2;
        boolean z3 = this.h;
        if (pvaVar != null) {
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
        if (yle.q1(0.06f, yle.u0(yle.Fe, bdVar.d)) != 0 && (z2 = this.h) != z3) {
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
        ec ecVar = this.w;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.x.removeOnPreDrawListener(ecVar);
            }
            this.x = null;
        }
        if (this.h) {
            int[] iArr = this.r;
            view.getLocationInWindow(iArr);
            this.s = iArr[1];
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            this.x = viewTreeObserver2;
            viewTreeObserver2.addOnPreDrawListener(ecVar);
        }
        if (!this.h) {
            xc xcVar = bdVar.H;
            if (xcVar.a.isFocused()) {
                nm.x1(xcVar.a);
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
    public final boolean f() {
        return false;
    }

    @Override
    public final boolean g(r7 r7Var) {
        return false;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return ((ur1) this.e.f).l();
    }

    @Override
    public final an0 getButtonsGlassColorProvider() {
        return (ur1) this.e.f;
    }

    @Override
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public final an0 getMenuGlassColorProvider() {
        return (an0) this.e.e;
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
    public final ule getMenuResourcesProvider() {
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
    public final pva getOpenMenuOverlay() {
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
        zt6.a(this, rectF);
        return 0.0f;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l(r7 r7Var) {
        return true;
    }

    @Override
    public final in0 m(pva pvaVar) {
        vn2 vn2Var = this.e;
        in0 c = ((kn0) vn2Var.c).c(pvaVar, null, false);
        c.q((an0) vn2Var.e);
        nu8.s(c, nm.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        b75 b75Var = (b75) this.e.d;
        if (b75Var != null) {
            b75Var.k(f);
        }
    }
}
