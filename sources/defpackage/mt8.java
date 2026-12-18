package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class mt8 implements me7 {
    public int H;
    public int J;
    public int K;
    public Runnable L;
    public Runnable M;
    public di2 N;
    public final Activity a;
    public final View b;
    public final rk1 c;
    public final i3b d;
    public final jn0 e;
    public final z95 f;
    public final zm0 h;
    public final ms1 n;
    public final f6c r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int I = -1;

    public mt8(Activity activity, View view, rk1 rk1Var, i3b i3bVar, jn0 jn0Var, z95 z95Var, zm0 zm0Var, ms1 ms1Var, f6c f6cVar) {
        this.a = activity;
        this.b = view;
        this.c = rk1Var;
        this.d = i3bVar;
        this.e = jn0Var;
        this.f = z95Var;
        this.h = zm0Var;
        this.n = ms1Var;
        this.r = f6cVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 1, f6cVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(i3b i3bVar, t7 t7Var) {
        boolean z;
        if (i3bVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.c.D(z);
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        this.c.J(rectF);
        if (this.x) {
            rectF.bottom += cm.M(6.0f);
            return true;
        }
        rectF.top -= cm.M(6.0f);
        return true;
    }

    public final void d(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(j6c.c0(j6c.p1(0.12f, j6c.u0(j6c.y8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(cm.M(220.0f));
        frameLayout.setOnClickListener(new lt8(this, runnable, (byte) 0));
        this.s.a(frameLayout, zdf.o(-1, i));
        this.J = cm.M(i) + this.J;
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
        return this.n.j();
    }

    @Override
    public final zm0 getButtonsGlassColorProvider() {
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
        return this.H;
    }

    @Override
    public final zm0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override
    public final View getMenuHostView() {
        return this.c.L();
    }

    @Override
    public final int getMenuMaxHeight() {
        return this.K;
    }

    @Override
    public final f6c getMenuResourcesProvider() {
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
    public final i3b getOpenMenuOverlay() {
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
    public final hn0 k(i3b i3bVar) {
        hn0 c = this.e.c(i3bVar, null, false);
        c.q(this.h);
        wz8.s(c, cm.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        boolean z;
        i3b i3bVar = this.d;
        if (i3bVar.e(this)) {
            return;
        }
        RectF rectF = new RectF();
        rk1 rk1Var = this.c;
        rk1Var.J(rectF);
        View L = rk1Var.L();
        int[] iArr = new int[2];
        L.getLocationInWindow(iArr);
        Rect rect = new Rect();
        L.getWindowVisibleDisplayFrame(rect);
        float M = cm.M(24.0f) + this.J;
        int i = this.K;
        if (i > 0) {
            M = Math.min(M, i);
        }
        int i2 = this.I;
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
            i4 = (int) cyb.z(M, f3, f2 - cm.M(8.0f), 0.0f);
        }
        this.H = i4;
        this.L = null;
        i3bVar.setOnClosed(new kt8(this, (byte) 1));
        i3bVar.f(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        z95 z95Var = this.f;
        if (z95Var != null) {
            z95Var.j(f);
        }
        di2 di2Var = this.N;
        if (di2Var != null) {
            ((v8d) di2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            i3b i3bVar = this.d;
            if (!i3bVar.L && this.w) {
                this.y = false;
                i3bVar.post(new kt8(this, (byte) 0));
            }
        }
    }
}
