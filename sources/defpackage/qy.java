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
public final class qy implements si0, u01 {
    public ValueAnimator H;
    public ValueAnimator I;
    public boolean J;
    public boolean K;
    public boolean L;
    public float M;
    public boolean N;
    public final o O;
    public final pp a = new pp((int[]) null);
    public e b;
    public final py c;
    public View d;
    public i01 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public pm8 w;
    public float x;
    public float y;

    public qy(o oVar, e eVar) {
        this.O = oVar;
        this.b = eVar;
        eVar.getResourceProvider();
        py pyVar = new py(this, eVar.getContext());
        this.c = pyVar;
        new ka6(pyVar, true, new yi2(this, (byte) 3));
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
        o oVar = this.O;
        oVar.y0[0].setLastVisible(z);
        oVar.y0[1].setLastVisible(false);
    }

    @Override
    public final o01 c() {
        int v0;
        int v02;
        float progress;
        o01 o01Var = new o01();
        o oVar = this.O;
        o01Var.E = oVar.l0.getTitle();
        o01Var.J = oVar;
        m mVar = oVar.y0[0];
        Bitmap bitmap = null;
        if (mVar != null && pxa.q0) {
            v0 = mVar.getActionBarColor();
        } else {
            v0 = ord.v0(null, ord.yl, false);
        }
        o01Var.q = v0;
        m mVar2 = oVar.y0[0];
        if (mVar2 != null && pxa.q0) {
            v02 = mVar2.getBackgroundColor();
        } else {
            v02 = ord.v0(null, ord.yl, false);
        }
        o01Var.r = v02;
        o01Var.n = true;
        if (!this.J) {
            progress = 0.0f;
        } else {
            progress = oVar.y0[0].getProgress();
        }
        o01Var.I = progress;
        m mVar3 = oVar.y0[0];
        o01Var.c = mVar3;
        if (mVar3 != null && mVar3.getWebView() != null) {
            bitmap = oVar.y0[0].getWebView().getFavicon();
        }
        o01Var.F = bitmap;
        m mVar4 = o01Var.c;
        if (mVar4 != null) {
            o01Var.g = mVar4.getWidth();
            o01Var.h = o01Var.c.getHeight();
        }
        o01Var.i = y();
        o01Var.D = ord.I.o();
        return o01Var;
    }

