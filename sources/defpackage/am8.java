package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class am8 implements h87 {
    public int E;
    public int G;
    public int H;
    public Runnable I;
    public Runnable J;
    public sg2 K;
    public final Activity a;
    public final View b;
    public final xj1 c;
    public final gua d;
    public final sm0 e;
    public final t45 f;
    public final im0 h;
    public final wr1 n;
    public final iwb r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int F = -1;

    public am8(Activity activity, View view, xj1 xj1Var, gua guaVar, sm0 sm0Var, t45 t45Var, im0 im0Var, wr1 wr1Var, iwb iwbVar) {
        this.a = activity;
        this.b = view;
        this.c = xj1Var;
        this.d = guaVar;
        this.e = sm0Var;
        this.f = t45Var;
        this.h = im0Var;
        this.n = wr1Var;
        this.r = iwbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232591, 1, iwbVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(gua guaVar, t7 t7Var) {
        boolean z;
        if (guaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.c.u(z);
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        this.c.v(rectF);
        if (this.x) {
            rectF.bottom += bm.M(6.0f);
            return true;
        }
        rectF.top -= bm.M(6.0f);
        return true;
    }

    public final void d(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(nwb.f0(nwb.r1(0.12f, nwb.w0(nwb.E8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(bm.M(220.0f));
        frameLayout.setOnClickListener(new zl8(this, runnable, (byte) 0));
        this.s.a(frameLayout, k1f.o(-1, i));
        this.G = bm.M(i) + this.G;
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
        return this.n.Z1();
    }

    @Override
    public final im0 getButtonsGlassColorProvider() {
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
    public final im0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override
    public final View getMenuHostView() {
        return this.c.z();
    }

    @Override
    public final int getMenuMaxHeight() {
        return this.H;
    }

    @Override
    public final iwb getMenuResourcesProvider() {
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
    public final gua getOpenMenuOverlay() {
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
    public final qm0 k(gua guaVar) {
        qm0 c = this.e.c(guaVar, null, false);
        c.q(this.h);
        js8.r(c, bm.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        boolean z;
        gua guaVar = this.d;
        if (guaVar.e(this)) {
            return;
        }
        RectF rectF = new RectF();
        xj1 xj1Var = this.c;
        xj1Var.v(rectF);
        View z2 = xj1Var.z();
        int[] iArr = new int[2];
        z2.getLocationInWindow(iArr);
        Rect rect = new Rect();
        z2.getWindowVisibleDisplayFrame(rect);
        float M = bm.M(24.0f) + this.G;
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
            i4 = (int) Math.max(0.0f, Math.min(f2 - bm.M(8.0f), M - f3));
        }
        this.E = i4;
        this.I = null;
        guaVar.setOnClosed(new yl8(this, (byte) 1));
        guaVar.f(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        t45 t45Var = this.f;
        if (t45Var != null) {
            t45Var.j(f);
        }
        sg2 sg2Var = this.K;
        if (sg2Var != null) {
            ((pwc) sg2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            gua guaVar = this.d;
            if (!guaVar.I && this.w) {
                this.y = false;
                guaVar.post(new yl8(this, (byte) 0));
            }
        }
    }
}
