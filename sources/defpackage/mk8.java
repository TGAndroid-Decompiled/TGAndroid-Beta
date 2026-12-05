package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class mk8 implements x67 {
    public int E;
    public int G;
    public int H;
    public Runnable I;
    public Runnable J;
    public jg2 K;
    public final Activity a;
    public final View b;
    public final mj1 c;
    public final wsa d;
    public final jm0 e;
    public final i35 f;
    public final zl0 h;
    public final lr1 n;
    public final hvb r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int F = -1;

    public mk8(Activity activity, View view, mj1 mj1Var, wsa wsaVar, jm0 jm0Var, i35 i35Var, zl0 zl0Var, lr1 lr1Var, hvb hvbVar) {
        this.a = activity;
        this.b = view;
        this.c = mj1Var;
        this.d = wsaVar;
        this.e = jm0Var;
        this.f = i35Var;
        this.h = zl0Var;
        this.n = lr1Var;
        this.r = hvbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232589, 1, hvbVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(wsa wsaVar, s7 s7Var) {
        boolean z;
        if (wsaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.c.D(z);
    }

    @Override
    public final boolean c(s7 s7Var, RectF rectF) {
        this.c.F(rectF);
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
    public final boolean e(s7 s7Var) {
        return false;
    }

    public final void f(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(lvb.f0(lvb.p1(0.12f, lvb.v0(lvb.E8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(pl.M(220.0f));
        frameLayout.setOnClickListener(new lk8(this, runnable, (byte) 0));
        this.s.a(frameLayout, j0f.o(-1, i));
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
        return this.c.H();
    }

    @Override
    public final int getMenuMaxHeight() {
        return this.H;
    }

    @Override
    public final hvb getMenuResourcesProvider() {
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
    public final wsa getOpenMenuOverlay() {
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
    public final boolean j(s7 s7Var) {
        return true;
    }

    @Override
    public final hm0 k(wsa wsaVar) {
        hm0 c = this.e.c(wsaVar, null, false);
        c.q(this.h);
        xq8.r(c, pl.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        boolean z;
        wsa wsaVar = this.d;
        if (wsaVar.e(this)) {
            return;
        }
        RectF rectF = new RectF();
        mj1 mj1Var = this.c;
        mj1Var.F(rectF);
        View H = mj1Var.H();
        int[] iArr = new int[2];
        H.getLocationInWindow(iArr);
        Rect rect = new Rect();
        H.getWindowVisibleDisplayFrame(rect);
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
        wsaVar.setOnClosed(new kk8(this, (byte) 1));
        wsaVar.f(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        i35 i35Var = this.f;
        if (i35Var != null) {
            i35Var.k(f);
        }
        jg2 jg2Var = this.K;
        if (jg2Var != null) {
            ((ovc) jg2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            wsa wsaVar = this.d;
            if (!wsaVar.I && this.w) {
                this.y = false;
                wsaVar.post(new kk8(this, (byte) 0));
            }
        }
    }
}