    @Override
    public final v01 mo22d() {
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
        tv tvVar = this.O.l0;
        if (tvVar != null) {
            v = gr2.f(tvVar.e0, v, tvVar.y);
        }
        return gr2.f(min, i, v);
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
            if (!pxa.q0) {
                f = ord.v0(null, ord.yl, false);
            } else {
                o oVar = this.O;
                if (oVar.y0[0].getVisibility() == 0) {
                    f2 = 1.0f - (oVar.y0[0].getTranslationX() / oVar.y0[0].getWidth());
                }
                f = gr2.f(1.0f - f2, oVar.y0[0].getActionBarColor(), oVar.y0[1].getActionBarColor());
            }
            if (an.B(f) >= 0.721f) {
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
    public final boolean i() {
        return this.f;
    }

    @Override
    public final defpackage.x51 j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy.j():x51");
    }

    @Override
    public final boolean k(i01 i01Var) {
        this.e = i01Var;
        if (i01Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        ofFloat.addUpdateListener(new ny(this, (byte) 0));
        return ofFloat;
    }

    @Override
    public final void m(Runnable runnable) {
        this.w = (pm8) runnable;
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
        ofFloat.addUpdateListener(new ny(this, (byte) 2));
        this.I.addListener(new oy(this, z, b1Var, (byte) 0));
        this.I.setInterpolator(d93.h);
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
        ofFloat.addUpdateListener(new ny(this, (byte) 1));
        this.H.addListener(new g0(this, (byte) 15));
        this.H.setInterpolator(d93.h);
        this.H.setDuration(320L);
        this.H.start();
    }

    @Override
    public final void p() {
        o oVar = this.O;
        if (oVar.s0) {
            an.x1(this.c);
            return;
        }
        tv tvVar = oVar.l0;
        if (tvVar.a0) {
            tvVar.h(false);
        } else if (tvVar.d0) {
            tvVar.k(false);
        } else {
            if (oVar.G()) {
                m mVar = oVar.y0[0];
                if (mVar.s) {
                    if (mVar.e() && mVar.getWebView() != null) {
                        mVar.getWebView().goBack();
                        return;
                    }
                    return;
                }
            }
            if (oVar.h0.size() > 1) {
                oVar.D();
            } else {
                a(false);
            }
        }
    }

    public final void q(e eVar) {
        rx1 rx1Var;
        eu1 eu1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof rx1) && (eu1Var = (rx1Var = (rx1) eVar).e0) != null) {
            eu1Var.W();
            rx1Var.e0.R0(true, false, true);
        }
        i01 i01Var = this.e;
        if (i01Var != null) {
            if (!i01Var.e) {
                i01Var.e = true;
                try {
                    i01Var.show();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        } else {
            py pyVar = this.c;
            an.F2(pyVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(pyVar);
            }
        }
        o oVar = this.O;
        m mVar = oVar.y0[0];
        if (mVar != null && mVar.J) {
            if (mVar.getWebView() != null) {
                mVar.getWebView().onResume();
            }
            mVar.J = false;
        }
        m mVar2 = oVar.y0[1];
        if (mVar2 != null && mVar2.J) {
            if (mVar2.getWebView() != null) {
                mVar2.getWebView().onResume();
            }
            mVar2.J = false;
        }
        o.g1.add(oVar);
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
            py pyVar = this.c;
            if (pyVar.getParent() instanceof View) {
                ((View) pyVar.getParent()).invalidate();
            }
        }
    }

    @Override
    public final void release() {
        this.r = true;
        o oVar = this.O;
        m[] mVarArr = oVar.y0;
        m mVar = mVarArr[0];
        if (mVar != null && mVar.h) {
            gy gyVar = mVar.e;
            gyVar.setSwipeOffsetY((-gyVar.f) + gyVar.e);
            mVarArr = oVar.y0;
            mVarArr[0].h = false;
        }
        m mVar2 = mVarArr[0];
        if (mVar2 != null && !mVar2.J) {
            if (mVar2.getWebView() != null) {
                mVar2.getWebView().onPause();
            }
            mVar2.J = true;
        }
        m mVar3 = oVar.y0[1];
        if (mVar3 != null && !mVar3.J) {
            if (mVar3.getWebView() != null) {
                mVar3.getWebView().onPause();
            }
            mVar3.J = true;
        }
        i01 i01Var = this.e;
        if (i01Var != null) {
            i01Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            an.F2(this.c);
        }
        pm8 pm8Var = this.w;
        if (pm8Var != null) {
            pm8Var.run();
            this.w = null;
        }
        o.g1.remove(oVar);
    }

    @Override
    public final boolean s() {
        py pyVar;
        if (!this.h && !this.r && this.x > 0.5f && (pyVar = this.c) != null && pyVar.isAttachedToWindow()) {
            if (an.Y1(Utilities.l(pyVar.e0.c), pyVar.l0.y() - an.M(20.0f), 0) < pyVar.getHeight() && this.M < 1.0f) {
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
        i01 i01Var = this.e;
        py pyVar = this.c;
        if (i01Var != null) {
            view = i01Var.b;
        } else {
            view = pyVar;
        }
        an.r3(view, f());
        i01 i01Var2 = this.e;
        boolean z = false;
        if (i01Var2 != null) {
            int e = i01Var2.a.e(ord.v0(null, ord.U6, false));
            i01Var2.d.setColor(e);
            i01Var2.c.invalidate();
            an.t3(i01Var2, e, true, null);
            if (an.B(e) >= 0.721f) {
                z = true;
            }
            an.n3(i01Var2, z);
            LaunchActivity.N1.H(true, true, true);
            return;
        }
        LaunchActivity.N1.H(true, true, true);
        if (an.B(e(ord.v0(null, ord.U6, false))) >= 0.721f) {
            z = true;
        }
        an.o3(pyVar, z);
    }

    public final int v() {
        float translationX;
        if (!pxa.q0) {
            return ord.v0(null, ord.Bl, false);
        }
        o oVar = this.O;
        if (oVar.y0[0].getVisibility() != 0) {
            translationX = 0.0f;
        } else {
            translationX = 1.0f - (oVar.y0[0].getTranslationX() / oVar.y0[0].getWidth());
        }
        return gr2.f(1.0f - translationX, oVar.y0[0].getBackgroundColor(), oVar.y0[1].getBackgroundColor());
    }

    @Override
    public final boolean w() {
        return this.c.isAttachedToWindow();
    }

    public final int x() {
        int height;
        int M = an.M(16.0f);
        View view = this.d;
        if (view == null) {
            height = an.q.y;
        } else {
            height = view.getHeight();
        }
        return de9.f(20.0f, y(), M + height);
    }

    public final int y() {
        float f;
        o oVar = this.O;
        int i = 0;
        m mVar = oVar.y0[0];
        if (mVar != null && mVar.getVisibility() == 0) {
            f = 1.0f - (oVar.y0[0].getTranslationX() / oVar.y0[0].getWidth());
        } else {
            f = 0.0f;
        }
        float f2 = 1.0f - f;
        m mVar2 = oVar.y0[0];
        if (mVar2 != null && mVar2.getVisibility() == 0) {
            i = (int) (oVar.y0[0].getAlpha() * oVar.y0[0].getListTop() * f);
        }
        m mVar3 = oVar.y0[1];
        if (mVar3 != null && mVar3.getVisibility() == 0) {
            return i + ((int) (oVar.y0[1].getAlpha() * oVar.y0[1].getListTop() * f2));
        }
        return i;
    }

    public final void z() {
        o oVar = this.O;
        oVar.y0[0].setLastVisible(this.N);
        oVar.y0[1].setLastVisible(false);
    }

    @Override
    public final View d() {
        return this.c;
    }

    @Override
    public final void g(int i) {
    }
}
