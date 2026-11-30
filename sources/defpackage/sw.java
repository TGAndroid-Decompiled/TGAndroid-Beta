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
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class sw implements ag0, ey0 {
    public ValueAnimator E;
    public ValueAnimator F;
    public boolean G;
    public boolean H;
    public boolean I;
    public float J;
    public boolean K;
    public final o L;
    public final pn a = new pn((int[]) null);
    public e b;
    public final rw c;
    public View d;
    public tx0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public c98 w;
    public float x;
    public float y;

    public sw(o oVar, e eVar) {
        this.L = oVar;
        this.b = eVar;
        eVar.getResourceProvider();
        rw rwVar = new rw(this, eVar.getContext());
        this.c = rwVar;
        new vz5(rwVar, true, new df2(this, (byte) 4));
    }

    public final void A() {
        float f;
        View view = this.d;
        if (view == null) {
            return;
        }
        float w = w();
        float f2 = 1.0f - this.x;
        if (this.n) {
            f = 0.0f;
        } else {
            f = this.y;
        }
        view.setTranslationY(Math.max(f2, f) * w);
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
            LaunchActivity.H1.x0.b(this);
        } else {
            m(true, new c1(this, (byte) 24));
        }
        u();
        r();
    }

    @Override
    public final void b(boolean z) {
        this.K = z;
        o oVar = this.L;
        oVar.v0[0].setLastVisible(z);
        oVar.v0[1].setLastVisible(false);
    }

    @Override
    public final yx0 c() {
        int w0;
        int w02;
        float progress;
        yx0 yx0Var = new yx0();
        o oVar = this.L;
        yx0Var.E = oVar.i0.getTitle();
        yx0Var.J = oVar;
        m mVar = oVar.v0[0];
        Bitmap bitmap = null;
        if (mVar != null && qia.s0) {
            w0 = mVar.getActionBarColor();
        } else {
            w0 = xrb.w0(null, xrb.Gl, false);
        }
        yx0Var.q = w0;
        m mVar2 = oVar.v0[0];
        if (mVar2 != null && qia.s0) {
            w02 = mVar2.getBackgroundColor();
        } else {
            w02 = xrb.w0(null, xrb.Gl, false);
        }
        yx0Var.r = w02;
        yx0Var.n = true;
        if (!this.G) {
            progress = 0.0f;
        } else {
            progress = oVar.v0[0].getProgress();
        }
        yx0Var.I = progress;
        m mVar3 = oVar.v0[0];
        yx0Var.c = mVar3;
        if (mVar3 != null && mVar3.getWebView() != null) {
            bitmap = oVar.v0[0].getWebView().getFavicon();
        }
        yx0Var.F = bitmap;
        m mVar4 = yx0Var.c;
        if (mVar4 != null) {
            yx0Var.g = mVar4.getWidth();
            yx0Var.h = yx0Var.c.getHeight();
        }
        yx0Var.i = x();
        yx0Var.D = xrb.I.o();
        return yx0Var;
    }

    @Override
    public final fy0 mo24d() {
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
            min = Math.min(this.x, 1.0f - this.y) * (1.0f - this.J);
        }
        int v = v();
        wt wtVar = this.L.i0;
        if (wtVar != null) {
            v = fn2.f(wtVar.b0, v, wtVar.y);
        }
        return fn2.f(min, i, v);
    }

    @Override
    public final boolean f() {
        float min;
        int f;
        float f2 = 0.0f;
        if (this.n) {
            min = 0.0f;
        } else {
            min = (1.0f - this.J) * Math.min(this.x, 1.0f - this.y);
        }
        if (this.G && min > 0.25f) {
            if (!qia.s0) {
                f = xrb.w0(null, xrb.Gl, false);
            } else {
                o oVar = this.L;
                if (oVar.v0[0].getVisibility() == 0) {
                    f2 = 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth());
                }
                f = fn2.f(1.0f - f2, oVar.v0[0].getActionBarColor(), oVar.v0[1].getActionBarColor());
            }
            if (hl.B(f) >= 0.721f) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean h() {
        return this.f;
    }

    @Override
    public final boolean i() {
        if (this.H && this.y <= 0.0f && this.x >= 1.0f && this.J <= 0.0f && !this.n && !this.h) {
            return true;
        }
        return false;
    }

    @Override
    public final defpackage.e31 j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sw.j():e31");
    }

    @Override
    public final boolean k(tx0 tx0Var) {
        this.e = tx0Var;
        if (tx0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        ofFloat.addUpdateListener(new pw(this, (byte) 0));
        return ofFloat;
    }

    public final void m(boolean z, c1 c1Var) {
        float f;
        ValueAnimator valueAnimator = this.F;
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
        this.F = ofFloat;
        ofFloat.addUpdateListener(new pw(this, (byte) 2));
        this.F.addListener(new qw(this, z, c1Var, (byte) 0));
        this.F.setInterpolator(v43.h);
        this.F.setDuration(250L);
        this.F.start();
    }

    @Override
    public final void n(Runnable runnable) {
        this.w = (c98) runnable;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, 1.0f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new pw(this, (byte) 1));
        this.E.addListener(new h0(this, (byte) 13));
        this.E.setInterpolator(v43.h);
        this.E.setDuration(320L);
        this.E.start();
    }

    @Override
    public final void p() {
        o oVar = this.L;
        if (oVar.p0) {
            hl.u1(this.c);
            return;
        }
        wt wtVar = oVar.i0;
        if (wtVar.U) {
            wtVar.h(false);
        } else if (wtVar.a0) {
            wtVar.k(false);
        } else {
            if (oVar.G()) {
                m mVar = oVar.v0[0];
                if (mVar.s) {
                    if (mVar.e() && mVar.getWebView() != null) {
                        mVar.getWebView().goBack();
                        return;
                    }
                    return;
                }
            }
            if (oVar.e0.size() > 1) {
                oVar.D();
            } else {
                a(false);
            }
        }
    }

    public final void q(e eVar) {
        cv1 cv1Var;
        pr1 pr1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof cv1) && (pr1Var = (cv1Var = (cv1) eVar).a0) != null) {
            pr1Var.U();
            cv1Var.a0.O0(true, false, true);
        }
        tx0 tx0Var = this.e;
        if (tx0Var != null) {
            if (!tx0Var.e) {
                tx0Var.e = true;
                try {
                    tx0Var.show();
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        } else {
            rw rwVar = this.c;
            hl.C2(rwVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(rwVar);
            }
        }
        o oVar = this.L;
        m mVar = oVar.v0[0];
        if (mVar != null && mVar.G) {
            if (mVar.getWebView() != null) {
                mVar.getWebView().onResume();
            }
            mVar.G = false;
        }
        m mVar2 = oVar.v0[1];
        if (mVar2 != null && mVar2.G) {
            if (mVar2.getWebView() != null) {
                mVar2.getWebView().onResume();
            }
            mVar2.G = false;
        }
        o.d1.add(oVar);
    }

    public final void r() {
        if (this.s != i()) {
            this.s = i();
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
            rw rwVar = this.c;
            if (rwVar.getParent() instanceof View) {
                ((View) rwVar.getParent()).invalidate();
            }
        }
    }

    @Override
    public final void release() {
        this.r = true;
        o oVar = this.L;
        m[] mVarArr = oVar.v0;
        m mVar = mVarArr[0];
        if (mVar != null && mVar.h) {
            iw iwVar = mVar.e;
            iwVar.setSwipeOffsetY((-iwVar.f) + iwVar.e);
            mVarArr = oVar.v0;
            mVarArr[0].h = false;
        }
        m mVar2 = mVarArr[0];
        if (mVar2 != null && !mVar2.G) {
            if (mVar2.getWebView() != null) {
                mVar2.getWebView().onPause();
            }
            mVar2.G = true;
        }
        m mVar3 = oVar.v0[1];
        if (mVar3 != null && !mVar3.G) {
            if (mVar3.getWebView() != null) {
                mVar3.getWebView().onPause();
            }
            mVar3.G = true;
        }
        tx0 tx0Var = this.e;
        if (tx0Var != null) {
            tx0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            hl.C2(this.c);
        }
        c98 c98Var = this.w;
        if (c98Var != null) {
            c98Var.run();
            this.w = null;
        }
        o.d1.remove(oVar);
    }

    @Override
    public final boolean s() {
        rw rwVar;
        if (!this.h && !this.r && this.x > 0.5f && (rwVar = this.c) != null && rwVar.isAttachedToWindow()) {
            if (hl.V1(Utilities.l(rwVar.q0.c), rwVar.x0.x() - hl.M(20.0f), 0) < rwVar.getHeight() && this.J < 1.0f) {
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
        tx0 tx0Var = this.e;
        rw rwVar = this.c;
        if (tx0Var != null) {
            view = tx0Var.b;
        } else {
            view = rwVar;
        }
        hl.n3(view, f());
        tx0 tx0Var2 = this.e;
        boolean z = false;
        if (tx0Var2 != null) {
            int e = tx0Var2.a.e(xrb.w0(null, xrb.a7, false));
            tx0Var2.d.setColor(e);
            tx0Var2.c.invalidate();
            hl.p3(tx0Var2, e, true, null);
            if (hl.B(e) >= 0.721f) {
                z = true;
            }
            hl.j3(tx0Var2, z);
            LaunchActivity.H1.H(true, true, true);
            return;
        }
        LaunchActivity.H1.H(true, true, true);
        if (hl.B(e(xrb.w0(null, xrb.a7, false))) >= 0.721f) {
            z = true;
        }
        hl.k3(rwVar, z);
    }

    public final int v() {
        float translationX;
        if (!qia.s0) {
            return xrb.w0(null, xrb.Jl, false);
        }
        o oVar = this.L;
        if (oVar.v0[0].getVisibility() != 0) {
            translationX = 0.0f;
        } else {
            translationX = 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth());
        }
        return fn2.f(1.0f - translationX, oVar.v0[0].getBackgroundColor(), oVar.v0[1].getBackgroundColor());
    }

    public final int w() {
        int height;
        int M = hl.M(16.0f);
        View view = this.d;
        if (view == null) {
            height = hl.q.y;
        } else {
            height = view.getHeight();
        }
        return jl9.f(20.0f, x(), M + height);
    }

    public final int x() {
        float f;
        o oVar = this.L;
        int i = 0;
        m mVar = oVar.v0[0];
        if (mVar != null && mVar.getVisibility() == 0) {
            f = 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth());
        } else {
            f = 0.0f;
        }
        float f2 = 1.0f - f;
        m mVar2 = oVar.v0[0];
        if (mVar2 != null && mVar2.getVisibility() == 0) {
            i = (int) (oVar.v0[0].getAlpha() * oVar.v0[0].getListTop() * f);
        }
        m mVar3 = oVar.v0[1];
        if (mVar3 != null && mVar3.getVisibility() == 0) {
            return i + ((int) (oVar.v0[1].getAlpha() * oVar.v0[1].getListTop() * f2));
        }
        return i;
    }

    @Override
    public final boolean y() {
        return this.c.isAttachedToWindow();
    }

    public final void z() {
        o oVar = this.L;
        oVar.v0[0].setLastVisible(this.K);
        oVar.v0[1].setLastVisible(false);
    }

    @Override
    public final View d() {
        return this.c;
    }

    @Override
    public final void g(int i) {
    }
}
