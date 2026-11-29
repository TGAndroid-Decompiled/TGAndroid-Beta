package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class kg8 implements m47 {
    public int E;
    public int G;
    public int H;
    public Runnable I;
    public Runnable J;
    public zf2 K;
    public final Activity a;
    public final View b;
    public final lj1 c;
    public final ooa d;
    public final lm0 e;
    public final i15 f;
    public final bm0 h;
    public final kr1 n;
    public final wqb r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int F = -1;

    public kg8(Activity activity, View view, lj1 lj1Var, ooa ooaVar, lm0 lm0Var, i15 i15Var, bm0 bm0Var, kr1 kr1Var, wqb wqbVar) {
        this.a = activity;
        this.b = view;
        this.c = lj1Var;
        this.d = ooaVar;
        this.e = lm0Var;
        this.f = i15Var;
        this.h = bm0Var;
        this.n = kr1Var;
        this.r = wqbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232582, 1, wqbVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(ooa ooaVar, r7 r7Var) {
        boolean z;
        if (ooaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.c.d0(z);
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        this.c.l0(rectF);
        if (this.x) {
            rectF.bottom += hm.L(6.0f);
            return true;
        }
        rectF.top -= hm.L(6.0f);
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final void f(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(brb.f0(brb.p1(0.12f, brb.v0(brb.E8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(hm.L(220.0f));
        frameLayout.setOnClickListener(new jg8(this, runnable, (byte) 0));
        this.s.a(frameLayout, dve.o(-1, i));
        this.G = hm.L(i) + this.G;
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
    public final bm0 getButtonsGlassColorProvider() {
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
    public final bm0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override
    public final View getMenuHostView() {
        return this.c.w0();
    }

    @Override
    public final int getMenuMaxHeight() {
        return this.H;
    }

    @Override
    public final wqb getMenuResourcesProvider() {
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
    public final ooa getOpenMenuOverlay() {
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
    public final jm0 j(ooa ooaVar) {
        jm0 c = this.e.c(ooaVar, null, false);
        c.q(this.h);
        um8.r(c, hm.L(22.0f), 6.0f);
        return c;
    }

    public final void k() {
        boolean z;
        ooa ooaVar = this.d;
        if (ooaVar.d(this)) {
            return;
        }
        RectF rectF = new RectF();
        lj1 lj1Var = this.c;
        lj1Var.l0(rectF);
        View w0 = lj1Var.w0();
        int[] iArr = new int[2];
        w0.getLocationInWindow(iArr);
        Rect rect = new Rect();
        w0.getWindowVisibleDisplayFrame(rect);
        float L = hm.L(24.0f) + this.G;
        int i = this.H;
        if (i > 0) {
            L = Math.min(L, i);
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
        if (f2 < L && f2 <= f3) {
            z = true;
        } else {
            z = false;
        }
        this.x = z;
        if (z && f3 < L) {
            i4 = (int) Math.max(0.0f, Math.min(f2 - hm.L(8.0f), L - f3));
        }
        this.E = i4;
        this.I = null;
        ooaVar.setOnClosed(new ig8(this, (byte) 1));
        ooaVar.e(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        i15 i15Var = this.f;
        if (i15Var != null) {
            i15Var.k(f);
        }
        zf2 zf2Var = this.K;
        if (zf2Var != null) {
            ((zqc) zf2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            ooa ooaVar = this.d;
            if (!ooaVar.I && this.w) {
                this.y = false;
                ooaVar.post(new ig8(this, (byte) 0));
            }
        }
    }
}
