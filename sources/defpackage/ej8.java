package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ej8 implements n67 {
    public int E;
    public int G;
    public int H;
    public Runnable I;
    public Runnable J;
    public kg2 K;
    public final Activity a;
    public final View b;
    public final nj1 c;
    public final kra d;
    public final jm0 e;
    public final a35 f;
    public final zl0 h;
    public final mr1 n;
    public final stb r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int F = -1;

    public ej8(Activity activity, View view, nj1 nj1Var, kra kraVar, jm0 jm0Var, a35 a35Var, zl0 zl0Var, mr1 mr1Var, stb stbVar) {
        this.a = activity;
        this.b = view;
        this.c = nj1Var;
        this.d = kraVar;
        this.e = jm0Var;
        this.f = a35Var;
        this.h = zl0Var;
        this.n = mr1Var;
        this.r = stbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232585, 1, stbVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(kra kraVar, r7 r7Var) {
        boolean z;
        if (kraVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.c.v(z);
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        this.c.z(rectF);
        if (this.x) {
            rectF.bottom += pl.M(6.0f);
            return true;
        }
        rectF.top -= pl.M(6.0f);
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

    public final void f(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(wtb.f0(wtb.p1(0.12f, wtb.v0(wtb.E8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(pl.M(220.0f));
        frameLayout.setOnClickListener(new dj8(this, runnable, (byte) 0));
        this.s.a(frameLayout, sye.o(-1, i));
        this.G = pl.M(i) + this.G;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return this.n.Q1();
    }

    @Override
    public final zl0 getButtonsGlassColorProvider() {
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
    public final zl0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override
    public final View getMenuHostView() {
        return this.c.A();
    }

    @Override
    public final int getMenuMaxHeight() {
        return this.H;
    }

    @Override
    public final stb getMenuResourcesProvider() {
        return this.r;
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
    public final kra getOpenMenuOverlay() {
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
    public final boolean j(r7 r7Var) {
        return true;
    }

    @Override
    public final hm0 k(kra kraVar) {
        hm0 c = this.e.c(kraVar, null, false);
        c.q(this.h);
        op8.r(c, pl.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        boolean z;
        kra kraVar = this.d;
        if (kraVar.e(this)) {
            return;
        }
        RectF rectF = new RectF();
        nj1 nj1Var = this.c;
        nj1Var.z(rectF);
        View A = nj1Var.A();
        int[] iArr = new int[2];
        A.getLocationInWindow(iArr);
        Rect rect = new Rect();
        A.getWindowVisibleDisplayFrame(rect);
        float M = pl.M(24.0f) + this.G;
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
            i4 = (int) Math.max(0.0f, Math.min(f2 - pl.M(8.0f), M - f3));
        }
        this.E = i4;
        this.I = null;
        kraVar.setOnClosed(new cj8(this, (byte) 1));
        kraVar.f(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        a35 a35Var = this.f;
        if (a35Var != null) {
            a35Var.k(f);
        }
        kg2 kg2Var = this.K;
        if (kg2Var != null) {
            ((ztc) kg2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            kra kraVar = this.d;
            if (!kraVar.I && this.w) {
                this.y = false;
                kraVar.post(new cj8(this, (byte) 0));
            }
        }
    }
}
