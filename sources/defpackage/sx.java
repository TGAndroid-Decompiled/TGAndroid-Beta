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
public final class sx implements bh0, dz0 {
    public ValueAnimator E;
    public ValueAnimator F;
    public boolean G;
    public boolean H;
    public boolean I;
    public float J;
    public boolean K;
    public final o L;
    public final qo a = new qo((int[]) null);
    public e b;
    public final rx c;
    public View d;
    public sy0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public g88 w;
    public float x;
    public float y;

    public sx(o oVar, e eVar) {
        this.L = oVar;
        this.b = eVar;
        eVar.getResourceProvider();
        rx rxVar = new rx(this, eVar.getContext());
        this.c = rxVar;
        new nz5(rxVar, true, new zf2(this, (byte) 4));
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
            m(true, new c1(this, (byte) 26));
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
    public final xy0 c() {
        int w0;
        int w02;
        float progress;
        xy0 xy0Var = new xy0();
        o oVar = this.L;
        xy0Var.E = oVar.i0.getTitle();
        xy0Var.J = oVar;
        m mVar = oVar.v0[0];
        Bitmap bitmap = null;
        if (mVar != null && rha.s0) {
            w0 = mVar.getActionBarColor();
        } else {
            w0 = brb.w0(null, brb.Gl, false);
        }
        xy0Var.q = w0;
        m mVar2 = oVar.v0[0];
        if (mVar2 != null && rha.s0) {
            w02 = mVar2.getBackgroundColor();
        } else {
            w02 = brb.w0(null, brb.Gl, false);
        }
        xy0Var.r = w02;
        xy0Var.n = true;
        if (!this.G) {
            progress = 0.0f;
        } else {
            progress = oVar.v0[0].getProgress();
        }
        xy0Var.I = progress;
        m mVar3 = oVar.v0[0];
        xy0Var.c = mVar3;
        if (mVar3 != null && mVar3.getWebView() != null) {
            bitmap = oVar.v0[0].getWebView().getFavicon();
        }
        xy0Var.F = bitmap;
        m mVar4 = xy0Var.c;
        if (mVar4 != null) {
            xy0Var.g = mVar4.getWidth();
            xy0Var.h = xy0Var.c.getHeight();
        }
        xy0Var.i = x();
        xy0Var.D = brb.I.o();
        return xy0Var;
    }

    @Override
    public final ez0 mo21d() {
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
        wu wuVar = this.L.i0;
        if (wuVar != null) {
            v = co2.f(wuVar.b0, v, wuVar.y);
        }
        return co2.f(min, i, v);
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
            if (!rha.s0) {
                f = brb.w0(null, brb.Gl, false);
            } else {
                o oVar = this.L;
                if (oVar.v0[0].getVisibility() == 0) {
                    f2 = 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth());
                }
                f = co2.f(1.0f - f2, oVar.v0[0].getActionBarColor(), oVar.v0[1].getActionBarColor());
            }
            if (hm.B(f) >= 0.721f) {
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
    public final defpackage.d41 j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sx.j():d41");
    }

    @Override
    public final boolean k(sy0 sy0Var) {
        this.e = sy0Var;
        if (sy0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        ofFloat.addUpdateListener(new px(this, (byte) 0));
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
        ofFloat.addUpdateListener(new px(this, (byte) 2));
        this.F.addListener(new qx(this, z, c1Var, (byte) 0));
        this.F.setInterpolator(r53.h);
        this.F.setDuration(250L);
        this.F.start();
    }

    @Override
    public final void n(Runnable runnable) {
        this.w = (g88) runnable;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, 1.0f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new px(this, (byte) 1));
        this.E.addListener(new h0(this, (byte) 15));
        this.E.setInterpolator(r53.h);
        this.E.setDuration(320L);
        this.E.start();
    }

    @Override
    public final void p() {
        o oVar = this.L;
        if (oVar.p0) {
            hm.t1(this.c);
            return;
        }
        wu wuVar = oVar.i0;
        if (wuVar.U) {
            wuVar.h(false);
        } else if (wuVar.a0) {
            wuVar.k(false);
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
        zv1 zv1Var;
        ns1 ns1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof zv1) && (ns1Var = (zv1Var = (zv1) eVar).a0) != null) {
            ns1Var.U();
            zv1Var.a0.O0(true, false, true);
        }
        sy0 sy0Var = this.e;
        if (sy0Var != null) {
            if (!sy0Var.e) {
                sy0Var.e = true;
                try {
                    sy0Var.show();
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        } else {
            rx rxVar = this.c;
            hm.B2(rxVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(rxVar);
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
            rx rxVar = this.c;
            if (rxVar.getParent() instanceof View) {
                ((View) rxVar.getParent()).invalidate();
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
            ix ixVar = mVar.e;
            ixVar.setSwipeOffsetY((-ixVar.f) + ixVar.e);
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
        sy0 sy0Var = this.e;
        if (sy0Var != null) {
            sy0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            hm.B2(this.c);
        }
        g88 g88Var = this.w;
        if (g88Var != null) {
            g88Var.run();
            this.w = null;
        }
        o.d1.remove(oVar);
    }

    @Override
    public final boolean s() {
        rx rxVar;
        if (!this.h && !this.r && this.x > 0.5f && (rxVar = this.c) != null && rxVar.isAttachedToWindow()) {
            if (hm.U1(Utilities.l(rxVar.q0.c), rxVar.x0.x() - hm.L(20.0f), 0) < rxVar.getHeight() && this.J < 1.0f) {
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
        sy0 sy0Var = this.e;
        rx rxVar = this.c;
        if (sy0Var != null) {
            view = sy0Var.b;
        } else {
            view = rxVar;
        }
        hm.m3(view, f());
        sy0 sy0Var2 = this.e;
        boolean z = false;
        if (sy0Var2 != null) {
            int e = sy0Var2.a.e(brb.w0(null, brb.a7, false));
            sy0Var2.d.setColor(e);
            sy0Var2.c.invalidate();
            hm.o3(sy0Var2, e, true, null);
            if (hm.B(e) >= 0.721f) {
                z = true;
            }
            hm.i3(sy0Var2, z);
            LaunchActivity.H1.H(true, true, true);
            return;
        }
        LaunchActivity.H1.H(true, true, true);
        if (hm.B(e(brb.w0(null, brb.a7, false))) >= 0.721f) {
            z = true;
        }
        hm.j3(rxVar, z);
    }

    public final int v() {
        float translationX;
        if (!rha.s0) {
            return brb.w0(null, brb.Jl, false);
        }
        o oVar = this.L;
        if (oVar.v0[0].getVisibility() != 0) {
            translationX = 0.0f;
        } else {
            translationX = 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth());
        }
        return co2.f(1.0f - translationX, oVar.v0[0].getBackgroundColor(), oVar.v0[1].getBackgroundColor());
    }

    public final int w() {
        int height;
        int L = hm.L(16.0f);
        View view = this.d;
        if (view == null) {
            height = hm.q.y;
        } else {
            height = view.getHeight();
        }
        return mk9.f(20.0f, x(), L + height);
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
