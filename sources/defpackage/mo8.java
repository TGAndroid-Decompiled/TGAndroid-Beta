package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class mo8 implements y97 {
    public int E;
    public int G;
    public int H;
    public Runnable I;
    public Runnable J;
    public ah2 K;
    public final Activity a;
    public final View b;
    public final uj1 c;
    public final mxa d;
    public final sm0 e;
    public final v55 f;
    public final im0 h;
    public final mr1 n;
    public final k0c r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int F = -1;

    public mo8(Activity activity, View view, uj1 uj1Var, mxa mxaVar, sm0 sm0Var, v55 v55Var, im0 im0Var, mr1 mr1Var, k0c k0cVar) {
        this.a = activity;
        this.b = view;
        this.c = uj1Var;
        this.d = mxaVar;
        this.e = sm0Var;
        this.f = v55Var;
        this.h = im0Var;
        this.n = mr1Var;
        this.r = k0cVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 1, k0cVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(mxa mxaVar, t7 t7Var) {
        boolean z;
        if (mxaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.c.G(z);
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        this.c.M(rectF);
        if (this.x) {
            rectF.bottom += bm.M(6.0f);
            return true;
        }
        rectF.top -= bm.M(6.0f);
        return true;
    }

    public final void d(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(p0c.d0(p0c.p1(0.12f, p0c.u0(p0c.y8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(bm.M(220.0f));
        frameLayout.setOnClickListener(new lo8(this, runnable, (byte) 0));
        this.s.a(frameLayout, o6f.o(-1, i));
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
        return this.n.j();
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
        return this.c.U();
    }

    @Override
    public final int getMenuMaxHeight() {
        return this.H;
    }

    @Override
    public final k0c getMenuResourcesProvider() {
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
    public final mxa getOpenMenuOverlay() {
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
    public final qm0 k(mxa mxaVar) {
        qm0 c = this.e.c(mxaVar, null, false);
        c.q(this.h);
        vu8.s(c, bm.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        boolean z;
        mxa mxaVar = this.d;
        if (mxaVar.e(this)) {
            return;
        }
        RectF rectF = new RectF();
        uj1 uj1Var = this.c;
        uj1Var.M(rectF);
        View U = uj1Var.U();
        int[] iArr = new int[2];
        U.getLocationInWindow(iArr);
        Rect rect = new Rect();
        U.getWindowVisibleDisplayFrame(rect);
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
        mxaVar.setOnClosed(new ko8(this, (byte) 1));
        mxaVar.f(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        v55 v55Var = this.f;
        if (v55Var != null) {
            v55Var.l(f);
        }
        ah2 ah2Var = this.K;
        if (ah2Var != null) {
            ((t1d) ah2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            mxa mxaVar = this.d;
            if (!mxaVar.I && this.w) {
                this.y = false;
                mxaVar.post(new ko8(this, (byte) 0));
            }
        }
    }
}
