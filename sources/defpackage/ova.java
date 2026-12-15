package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class ova implements u87 {
    public final lva a;
    public final oh0 b;
    public final ayb c;
    public final xm0 d;
    public View e;
    public boolean f;
    public boolean n;
    public RectF r;
    public int s;
    public int w;
    public int h = 0;
    public final int[] x = new int[2];
    public final Rect y = new Rect();

    public ova(lva lvaVar, oh0 oh0Var, ayb aybVar) {
        this.a = lvaVar;
        this.b = oh0Var;
        this.c = aybVar;
        this.d = s4e.l(aybVar);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(lva lvaVar, t7 t7Var) {
        boolean z;
        if (lvaVar != null) {
            z = true;
        } else {
            z = false;
        }
        if (this.f != z) {
            this.f = z;
            View view = this.e;
            if (z) {
                this.h = view.getVisibility();
                this.e.setVisibility(4);
            } else if (view.getVisibility() == 4) {
                this.e.setVisibility(this.h);
            }
        }
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        RectF rectF2 = this.r;
        if (rectF2 != null) {
            rectF.set(rectF2);
            return true;
        }
        rectF.set(0.0f, 0.0f, this.e.getWidth(), this.e.getHeight());
        return true;
    }

    @Override
    public final boolean e() {
        return false;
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
        xm0 xm0Var = this.d;
        return xm0Var.a(xm0Var.e);
    }

    @Override
    public final jm0 getButtonsGlassColorProvider() {
        return this.d;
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
        return this.d;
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
    public final ayb getMenuResourcesProvider() {
        return this.c;
    }

    @Override
    public final int getMenuRise() {
        return 0;
    }

    @Override
    public final int getMenuShiftX() {
        return this.s;
    }

    @Override
    public final int getMenuShiftY() {
        return this.w;
    }

    @Override
    public final View getMenuView() {
        return this.e;
    }

    @Override
    public final lva getOpenMenuOverlay() {
        if (this.f) {
            return this.a;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i() {
        int i;
        View view = this.e;
        if (view != null && !this.n) {
            int[] iArr = this.x;
            view.getLocationOnScreen(iArr);
            View view2 = this.e;
            Rect rect = this.y;
            view2.getWindowVisibleDisplayFrame(rect);
            if (rect.height() > 0) {
                i = rect.centerY();
            } else {
                i = bm.q.y / 2;
            }
            if ((this.e.getHeight() / 2) + iArr[1] > i) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override
    public final rm0 k(lva lvaVar) {
        rm0 c = this.b.e.c(lvaVar, null, false);
        c.q(this.d);
        dt8.s(c, bm.M(21.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        k55 k55Var = this.b.f;
        if (k55Var != null) {
            k55Var.j(f);
        }
    }
}
