package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class tk8 implements d77 {
    public int E;
    public int G;
    public int H;
    public Runnable I;
    public Runnable J;
    public og2 K;
    public final Activity a;
    public final View b;
    public final sj1 c;
    public final jta d;
    public final nm0 e;
    public final o35 f;
    public final dm0 h;
    public final rr1 n;
    public final nvb r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int F = -1;

    public tk8(Activity activity, View view, sj1 sj1Var, jta jtaVar, nm0 nm0Var, o35 o35Var, dm0 dm0Var, rr1 rr1Var, nvb nvbVar) {
        this.a = activity;
        this.b = view;
        this.c = sj1Var;
        this.d = jtaVar;
        this.e = nm0Var;
        this.f = o35Var;
        this.h = dm0Var;
        this.n = rr1Var;
        this.r = nvbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232589, 1, nvbVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(jta jtaVar, t7 t7Var) {
        boolean z;
        if (jtaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.c.u(z);
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        this.c.A(rectF);
        if (this.x) {
            rectF.bottom += ul.M(6.0f);
            return true;
        }
        rectF.top -= ul.M(6.0f);
        return true;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final boolean e(t7 t7Var) {
        return false;
    }

    public final void f(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(svb.f0(svb.r1(0.12f, svb.w0(svb.E8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(ul.M(220.0f));
        frameLayout.setOnClickListener(new sk8(this, runnable, (byte) 0));
        this.s.a(frameLayout, n0f.o(-1, i));
        this.G = ul.M(i) + this.G;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return this.n.a2();
    }

    @Override
    public final dm0 getButtonsGlassColorProvider() {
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
    public final dm0 getMenuGlassColorProvider() {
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
    public final nvb getMenuResourcesProvider() {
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
    public final jta getOpenMenuOverlay() {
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
    public final lm0 k(jta jtaVar) {
        lm0 c = this.e.c(jtaVar, null, false);
        c.q(this.h);
        er8.r(c, ul.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        boolean z;
        jta jtaVar = this.d;
        if (jtaVar.e(this)) {
            return;
        }
        RectF rectF = new RectF();
        sj1 sj1Var = this.c;
        sj1Var.A(rectF);
        View H = sj1Var.H();
        int[] iArr = new int[2];
        H.getLocationInWindow(iArr);
        Rect rect = new Rect();
        H.getWindowVisibleDisplayFrame(rect);
        float M = ul.M(24.0f) + this.G;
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
            i4 = (int) Math.max(0.0f, Math.min(f2 - ul.M(8.0f), M - f3));
        }
        this.E = i4;
        this.I = null;
        jtaVar.setOnClosed(new rk8(this, (byte) 1));
        jtaVar.f(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        o35 o35Var = this.f;
        if (o35Var != null) {
            o35Var.j(f);
        }
        og2 og2Var = this.K;
        if (og2Var != null) {
            ((vvc) og2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            jta jtaVar = this.d;
            if (!jtaVar.I && this.w) {
                this.y = false;
                jtaVar.post(new rk8(this, (byte) 0));
            }
        }
    }
}
