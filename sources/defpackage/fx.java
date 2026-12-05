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
public final class fx implements yg0, cz0 {
    public ValueAnimator E;
    public ValueAnimator F;
    public boolean G;
    public boolean H;
    public boolean I;
    public float J;
    public boolean K;
    public final o L;
    public final co a = new co((int[]) null);
    public e b;
    public final ex c;
    public View d;
    public ry0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public gc8 w;
    public float x;
    public float y;

    public fx(o oVar, e eVar) {
        this.L = oVar;
        this.b = eVar;
        eVar.getResourceProvider();
        ex exVar = new ex(this, eVar.getContext());
        this.c = exVar;
        new x16(exVar, true, new jg2(this, (byte) 4));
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
    public final wy0 c() {
        int w0;
        int w02;
        float progress;
        wy0 wy0Var = new wy0();
        o oVar = this.L;
        wy0Var.E = oVar.i0.getTitle();
        wy0Var.J = oVar;
        m mVar = oVar.v0[0];
        Bitmap bitmap = null;
        if (mVar != null && tla.r0) {
            w0 = mVar.getActionBarColor();
        } else {
            w0 = lvb.w0(null, lvb.Gl, false);
        }
        wy0Var.q = w0;
        m mVar2 = oVar.v0[0];
        if (mVar2 != null && tla.r0) {
            w02 = mVar2.getBackgroundColor();
        } else {
            w02 = lvb.w0(null, lvb.Gl, false);
        }
        wy0Var.r = w02;
        wy0Var.n = true;
        if (!this.G) {
            progress = 0.0f;
        } else {
            progress = oVar.v0[0].getProgress();
        }
        wy0Var.I = progress;
        m mVar3 = oVar.v0[0];
        wy0Var.c = mVar3;
        if (mVar3 != null && mVar3.getWebView() != null) {
            bitmap = oVar.v0[0].getWebView().getFavicon();
        }
        wy0Var.F = bitmap;
        m mVar4 = wy0Var.c;
        if (mVar4 != null) {
            wy0Var.g = mVar4.getWidth();
            wy0Var.h = wy0Var.c.getHeight();
        }
        wy0Var.i = y();
        wy0Var.D = lvb.I.o();
        return wy0Var;
    }

    @Override
    public final dz0 mo10d() {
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
        ju juVar = this.L.i0;
        if (juVar != null) {
            v = mo2.f(juVar.b0, v, juVar.y);
        }
        return mo2.f(min, i, v);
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
            if (!tla.r0) {
                f = lvb.w0(null, lvb.Gl, false);
            } else {
                o oVar = this.L;
                if (oVar.v0[0].getVisibility() == 0) {
                    f2 = 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth());
                }
                f = mo2.f(1.0f - f2, oVar.v0[0].getActionBarColor(), oVar.v0[1].getActionBarColor());
            }
            if (pl.B(f) >= 0.721f) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean h() {
        if (this.H && this.y <= 0.0f && this.x >= 1.0f && this.J <= 0.0f && !this.n && !this.h) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean i() {
        return this.f;
    }

    @Override
    public final defpackage.c41 j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fx.j():c41");
    }

    @Override
    public final boolean k(ry0 ry0Var) {
        this.e = ry0Var;
        if (ry0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        ofFloat.addUpdateListener(new cx(this, (byte) 0));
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
        ofFloat.addUpdateListener(new cx(this, (byte) 2));
        this.F.addListener(new dx(this, z, c1Var, (byte) 0));
        this.F.setInterpolator(j63.h);
        this.F.setDuration(250L);
        this.F.start();
    }

    @Override
    public final void n(Runnable runnable) {
        this.w = (gc8) runnable;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, 1.0f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new cx(this, (byte) 1));
        this.E.addListener(new h0(this, (byte) 13));
        this.E.setInterpolator(j63.h);
        this.E.setDuration(320L);
        this.E.start();
    }

    @Override
    public final void p() {
        o oVar = this.L;
        if (oVar.p0) {
            pl.v1(this.c);
            return;
        }
        ju juVar = oVar.i0;
        if (juVar.U) {
            juVar.h(false);
        } else if (juVar.a0) {
            juVar.k(false);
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
        bw1 bw1Var;
        ns1 ns1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof bw1) && (ns1Var = (bw1Var = (bw1) eVar).a0) != null) {
            ns1Var.V();
            bw1Var.a0.N0(true, false, true);
        }
        ry0 ry0Var = this.e;
        if (ry0Var != null) {
            if (!ry0Var.e) {
                ry0Var.e = true;
                try {
                    ry0Var.show();
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            }
        } else {
            ex exVar = this.c;
            pl.D2(exVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(exVar);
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
            ex exVar = this.c;
            if (exVar.getParent() instanceof View) {
                ((View) exVar.getParent()).invalidate();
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
            vw vwVar = mVar.e;
            vwVar.setSwipeOffsetY((-vwVar.f) + vwVar.e);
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
        ry0 ry0Var = this.e;
        if (ry0Var != null) {
            ry0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            pl.D2(this.c);
        }
        gc8 gc8Var = this.w;
        if (gc8Var != null) {
            gc8Var.run();
            this.w = null;
        }
        o.d1.remove(oVar);
    }

    @Override
    public final boolean s() {
        ex exVar;
        if (!this.h && !this.r && this.x > 0.5f && (exVar = this.c) != null && exVar.isAttachedToWindow()) {
            if (pl.W1(Utilities.l(exVar.u0.c), exVar.B0.y() - pl.M(20.0f), 0) < exVar.getHeight() && this.J < 1.0f) {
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
        ry0 ry0Var = this.e;
        ex exVar = this.c;
        if (ry0Var != null) {
            view = ry0Var.b;
        } else {
            view = exVar;
        }
        pl.o3(view, f());
        ry0 ry0Var2 = this.e;
        boolean z = false;
        if (ry0Var2 != null) {
            int e = ry0Var2.a.e(lvb.w0(null, lvb.a7, false));
            ry0Var2.d.setColor(e);
            ry0Var2.c.invalidate();
            pl.q3(ry0Var2, e, true, null);
            if (pl.B(e) >= 0.721f) {
                z = true;
            }
            pl.k3(ry0Var2, z);
            LaunchActivity.H1.H(true, true, true);
            return;
        }
        LaunchActivity.H1.H(true, true, true);
        if (pl.B(e(lvb.w0(null, lvb.a7, false))) >= 0.721f) {
            z = true;
        }
        pl.l3(exVar, z);
    }

    public final int v() {
        float translationX;
        if (!tla.r0) {
            return lvb.w0(null, lvb.Jl, false);
        }
        o oVar = this.L;
        if (oVar.v0[0].getVisibility() != 0) {
            translationX = 0.0f;
        } else {
            translationX = 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth());
        }
        return mo2.f(1.0f - translationX, oVar.v0[0].getBackgroundColor(), oVar.v0[1].getBackgroundColor());
    }

    @Override
    public final boolean w() {
        return this.c.isAttachedToWindow();
    }

    public final int x() {
        int height;
        int M = pl.M(16.0f);
        View view = this.d;
        if (view == null) {
            height = pl.q.y;
        } else {
            height = view.getHeight();
        }
        return io9.f(20.0f, y(), M + height);
    }

    public final int y() {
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
