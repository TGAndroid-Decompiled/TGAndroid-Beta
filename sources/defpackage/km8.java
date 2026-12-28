package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class km8 implements s87 {
    public int H;
    public int J;
    public int K;
    public Runnable L;
    public Runnable M;
    public mg2 N;
    public final Activity a;
    public final View b;
    public final zj1 c;
    public final vta d;
    public final kn0 e;
    public final a75 f;
    public final an0 h;
    public final sr1 n;
    public final wie r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int I = -1;

    public km8(Activity activity, View view, zj1 zj1Var, vta vtaVar, kn0 kn0Var, a75 a75Var, an0 an0Var, sr1 sr1Var, wie wieVar) {
        this.a = activity;
        this.b = view;
        this.c = zj1Var;
        this.d = vtaVar;
        this.e = kn0Var;
        this.f = a75Var;
        this.h = an0Var;
        this.n = sr1Var;
        this.r = wieVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232596, 1, wieVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(vta vtaVar, r7 r7Var) {
        boolean z;
        if (vtaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.c.D0(z);
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        this.c.K0(rectF);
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
        frameLayout.setBackground(aje.d0(aje.q1(0.12f, aje.u0(aje.y8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(nm.M(220.0f));
        frameLayout.setOnClickListener(new jm8(this, runnable, (byte) 0));
        this.s.a(frameLayout, nqh.o(-1, i));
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
        return this.c.X0();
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
    public final wie getMenuResourcesProvider() {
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
    public final vta getOpenMenuOverlay() {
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
        ss6.a(this, rectF);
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
    public final in0 m(vta vtaVar) {
        in0 c = this.e.c(vtaVar, null, false);
        c.q(this.h);
        vs8.s(c, nm.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    public final void o() {
        boolean z;
        vta vtaVar = this.d;
        if (vtaVar.g(this)) {
            return;
        }
        RectF rectF = new RectF();
        zj1 zj1Var = this.c;
        zj1Var.K0(rectF);
        View X0 = zj1Var.X0();
        int[] iArr = new int[2];
        X0.getLocationInWindow(iArr);
        Rect rect = new Rect();
        X0.getWindowVisibleDisplayFrame(rect);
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
            i4 = (int) emb.z(M, f3, f2 - nm.M(8.0f), 0.0f);
        }
        this.H = i4;
        this.L = null;
        vtaVar.setOnClosed(new im8(this, (byte) 1));
        vtaVar.h(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        a75 a75Var = this.f;
        if (a75Var != null) {
            a75Var.k(f);
        }
        mg2 mg2Var = this.N;
        if (mg2Var != null) {
            ((blf) mg2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            vta vtaVar = this.d;
            if (!vtaVar.L && this.w) {
                this.y = false;
                vtaVar.post(new im8(this, (byte) 0));
            }
        }
    }
}
