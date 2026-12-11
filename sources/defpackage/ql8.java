package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ql8 implements v77 {
    public int E;
    public int G;
    public int H;
    public Runnable I;
    public Runnable J;
    public rg2 K;
    public final Activity a;
    public final View b;
    public final uj1 c;
    public final zta d;
    public final tm0 e;
    public final t45 f;
    public final jm0 h;
    public final ur1 n;
    public final ewb r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int F = -1;

    public ql8(Activity activity, View view, uj1 uj1Var, zta ztaVar, tm0 tm0Var, t45 t45Var, jm0 jm0Var, ur1 ur1Var, ewb ewbVar) {
        this.a = activity;
        this.b = view;
        this.c = uj1Var;
        this.d = ztaVar;
        this.e = tm0Var;
        this.f = t45Var;
        this.h = jm0Var;
        this.n = ur1Var;
        this.r = ewbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232591, 1, ewbVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(zta ztaVar, t7 t7Var) {
        boolean z;
        if (ztaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.c.u(z);
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        this.c.x(rectF);
        if (this.x) {
            rectF.bottom += am.M(6.0f);
            return true;
        }
        rectF.top -= am.M(6.0f);
        return true;
    }

    public final void d(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(jwb.f0(jwb.r1(0.12f, jwb.w0(jwb.E8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(am.M(220.0f));
        frameLayout.setOnClickListener(new pl8(this, runnable, (byte) 0));
        this.s.a(frameLayout, b1f.o(-1, i));
        this.G = am.M(i) + this.G;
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
        return this.n.b2();
    }

    @Override
    public final jm0 getButtonsGlassColorProvider() {
        return this.n;
    }

    @Override
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override
    public final int getMenuDimAlpha() {
        return 51;
    }

    @Override
    public final int getMenuExtraBelow() {
        return this.E;
    }

    @Override
    public final jm0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override
    public final View getMenuHostView() {
        return this.c.C();
    }

    @Override
    public final int getMenuMaxHeight() {
        return this.H;
    }

    @Override
    public final ewb getMenuResourcesProvider() {
        return this.r;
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
    public final zta getOpenMenuOverlay() {
        if (this.w) {
            return this.d;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i() {
        return this.x;
    }

    @Override
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override
    public final rm0 k(zta ztaVar) {
        rm0 c = this.e.c(ztaVar, null, false);
        c.q(this.h);
        zr8.r(c, am.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        boolean z;
        zta ztaVar = this.d;
        if (ztaVar.e(this)) {
            return;
        }
        RectF rectF = new RectF();
        uj1 uj1Var = this.c;
        uj1Var.x(rectF);
        View C = uj1Var.C();
        int[] iArr = new int[2];
        C.getLocationInWindow(iArr);
        Rect rect = new Rect();
        C.getWindowVisibleDisplayFrame(rect);
        float M = am.M(24.0f) + this.G;
        int i = this.H;
        if (i > 0) {
            M = Math.min(M, i);
        }
        int i2 = this.F;
        int i3 = rect.bottom;
        if (i2 > 0) {
            i3 = Math.min(i3, i2);
        }
        float f = iArr[1];
        float f2 = i3 - (rectF.bottom + f);
        float f3 = (f + rectF.top) - rect.top;
        int i4 = 0;
        if (f2 < M && f2 <= f3) {
            z = true;
        } else {
            z = false;
        }
        this.x = z;
        if (z && f3 < M) {
            i4 = (int) Math.max(0.0f, Math.min(f2 - am.M(8.0f), M - f3));
        }
        this.E = i4;
        this.I = null;
        ztaVar.setOnClosed(new ol8(this, (byte) 1));
        ztaVar.f(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        t45 t45Var = this.f;
        if (t45Var != null) {
            t45Var.j(f);
        }
        rg2 rg2Var = this.K;
        if (rg2Var != null) {
            ((gwc) rg2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            zta ztaVar = this.d;
            if (!ztaVar.I && this.w) {
                this.y = false;
                ztaVar.post(new ol8(this, (byte) 0));
            }
        }
    }
}
