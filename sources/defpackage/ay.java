package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.b;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class ay implements zh0, uz0 {
    public ValueAnimator H;
    public ValueAnimator I;
    public boolean J;
    public boolean K;
    public boolean L;
    public float M;
    public boolean N;
    public final l O;
    public final cp a = new cp((int[]) null);
    public e b;
    public final zx c;
    public View d;
    public iz0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public dg8 w;
    public float x;
    public float y;

    public ay(l lVar, e eVar) {
        this.O = lVar;
        this.b = eVar;
        eVar.getResourceProvider();
        zx zxVar = new zx(this, eVar.getContext());
        this.c = zxVar;
        new o46(zxVar, true, new ng2(this, (byte) 3));
    }

    public final void A() {
        float f;
        View view = this.d;
        if (view == null) {
            return;
        }
        float x = x();
        float f2 = 1.0f - this.x;
        if (this.n) {
            f = 0.0f;
        } else {
            f = this.y;
        }
        view.setTranslationY(Math.max(f2, f) * x);
        this.c.invalidate();
    }

    @Override
    public final void a(boolean z) {
        if (this.h) {
            return;
        }
        this.h = true;
        this.n = z;
        if (z) {
            LaunchActivity.N1.A0.b(this);
        } else {
            n(true, new b1(this, (byte) 27));
        }
        u();
        r();
    }

    @Override
    public final void b(boolean z) {
        this.N = z;
        l lVar = this.O;
        lVar.y0[0].setLastVisible(z);
        lVar.y0[1].setLastVisible(false);
    }

    @Override
    public final nz0 c() {
        int v0;
        int v02;
        float progress;
        nz0 nz0Var = new nz0();
        l lVar = this.O;
        nz0Var.E = lVar.l0.getTitle();
        nz0Var.J = lVar;
        k kVar = lVar.y0[0];
        Bitmap bitmap = null;
        if (kVar != null && apa.q0) {
            v0 = kVar.getActionBarColor();
        } else {
            v0 = yle.v0(null, yle.yl, false);
        }
        nz0Var.q = v0;
        k kVar2 = lVar.y0[0];
        if (kVar2 != null && apa.q0) {
            v02 = kVar2.getBackgroundColor();
        } else {
            v02 = yle.v0(null, yle.yl, false);
        }
        nz0Var.r = v02;
        nz0Var.n = true;
        if (!this.J) {
            progress = 0.0f;
        } else {
            progress = lVar.y0[0].getProgress();
        }
        nz0Var.I = progress;
        k kVar3 = lVar.y0[0];
        nz0Var.c = kVar3;
        if (kVar3 != null && kVar3.getWebView() != null) {
            bitmap = lVar.y0[0].getWebView().getFavicon();
        }
        nz0Var.F = bitmap;
        k kVar4 = nz0Var.c;
        if (kVar4 != null) {
            nz0Var.g = kVar4.getWidth();
            nz0Var.h = nz0Var.c.getHeight();
        }
        nz0Var.i = y();
        nz0Var.D = yle.I.o();
        return nz0Var;
    }

    @Override
    public final vz0 mo4d() {
        return this.c;
    }

    @Override
    public final void dismiss() {
        a(true);
    }

    @Override
    public final int e(int i) {
        float min;
        if (this.n) {
            min = 0.0f;
        } else {
            min = Math.min(this.x, 1.0f - this.y) * (1.0f - this.M);
        }
        int v = v();
        fv fvVar = this.O.l0;
        if (fvVar != null) {
            v = so2.f(fvVar.e0, v, fvVar.y);
        }
        return so2.f(min, i, v);
    }

    @Override
    public final boolean f() {
        float min;
        int f;
        float f2 = 0.0f;
        if (this.n) {
            min = 0.0f;
        } else {
            min = (1.0f - this.M) * Math.min(this.x, 1.0f - this.y);
        }
        if (this.J && min > 0.25f) {
            if (!apa.q0) {
                f = yle.v0(null, yle.yl, false);
            } else {
                l lVar = this.O;
                if (lVar.y0[0].getVisibility() == 0) {
                    f2 = 1.0f - (lVar.y0[0].getTranslationX() / lVar.y0[0].getWidth());
                }
                f = so2.f(1.0f - f2, lVar.y0[0].getActionBarColor(), lVar.y0[1].getActionBarColor());
            }
            if (nm.B(f) >= 0.721f) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean h() {
        if (this.K && this.y <= 0.0f && this.x >= 1.0f && this.M <= 0.0f && !this.n && !this.h) {
            return true;
        }
        return false;
    }

    @Override
    public final defpackage.v41 i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ay.i():v41");
    }

    @Override
    public final boolean j() {
        return this.f;
    }

    @Override
    public final boolean k(iz0 iz0Var) {
        this.e = iz0Var;
        if (iz0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        ofFloat.addUpdateListener(new xx(this, (byte) 0));
        return ofFloat;
    }

    @Override
    public final void m(Runnable runnable) {
        this.w = (dg8) runnable;
    }

    public final void n(boolean z, b1 b1Var) {
        float f;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.y;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new xx(this, (byte) 2));
        this.I.addListener(new yx(this, z, b1Var, (byte) 0));
        this.I.setInterpolator(i63.h);
        this.I.setDuration(250L);
        this.I.start();
    }

    public final void o() {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, 1.0f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new xx(this, (byte) 1));
        this.H.addListener(new g0(this, (byte) 14));
        this.H.setInterpolator(i63.h);
        this.H.setDuration(320L);
        this.H.start();
    }

    @Override
    public final void p() {
        l lVar = this.O;
        if (lVar.s0) {
            nm.x1(this.c);
            return;
        }
        fv fvVar = lVar.l0;
        if (fvVar.a0) {
            fvVar.h(false);
        } else if (fvVar.d0) {
            fvVar.k(false);
        } else {
            if (lVar.G()) {
                k kVar = lVar.y0[0];
                if (kVar.s) {
                    if (kVar.e() && kVar.getWebView() != null) {
                        kVar.getWebView().goBack();
                        return;
                    }
                    return;
                }
            }
            if (lVar.h0.size() > 1) {
                lVar.D();
            } else {
                a(false);
            }
        }
    }

    public final void q(e eVar) {
        yv1 yv1Var;
        ts1 ts1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof yv1) && (ts1Var = (yv1Var = (yv1) eVar).e0) != null) {
            ts1Var.X();
            yv1Var.e0.R0(true, false, true);
        }
        iz0 iz0Var = this.e;
        if (iz0Var != null) {
            if (!iz0Var.e) {
                iz0Var.e = true;
                try {
                    iz0Var.show();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        } else {
            zx zxVar = this.c;
            nm.F2(zxVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(zxVar);
            }
        }
        l lVar = this.O;
        k kVar = lVar.y0[0];
        if (kVar != null && kVar.J) {
            if (kVar.getWebView() != null) {
                kVar.getWebView().onResume();
            }
            kVar.J = false;
        }
        k kVar2 = lVar.y0[1];
        if (kVar2 != null && kVar2.J) {
            if (kVar2.getWebView() != null) {
                kVar2.getWebView().onResume();
            }
            kVar2.J = false;
        }
        l.g1.add(lVar);
    }

    public final void r() {
        if (this.s != h()) {
            this.s = h();
            if (this.b.getParentLayout() instanceof ActionBarLayout) {
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.b.getParentLayout();
                b bVar = actionBarLayout.s;
                if (bVar != null) {
                    bVar.invalidate();
                }
                b bVar2 = actionBarLayout.x;
                if (bVar2 != null) {
                    bVar2.invalidate();
                    return;
                }
                return;
            }
            zx zxVar = this.c;
            if (zxVar.getParent() instanceof View) {
                ((View) zxVar.getParent()).invalidate();
            }
        }
    }

    @Override
    public final void release() {
        this.r = true;
        l lVar = this.O;
        k[] kVarArr = lVar.y0;
        k kVar = kVarArr[0];
        if (kVar != null && kVar.h) {
            rx rxVar = kVar.e;
            rxVar.setSwipeOffsetY((-rxVar.f) + rxVar.e);
            kVarArr = lVar.y0;
            kVarArr[0].h = false;
        }
        k kVar2 = kVarArr[0];
        if (kVar2 != null && !kVar2.J) {
            if (kVar2.getWebView() != null) {
                kVar2.getWebView().onPause();
            }
            kVar2.J = true;
        }
        k kVar3 = lVar.y0[1];
        if (kVar3 != null && !kVar3.J) {
            if (kVar3.getWebView() != null) {
                kVar3.getWebView().onPause();
            }
            kVar3.J = true;
        }
        iz0 iz0Var = this.e;
        if (iz0Var != null) {
            iz0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            nm.F2(this.c);
        }
        dg8 dg8Var = this.w;
        if (dg8Var != null) {
            dg8Var.run();
            this.w = null;
        }
        l.g1.remove(lVar);
    }

    @Override
    public final boolean s() {
        zx zxVar;
        if (!this.h && !this.r && this.x > 0.5f && (zxVar = this.c) != null && zxVar.isAttachedToWindow()) {
            if (nm.Y1(Utilities.l(zxVar.e0.c), zxVar.l0.y() - nm.M(20.0f), 0) < zxVar.getHeight() && this.M < 1.0f) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean t(Dialog dialog) {
        return false;
    }

    public final void u() {
        View view;
        iz0 iz0Var = this.e;
        zx zxVar = this.c;
        if (iz0Var != null) {
            view = iz0Var.b;
        } else {
            view = zxVar;
        }
        nm.r3(view, f());
        iz0 iz0Var2 = this.e;
        boolean z = false;
        if (iz0Var2 != null) {
            int e = iz0Var2.a.e(yle.v0(null, yle.U6, false));
            iz0Var2.d.setColor(e);
            iz0Var2.c.invalidate();
            nm.t3(iz0Var2, e, true, null);
            if (nm.B(e) >= 0.721f) {
                z = true;
            }
            nm.n3(iz0Var2, z);
            LaunchActivity.N1.H(true, true, true);
            return;
        }
        LaunchActivity.N1.H(true, true, true);
        if (nm.B(e(yle.v0(null, yle.U6, false))) >= 0.721f) {
            z = true;
        }
        nm.o3(zxVar, z);
    }

    public final int v() {
        float translationX;
        if (!apa.q0) {
            return yle.v0(null, yle.Bl, false);
        }
        l lVar = this.O;
        if (lVar.y0[0].getVisibility() != 0) {
            translationX = 0.0f;
        } else {
            translationX = 1.0f - (lVar.y0[0].getTranslationX() / lVar.y0[0].getWidth());
        }
        return so2.f(1.0f - translationX, lVar.y0[0].getBackgroundColor(), lVar.y0[1].getBackgroundColor());
    }

    @Override
    public final boolean w() {
        return this.c.isAttachedToWindow();
    }

    public final int x() {
        int height;
        int M = nm.M(16.0f);
        View view = this.d;
        if (view == null) {
            height = nm.q.y;
        } else {
            height = view.getHeight();
        }
        return y69.f(20.0f, y(), M + height);
    }

    public final int y() {
        float f;
        l lVar = this.O;
        int i = 0;
        k kVar = lVar.y0[0];
        if (kVar != null && kVar.getVisibility() == 0) {
            f = 1.0f - (lVar.y0[0].getTranslationX() / lVar.y0[0].getWidth());
        } else {
            f = 0.0f;
        }
        float f2 = 1.0f - f;
        k kVar2 = lVar.y0[0];
        if (kVar2 != null && kVar2.getVisibility() == 0) {
            i = (int) (lVar.y0[0].getAlpha() * lVar.y0[0].getListTop() * f);
        }
        k kVar3 = lVar.y0[1];
        if (kVar3 != null && kVar3.getVisibility() == 0) {
            return i + ((int) (lVar.y0[1].getAlpha() * lVar.y0[1].getListTop() * f2));
        }
        return i;
    }

    public final void z() {
        l lVar = this.O;
        lVar.y0[0].setLastVisible(this.N);
        lVar.y0[1].setLastVisible(false);
    }

    @Override
    public final View d() {
        return this.c;
    }

    @Override
    public final void g(int i) {
    }
}
