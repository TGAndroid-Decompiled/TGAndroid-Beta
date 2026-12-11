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
public final class ox implements jh0, mz0 {
    public ValueAnimator E;
    public ValueAnimator F;
    public boolean G;
    public boolean H;
    public boolean I;
    public float J;
    public boolean K;
    public final o L;
    public final po a = new po((int[]) null);
    public e b;
    public final nx c;
    public View d;
    public bz0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public id8 w;
    public float x;
    public float y;

    public ox(o oVar, e eVar) {
        this.L = oVar;
        this.b = eVar;
        eVar.getResourceProvider();
        nx nxVar = new nx(this, eVar.getContext());
        this.c = nxVar;
        new f36(nxVar, true, new rg2(this, (byte) 4));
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
            LaunchActivity.I1.x0.b(this);
        } else {
            m(true, new c1(this, (byte) 25));
        }
        s();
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
    public final gz0 c() {
        int x0;
        int x02;
        float progress;
        gz0 gz0Var = new gz0();
        o oVar = this.L;
        gz0Var.E = oVar.i0.getTitle();
        gz0Var.J = oVar;
        m mVar = oVar.v0[0];
        Bitmap bitmap = null;
        if (mVar != null && uma.r0) {
            x0 = mVar.getActionBarColor();
        } else {
            x0 = jwb.x0(null, jwb.El, false);
        }
        gz0Var.q = x0;
        m mVar2 = oVar.v0[0];
        if (mVar2 != null && uma.r0) {
            x02 = mVar2.getBackgroundColor();
        } else {
            x02 = jwb.x0(null, jwb.El, false);
        }
        gz0Var.r = x02;
        gz0Var.n = true;
        if (!this.G) {
            progress = 0.0f;
        } else {
            progress = oVar.v0[0].getProgress();
        }
        gz0Var.I = progress;
        m mVar3 = oVar.v0[0];
        gz0Var.c = mVar3;
        if (mVar3 != null && mVar3.getWebView() != null) {
            bitmap = oVar.v0[0].getWebView().getFavicon();
        }
        gz0Var.F = bitmap;
        m mVar4 = gz0Var.c;
        if (mVar4 != null) {
            gz0Var.g = mVar4.getWidth();
            gz0Var.h = gz0Var.c.getHeight();
        }
        gz0Var.i = y();
        gz0Var.D = jwb.I.o();
        return gz0Var;
    }

    @Override
    public final nz0 mo21d() {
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
        su suVar = this.L.i0;
        if (suVar != null) {
            v = vo2.f(suVar.b0, v, suVar.y);
        }
        return vo2.f(min, i, v);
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
            if (!uma.r0) {
                f = jwb.x0(null, jwb.El, false);
            } else {
                o oVar = this.L;
                if (oVar.v0[0].getVisibility() == 0) {
                    f2 = 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth());
                }
                f = vo2.f(1.0f - f2, oVar.v0[0].getActionBarColor(), oVar.v0[1].getActionBarColor());
            }
            if (am.B(f) >= 0.721f) {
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
    public final defpackage.m41 j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ox.j():m41");
    }

    @Override
    public final boolean k(bz0 bz0Var) {
        this.e = bz0Var;
        if (bz0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        ofFloat.addUpdateListener(new lx(this, (byte) 0));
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
        ofFloat.addUpdateListener(new lx(this, (byte) 2));
        this.F.addListener(new mx(this, z, c1Var, (byte) 0));
        this.F.setInterpolator(r63.h);
        this.F.setDuration(250L);
        this.F.start();
    }

    @Override
    public final void n(Runnable runnable) {
        this.w = (id8) runnable;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, 1.0f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new lx(this, (byte) 1));
        this.E.addListener(new h0(this, (byte) 13));
        this.E.setInterpolator(r63.h);
        this.E.setDuration(320L);
        this.E.start();
    }

    @Override
    public final void p() {
        o oVar = this.L;
        if (oVar.p0) {
            am.w1(this.c);
            return;
        }
        su suVar = oVar.i0;
        if (suVar.U) {
            suVar.h(false);
        } else if (suVar.a0) {
            suVar.k(false);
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
        hw1 hw1Var;
        ws1 ws1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof hw1) && (ws1Var = (hw1Var = (hw1) eVar).a0) != null) {
            ws1Var.V();
            hw1Var.a0.N0(true, false, true);
        }
        bz0 bz0Var = this.e;
        if (bz0Var != null) {
            if (!bz0Var.e) {
                bz0Var.e = true;
                try {
                    bz0Var.show();
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
        } else {
            nx nxVar = this.c;
            am.E2(nxVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(nxVar);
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
            nx nxVar = this.c;
            if (nxVar.getParent() instanceof View) {
                ((View) nxVar.getParent()).invalidate();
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
            ex exVar = mVar.e;
            exVar.setSwipeOffsetY((-exVar.f) + exVar.e);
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
        bz0 bz0Var = this.e;
        if (bz0Var != null) {
            bz0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            am.E2(this.c);
        }
        id8 id8Var = this.w;
        if (id8Var != null) {
            id8Var.run();
            this.w = null;
        }
        o.d1.remove(oVar);
    }

    public final void s() {
        View view;
        bz0 bz0Var = this.e;
        nx nxVar = this.c;
        if (bz0Var != null) {
            view = bz0Var.b;
        } else {
            view = nxVar;
        }
        am.p3(view, f());
        bz0 bz0Var2 = this.e;
        boolean z = false;
        if (bz0Var2 != null) {
            int e = bz0Var2.a.e(jwb.x0(null, jwb.a7, false));
            bz0Var2.d.setColor(e);
            bz0Var2.c.invalidate();
            am.r3(bz0Var2, e, true, null);
            if (am.B(e) >= 0.721f) {
                z = true;
            }
            am.l3(bz0Var2, z);
            LaunchActivity.I1.H(true, true, true);
            return;
        }
        LaunchActivity.I1.H(true, true, true);
        if (am.B(e(jwb.x0(null, jwb.a7, false))) >= 0.721f) {
            z = true;
        }
        am.m3(nxVar, z);
    }

    @Override
    public final boolean t() {
        nx nxVar;
        if (!this.h && !this.r && this.x > 0.5f && (nxVar = this.c) != null && nxVar.isAttachedToWindow()) {
            if (am.X1(Utilities.l(nxVar.a0.c), nxVar.h0.y() - am.M(20.0f), 0) < nxVar.getHeight() && this.J < 1.0f) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean u(Dialog dialog) {
        return false;
    }

    public final int v() {
        float translationX;
        if (!uma.r0) {
            return jwb.x0(null, jwb.Hl, false);
        }
        o oVar = this.L;
        if (oVar.v0[0].getVisibility() != 0) {
            translationX = 0.0f;
        } else {
            translationX = 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth());
        }
        return vo2.f(1.0f - translationX, oVar.v0[0].getBackgroundColor(), oVar.v0[1].getBackgroundColor());
    }

    public final int w() {
        int height;
        int M = am.M(16.0f);
        View view = this.d;
        if (view == null) {
            height = am.q.y;
        } else {
            height = view.getHeight();
        }
        return gp9.f(20.0f, y(), M + height);
    }

    @Override
    public final boolean x() {
        return this.c.isAttachedToWindow();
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
