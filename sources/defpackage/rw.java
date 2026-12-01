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
public final class rw implements kg0, py0 {
    public ValueAnimator E;
    public ValueAnimator F;
    public boolean G;
    public boolean H;
    public boolean I;
    public float J;
    public boolean K;
    public final o L;
    public final on a = new on((int[]) null);
    public e b;
    public final qw c;
    public View d;
    public ey0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public ca8 w;
    public float x;
    public float y;

    public rw(o oVar, e eVar) {
        this.L = oVar;
        this.b = eVar;
        eVar.getResourceProvider();
        qw qwVar = new qw(this, eVar.getContext());
        this.c = qwVar;
        new s06(qwVar, true, new wf2(this, (byte) 4));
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
    public final jy0 c() {
        int w0;
        int w02;
        float progress;
        jy0 jy0Var = new jy0();
        o oVar = this.L;
        jy0Var.E = oVar.i0.getTitle();
        jy0Var.J = oVar;
        m mVar = oVar.v0[0];
        Bitmap bitmap = null;
        if (mVar != null && sja.s0) {
            w0 = mVar.getActionBarColor();
        } else {
            w0 = zsb.w0(null, zsb.Gl, false);
        }
        jy0Var.q = w0;
        m mVar2 = oVar.v0[0];
        if (mVar2 != null && sja.s0) {
            w02 = mVar2.getBackgroundColor();
        } else {
            w02 = zsb.w0(null, zsb.Gl, false);
        }
        jy0Var.r = w02;
        jy0Var.n = true;
        if (!this.G) {
            progress = 0.0f;
        } else {
            progress = oVar.v0[0].getProgress();
        }
        jy0Var.I = progress;
        m mVar3 = oVar.v0[0];
        jy0Var.c = mVar3;
        if (mVar3 != null && mVar3.getWebView() != null) {
            bitmap = oVar.v0[0].getWebView().getFavicon();
        }
        jy0Var.F = bitmap;
        m mVar4 = jy0Var.c;
        if (mVar4 != null) {
            jy0Var.g = mVar4.getWidth();
            jy0Var.h = jy0Var.c.getHeight();
        }
        jy0Var.i = y();
        jy0Var.D = zsb.I.o();
        return jy0Var;
    }

    @Override
    public final qy0 mo24d() {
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
        vt vtVar = this.L.i0;
        if (vtVar != null) {
            v = yn2.f(vtVar.b0, v, vtVar.y);
        }
        return yn2.f(min, i, v);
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
            if (!sja.s0) {
                f = zsb.w0(null, zsb.Gl, false);
            } else {
                o oVar = this.L;
                if (oVar.v0[0].getVisibility() == 0) {
                    f2 = 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth());
                }
                f = yn2.f(1.0f - f2, oVar.v0[0].getActionBarColor(), oVar.v0[1].getActionBarColor());
            }
            if (gl.B(f) >= 0.721f) {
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
    public final defpackage.p31 j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rw.j():p31");
    }

    @Override
    public final boolean k(ey0 ey0Var) {
        this.e = ey0Var;
        if (ey0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        ofFloat.addUpdateListener(new ow(this, (byte) 0));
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
        ofFloat.addUpdateListener(new ow(this, (byte) 2));
        this.F.addListener(new pw(this, z, c1Var, (byte) 0));
        this.F.setInterpolator(q53.h);
        this.F.setDuration(250L);
        this.F.start();
    }

    @Override
    public final void n(Runnable runnable) {
        this.w = (ca8) runnable;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, 1.0f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new ow(this, (byte) 1));
        this.E.addListener(new h0(this, (byte) 13));
        this.E.setInterpolator(q53.h);
        this.E.setDuration(320L);
        this.E.start();
    }

    @Override
    public final void p() {
        o oVar = this.L;
        if (oVar.p0) {
            gl.u1(this.c);
            return;
        }
        vt vtVar = oVar.i0;
        if (vtVar.U) {
            vtVar.h(false);
        } else if (vtVar.a0) {
            vtVar.k(false);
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
        ov1 ov1Var;
        as1 as1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof ov1) && (as1Var = (ov1Var = (ov1) eVar).a0) != null) {
            as1Var.V();
            ov1Var.a0.O0(true, false, true);
        }
        ey0 ey0Var = this.e;
        if (ey0Var != null) {
            if (!ey0Var.e) {
                ey0Var.e = true;
                try {
                    ey0Var.show();
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
        } else {
            qw qwVar = this.c;
            gl.C2(qwVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(qwVar);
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
            qw qwVar = this.c;
            if (qwVar.getParent() instanceof View) {
                ((View) qwVar.getParent()).invalidate();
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
            hw hwVar = mVar.e;
            hwVar.setSwipeOffsetY((-hwVar.f) + hwVar.e);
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
        ey0 ey0Var = this.e;
        if (ey0Var != null) {
            ey0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            gl.C2(this.c);
        }
        ca8 ca8Var = this.w;
        if (ca8Var != null) {
            ca8Var.run();
            this.w = null;
        }
        o.d1.remove(oVar);
    }

    @Override
    public final boolean s() {
        qw qwVar;
        if (!this.h && !this.r && this.x > 0.5f && (qwVar = this.c) != null && qwVar.isAttachedToWindow()) {
            if (gl.V1(Utilities.l(qwVar.q0.c), qwVar.x0.y() - gl.M(20.0f), 0) < qwVar.getHeight() && this.J < 1.0f) {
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
        ey0 ey0Var = this.e;
        qw qwVar = this.c;
        if (ey0Var != null) {
            view = ey0Var.b;
        } else {
            view = qwVar;
        }
        gl.n3(view, f());
        ey0 ey0Var2 = this.e;
        boolean z = false;
        if (ey0Var2 != null) {
            int e = ey0Var2.a.e(zsb.w0(null, zsb.a7, false));
            ey0Var2.d.setColor(e);
            ey0Var2.c.invalidate();
            gl.p3(ey0Var2, e, true, null);
            if (gl.B(e) >= 0.721f) {
                z = true;
            }
            gl.j3(ey0Var2, z);
            LaunchActivity.H1.H(true, true, true);
            return;
        }
        LaunchActivity.H1.H(true, true, true);
        if (gl.B(e(zsb.w0(null, zsb.a7, false))) >= 0.721f) {
            z = true;
        }
        gl.k3(qwVar, z);
    }

    public final int v() {
        float translationX;
        if (!sja.s0) {
            return zsb.w0(null, zsb.Jl, false);
        }
        o oVar = this.L;
        if (oVar.v0[0].getVisibility() != 0) {
            translationX = 0.0f;
        } else {
            translationX = 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth());
        }
        return yn2.f(1.0f - translationX, oVar.v0[0].getBackgroundColor(), oVar.v0[1].getBackgroundColor());
    }

    public final int w() {
        int height;
        int M = gl.M(16.0f);
        View view = this.d;
        if (view == null) {
            height = gl.q.y;
        } else {
            height = view.getHeight();
        }
        return jm9.f(20.0f, y(), M + height);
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
