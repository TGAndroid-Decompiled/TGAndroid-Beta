package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class co8 implements y97 {
    public int H;
    public int J;
    public int K;
    public Runnable L;
    public Runnable M;
    public ng2 N;
    public final Activity a;
    public final View b;
    public final ak1 c;
    public final pva d;
    public final kn0 e;
    public final b75 f;
    public final an0 h;
    public final ur1 n;
    public final ule r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int I = -1;

    public co8(Activity activity, View view, ak1 ak1Var, pva pvaVar, kn0 kn0Var, b75 b75Var, an0 an0Var, ur1 ur1Var, ule uleVar) {
        this.a = activity;
        this.b = view;
        this.c = ak1Var;
        this.d = pvaVar;
        this.e = kn0Var;
        this.f = b75Var;
        this.h = an0Var;
        this.n = ur1Var;
        this.r = uleVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232596, 1, uleVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(pva pvaVar, r7 r7Var) {
        boolean z;
        if (pvaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.c.D0(z);
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        this.c.L0(rectF);
        if (this.x) {
            rectF.bottom += nm.M(6.0f);
            return true;
        }
        rectF.top -= nm.M(6.0f);
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    public final void e(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(yle.d0(yle.q1(0.12f, yle.u0(yle.y8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(nm.M(220.0f));
        frameLayout.setOnClickListener(new bo8(this, runnable, (byte) 0));
        this.s.a(frameLayout, euh.o(-1, i));
        this.J = nm.M(i) + this.J;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean g(r7 r7Var) {
        return false;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return this.n.l();
    }

    @Override
    public final an0 getButtonsGlassColorProvider() {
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
    public final an0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override
    public final View getMenuHostView() {
        return this.c.Z0();
    }

    @Override
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override
    public final View getMenuLiftedView() {
        return null;
    }

    @Override
    public final int getMenuMaxHeight() {
        return this.K;
    }

    @Override
    public final ule getMenuResourcesProvider() {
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
    public final pva getOpenMenuOverlay() {
        if (this.w) {
            return this.d;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final float j(RectF rectF) {
        zt6.a(this, rectF);
        return 0.0f;
    }

    @Override
    public final boolean k() {
        return this.x;
    }

    @Override
    public final boolean l(r7 r7Var) {
        return true;
    }

    @Override
    public final in0 m(pva pvaVar) {
        in0 c = this.e.c(pvaVar, null, false);
        c.q(this.h);
        nu8.s(c, nm.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    public final void o() {
        boolean z;
        pva pvaVar = this.d;
        if (pvaVar.g(this)) {
            return;
        }
        RectF rectF = new RectF();
        ak1 ak1Var = this.c;
        ak1Var.L0(rectF);
        View Z0 = ak1Var.Z0();
        int[] iArr = new int[2];
        Z0.getLocationInWindow(iArr);
        Rect rect = new Rect();
        Z0.getWindowVisibleDisplayFrame(rect);
        float M = nm.M(24.0f) + this.J;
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
            i4 = (int) mob.z(M, f3, f2 - nm.M(8.0f), 0.0f);
        }
        this.H = i4;
        this.L = null;
        pvaVar.setOnClosed(new ao8(this, (byte) 1));
        pvaVar.h(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        b75 b75Var = this.f;
        if (b75Var != null) {
            b75Var.k(f);
        }
        ng2 ng2Var = this.N;
        if (ng2Var != null) {
            ((vof) ng2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            pva pvaVar = this.d;
            if (!pvaVar.L && this.w) {
                this.y = false;
                pvaVar.post(new ao8(this, (byte) 0));
            }
        }
    }
}
