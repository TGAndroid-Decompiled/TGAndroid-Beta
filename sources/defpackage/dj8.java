package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class dj8 implements l67 {
    public int E;
    public int G;
    public int H;
    public Runnable I;
    public Runnable J;
    public jg2 K;
    public final Activity a;
    public final View b;
    public final mj1 c;
    public final jra d;
    public final im0 e;
    public final y25 f;
    public final yl0 h;
    public final lr1 n;
    public final rtb r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int F = -1;

    public dj8(Activity activity, View view, mj1 mj1Var, jra jraVar, im0 im0Var, y25 y25Var, yl0 yl0Var, lr1 lr1Var, rtb rtbVar) {
        this.a = activity;
        this.b = view;
        this.c = mj1Var;
        this.d = jraVar;
        this.e = im0Var;
        this.f = y25Var;
        this.h = yl0Var;
        this.n = lr1Var;
        this.r = rtbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232585, 1, rtbVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(jra jraVar, r7 r7Var) {
        boolean z;
        if (jraVar != null) {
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
            rectF.bottom += ol.M(6.0f);
            return true;
        }
        rectF.top -= ol.M(6.0f);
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
        frameLayout.setMinimumWidth(ol.M(220.0f));
        frameLayout.setOnClickListener(new cj8(this, runnable, (byte) 0));
        this.s.a(frameLayout, sye.o(-1, i));
        this.G = ol.M(i) + this.G;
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
    public final yl0 getButtonsGlassColorProvider() {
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
    public final yl0 getMenuGlassColorProvider() {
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
    public final rtb getMenuResourcesProvider() {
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
    public final jra getOpenMenuOverlay() {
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
    public final gm0 k(jra jraVar) {
        gm0 c = this.e.c(jraVar, null, false);
        c.q(this.h);
        np8.r(c, ol.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        boolean z;
        jra jraVar = this.d;
        if (jraVar.e(this)) {
            return;
        }
        RectF rectF = new RectF();
        mj1 mj1Var = this.c;
        mj1Var.z(rectF);
        View A = mj1Var.A();
        int[] iArr = new int[2];
        A.getLocationInWindow(iArr);
        Rect rect = new Rect();
        A.getWindowVisibleDisplayFrame(rect);
        float M = ol.M(24.0f) + this.G;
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
            i4 = (int) Math.max(0.0f, Math.min(f2 - ol.M(8.0f), M - f3));
        }
        this.E = i4;
        this.I = null;
        jraVar.setOnClosed(new bj8(this, (byte) 1));
        jraVar.f(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        y25 y25Var = this.f;
        if (y25Var != null) {
            y25Var.k(f);
        }
        jg2 jg2Var = this.K;
        if (jg2Var != null) {
            ((ytc) jg2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            jra jraVar = this.d;
            if (!jraVar.I && this.w) {
                this.y = false;
                jraVar.post(new bj8(this, (byte) 0));
            }
        }
    }
}
