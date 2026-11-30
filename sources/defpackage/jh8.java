package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class jh8 implements u47 {
    public int E;
    public int G;
    public int H;
    public Runnable I;
    public Runnable J;
    public df2 K;
    public final Activity a;
    public final View b;
    public final ni1 c;
    public final mpa d;
    public final ll0 e;
    public final h15 f;
    public final bl0 h;
    public final mq1 n;
    public final trb r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int F = -1;

    public jh8(Activity activity, View view, ni1 ni1Var, mpa mpaVar, ll0 ll0Var, h15 h15Var, bl0 bl0Var, mq1 mq1Var, trb trbVar) {
        this.a = activity;
        this.b = view;
        this.c = ni1Var;
        this.d = mpaVar;
        this.e = ll0Var;
        this.f = h15Var;
        this.h = bl0Var;
        this.n = mq1Var;
        this.r = trbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, 1, trbVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(mpa mpaVar, r7 r7Var) {
        boolean z;
        if (mpaVar != null) {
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
            rectF.bottom += hl.M(6.0f);
            return true;
        }
        rectF.top -= hl.M(6.0f);
        return true;
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final void e(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(xrb.f0(xrb.p1(0.12f, xrb.v0(xrb.E8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(hl.M(220.0f));
        frameLayout.setOnClickListener(new ih8(this, runnable, (byte) 0));
        this.s.a(frameLayout, rwe.o(-1, i));
        this.G = hl.M(i) + this.G;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return this.n.Q1();
    }

    @Override
    public final bl0 getButtonsGlassColorProvider() {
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
    public final bl0 getMenuGlassColorProvider() {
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
    public final trb getMenuResourcesProvider() {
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
    public final mpa getOpenMenuOverlay() {
        if (this.w) {
            return this.d;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return this.x;
    }

    @Override
    public final jl0 i(mpa mpaVar) {
        jl0 c = this.e.c(mpaVar, null, false);
        c.q(this.h);
        tn8.r(c, hl.M(22.0f), 6.0f);
        return c;
    }

    public final void j() {
        boolean z;
        mpa mpaVar = this.d;
        if (mpaVar.d(this)) {
            return;
        }
        RectF rectF = new RectF();
        ni1 ni1Var = this.c;
        ni1Var.l0(rectF);
        View w0 = ni1Var.w0();
        int[] iArr = new int[2];
        w0.getLocationInWindow(iArr);
        Rect rect = new Rect();
        w0.getWindowVisibleDisplayFrame(rect);
        float M = hl.M(24.0f) + this.G;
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
            i4 = (int) Math.max(0.0f, Math.min(f2 - hl.M(8.0f), M - f3));
        }
        this.E = i4;
        this.I = null;
        mpaVar.setOnClosed(new hh8(this, (byte) 1));
        mpaVar.e(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        h15 h15Var = this.f;
        if (h15Var != null) {
            h15Var.k(f);
        }
        df2 df2Var = this.K;
        if (df2Var != null) {
            ((zrc) df2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            mpa mpaVar = this.d;
            if (!mpaVar.I && this.w) {
                this.y = false;
                mpaVar.post(new hh8(this, (byte) 0));
            }
        }
    }
}
