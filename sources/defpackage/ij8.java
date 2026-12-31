package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ij8 implements y57 {
    public int H;
    public int J;
    public int K;
    public Runnable L;
    public Runnable M;
    public af2 N;
    public final Activity a;
    public final View b;
    public final jj1 c;
    public final yoa d;
    public final en0 e;
    public final h45 f;
    public final um0 h;
    public final ar1 n;
    public final wue r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int I = -1;

    public ij8(Activity activity, View view, jj1 jj1Var, yoa yoaVar, en0 en0Var, h45 h45Var, um0 um0Var, ar1 ar1Var, wue wueVar) {
        this.a = activity;
        this.b = view;
        this.c = jj1Var;
        this.d = yoaVar;
        this.e = en0Var;
        this.f = h45Var;
        this.h = um0Var;
        this.n = ar1Var;
        this.r = wueVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232596, 1, wueVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(yoa yoaVar, t7 t7Var) {
        boolean z;
        if (yoaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.c.K0(z);
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        this.c.v1(rectF);
        if (this.x) {
            rectF.bottom += pm.M(6.0f);
            return true;
        }
        rectF.top -= pm.M(6.0f);
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    public final void e(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(ave.d0(ave.q1(0.12f, ave.u0(ave.y8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(pm.M(220.0f));
        frameLayout.setOnClickListener(new hj8(this, runnable, (byte) 0));
        this.s.a(frameLayout, g2i.o(-1, i));
        this.J = pm.M(i) + this.J;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return this.n.j();
    }

    @Override
    public final um0 getButtonsGlassColorProvider() {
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
    public final um0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override
    public final View getMenuHostView() {
        return this.c.b2();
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
    public final wue getMenuResourcesProvider() {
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
    public final yoa getOpenMenuOverlay() {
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
        zo6.b(this, rectF);
        return 0.0f;
    }

    @Override
    public final boolean k() {
        return this.x;
    }

    @Override
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override
    public final cn0 m(yoa yoaVar) {
        cn0 c = this.e.c(yoaVar, null, false);
        c.q(this.h);
        qp8.s(c, pm.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    public final void o() {
        boolean z;
        yoa yoaVar = this.d;
        if (yoaVar.g(this)) {
            return;
        }
        RectF rectF = new RectF();
        jj1 jj1Var = this.c;
        jj1Var.v1(rectF);
        View b2 = jj1Var.b2();
        int[] iArr = new int[2];
        b2.getLocationInWindow(iArr);
        Rect rect = new Rect();
        b2.getWindowVisibleDisplayFrame(rect);
        float M = pm.M(24.0f) + this.J;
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
            i4 = (int) loa.z(M, f3, f2 - pm.M(8.0f), 0.0f);
        }
        this.H = i4;
        this.L = null;
        yoaVar.setOnClosed(new gj8(this, (byte) 1));
        yoaVar.h(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        h45 h45Var = this.f;
        if (h45Var != null) {
            h45Var.l(f);
        }
        af2 af2Var = this.N;
        if (af2Var != null) {
            ((ywf) af2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            yoa yoaVar = this.d;
            if (!yoaVar.L && this.w) {
                this.y = false;
                yoaVar.post(new gj8(this, (byte) 0));
            }
        }
    }
}
