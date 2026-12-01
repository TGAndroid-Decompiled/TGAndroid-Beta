package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ki8 implements s57 {
    public int E;
    public int G;
    public int H;
    public Runnable I;
    public Runnable J;
    public wf2 K;
    public final Activity a;
    public final View b;
    public final zi1 c;
    public final qqa d;
    public final wl0 e;
    public final e25 f;
    public final ml0 h;
    public final yq1 n;
    public final vsb r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int F = -1;

    public ki8(Activity activity, View view, zi1 zi1Var, qqa qqaVar, wl0 wl0Var, e25 e25Var, ml0 ml0Var, yq1 yq1Var, vsb vsbVar) {
        this.a = activity;
        this.b = view;
        this.c = zi1Var;
        this.d = qqaVar;
        this.e = wl0Var;
        this.f = e25Var;
        this.h = ml0Var;
        this.n = yq1Var;
        this.r = vsbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, 1, vsbVar, activity);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(qqa qqaVar, r7 r7Var) {
        boolean z;
        if (qqaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        this.c.E(z);
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        this.c.G(rectF);
        if (this.x) {
            rectF.bottom += gl.M(6.0f);
            return true;
        }
        rectF.top -= gl.M(6.0f);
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
        frameLayout.setBackground(zsb.f0(zsb.p1(0.12f, zsb.v0(zsb.E8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(gl.M(220.0f));
        frameLayout.setOnClickListener(new ji8(this, runnable, (byte) 0));
        this.s.a(frameLayout, rxe.o(-1, i));
        this.G = gl.M(i) + this.G;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return this.n.K1();
    }

    @Override
    public final ml0 getButtonsGlassColorProvider() {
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
    public final ml0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override
    public final View getMenuHostView() {
        return this.c.J();
    }

    @Override
    public final int getMenuMaxHeight() {
        return this.H;
    }

    @Override
    public final vsb getMenuResourcesProvider() {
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
    public final qqa getOpenMenuOverlay() {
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
    public final ul0 k(qqa qqaVar) {
        ul0 c = this.e.c(qqaVar, null, false);
        c.q(this.h);
        vo8.r(c, gl.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        boolean z;
        qqa qqaVar = this.d;
        if (qqaVar.e(this)) {
            return;
        }
        RectF rectF = new RectF();
        zi1 zi1Var = this.c;
        zi1Var.G(rectF);
        View J = zi1Var.J();
        int[] iArr = new int[2];
        J.getLocationInWindow(iArr);
        Rect rect = new Rect();
        J.getWindowVisibleDisplayFrame(rect);
        float M = gl.M(24.0f) + this.G;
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
            i4 = (int) Math.max(0.0f, Math.min(f2 - gl.M(8.0f), M - f3));
        }
        this.E = i4;
        this.I = null;
        qqaVar.setOnClosed(new ii8(this, (byte) 1));
        qqaVar.f(this, null, this.s);
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        e25 e25Var = this.f;
        if (e25Var != null) {
            e25Var.k(f);
        }
        wf2 wf2Var = this.K;
        if (wf2Var != null) {
            ((zsc) wf2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (this.y && f < 0.06f) {
            qqa qqaVar = this.d;
            if (!qqaVar.I && this.w) {
                this.y = false;
                qqaVar.post(new ii8(this, (byte) 0));
            }
        }
    }
}
