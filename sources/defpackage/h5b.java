package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class h5b implements zf7 {
    public final e5b a;
    public final zi0 b;
    public final h8c c;
    public final no0 d;
    public View e;
    public boolean f;
    public boolean n;
    public RectF r;
    public int s;
    public int w;
    public int h = 0;
    public final int[] x = new int[2];
    public final Rect y = new Rect();

    public h5b(e5b e5bVar, zi0 zi0Var, h8c h8cVar) {
        this.a = e5bVar;
        this.b = zi0Var;
        this.c = h8cVar;
        this.d = fie.m(h8cVar);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(e5b e5bVar, t7 t7Var) {
        boolean z;
        if (e5bVar != null) {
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
    public final boolean d() {
        return false;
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
        no0 no0Var = this.d;
        return no0Var.a(no0Var.e);
    }

    @Override
    public final ao0 getButtonsGlassColorProvider() {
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
    public final ao0 getMenuGlassColorProvider() {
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
    public final h8c getMenuResourcesProvider() {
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
    public final e5b getOpenMenuOverlay() {
        if (this.f) {
            return this.a;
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
    public final boolean j() {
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
                i = cn.q.y / 2;
            }
            if ((this.e.getHeight() / 2) + iArr[1] > i) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean k(t7 t7Var) {
        return true;
    }

    @Override
    public final io0 l(e5b e5bVar) {
        io0 c = this.b.e.c(e5bVar, null, false);
        c.q(this.d);
        j19.s(c, cn.M(21.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        ib5 ib5Var = this.b.f;
        if (ib5Var != null) {
            ib5Var.l(f);
        }
    }
}
