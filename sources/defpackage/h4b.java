package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public class h4b implements kf7 {
    public final e4b a;
    public final zi0 b;
    public final z6c c;
    public final mo0 d;
    public View e;
    public boolean f;
    public boolean n;
    public RectF r;
    public int s;
    public int w;
    public int h = 0;
    public final int[] x = new int[2];
    public final Rect y = new Rect();

    public h4b(e4b e4bVar, zi0 zi0Var, z6c z6cVar) {
        this.a = e4bVar;
        this.b = zi0Var;
        this.c = z6cVar;
        this.d = che.m(z6cVar);
    }

    @Override
    public final boolean a() {
        return this instanceof i4b;
    }

    @Override
    public final void b(e4b e4bVar, t7 t7Var) {
        boolean z;
        if (e4bVar != null) {
            z = true;
        } else {
            z = false;
        }
        if (this.f == z) {
            return;
        }
        this.f = z;
        e(this.e, z);
    }

    @Override
    public boolean c(t7 t7Var, RectF rectF) {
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

    public void e(View view, boolean z) {
        if (z) {
            this.h = view.getVisibility();
            view.setVisibility(4);
        } else if (view.getVisibility() == 4) {
            view.setVisibility(this.h);
        }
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
        mo0 mo0Var = this.d;
        return mo0Var.a(mo0Var.e);
    }

    @Override
    public final zn0 getButtonsGlassColorProvider() {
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
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public final zn0 getMenuGlassColorProvider() {
        return this.d;
    }

    @Override
    public final View getMenuHostView() {
        return this.e;
    }

    @Override
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override
    public View getMenuLiftedView() {
        return null;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final z6c getMenuResourcesProvider() {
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
    public int getMenuShiftY() {
        return this.w;
    }

    @Override
    public View getMenuView() {
        return this.e;
    }

    @Override
    public final e4b getOpenMenuOverlay() {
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
    public float j(RectF rectF) {
        jz6.a(this, rectF);
        return 0.0f;
    }

    @Override
    public boolean k() {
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
    public final boolean l(t7 t7Var) {
        return !(this instanceof i4b);
    }

    @Override
    public final ho0 m(e4b e4bVar) {
        ho0 c = this.b.e.c(e4bVar, null, false);
        c.q(this.d);
        k09.s(c, cn.M(21.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        gb5 gb5Var = this.b.f;
        if (gb5Var != null) {
            gb5Var.l(f);
        }
    }
}
