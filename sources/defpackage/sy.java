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
public final class sy implements vi0, a11 {
    public ValueAnimator H;
    public ValueAnimator I;
    public boolean J;
    public boolean K;
    public boolean L;
    public float M;
    public boolean N;
    public final o O;
    public final rp a = new rp((int[]) null);
    public e b;
    public final ry c;
    public View d;
    public o01 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public tm8 w;
    public float x;
    public float y;

    public sy(o oVar, e eVar) {
        this.O = oVar;
        this.b = eVar;
        eVar.getResourceProvider();
        ry ryVar = new ry(this, eVar.getContext());
        this.c = ryVar;
        new sa6(ryVar, true, new hj2(this, (byte) 3));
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
            LaunchActivity.O1.A0.b(this);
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
    public final u01 c() {
        int v0;
        int v02;
        float progress;
        u01 u01Var = new u01();
        o oVar = this.O;
        u01Var.E = oVar.l0.getTitle();
        u01Var.J = oVar;
        m mVar = oVar.y0[0];
        Bitmap bitmap = null;
        if (mVar != null && yxa.q0) {
            v0 = mVar.getActionBarColor();
        } else {
            v0 = l8c.v0(null, l8c.yl, false);
        }
        u01Var.q = v0;
        m mVar2 = oVar.y0[0];
        if (mVar2 != null && yxa.q0) {
            v02 = mVar2.getBackgroundColor();
        } else {
            v02 = l8c.v0(null, l8c.yl, false);
        }
        u01Var.r = v02;
        u01Var.n = true;
        if (!this.J) {
            progress = 0.0f;
        } else {
            progress = oVar.y0[0].getProgress();
        }
        u01Var.I = progress;
        m mVar3 = oVar.y0[0];
        u01Var.c = mVar3;
        if (mVar3 != null && mVar3.getWebView() != null) {
            bitmap = oVar.y0[0].getWebView().getFavicon();
        }
        u01Var.F = bitmap;
        m mVar4 = u01Var.c;
        if (mVar4 != null) {
            u01Var.g = mVar4.getWidth();
            u01Var.h = u01Var.c.getHeight();
        }
        u01Var.i = y();
        u01Var.D = l8c.I.o();
        return u01Var;
    }

    @Override
    public final b11 mo23d() {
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
        vv vvVar = this.O.l0;
        if (vvVar != null) {
            v = or2.f(vvVar.e0, v, vvVar.y);
        }
        return or2.f(min, i, v);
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
            if (!yxa.q0) {
                f = l8c.v0(null, l8c.yl, false);
            } else {
                o oVar = this.O;
                if (oVar.y0[0].getVisibility() == 0) {
                    f2 = 1.0f - (oVar.y0[0].getTranslationX() / oVar.y0[0].getWidth());
                }
                f = or2.f(1.0f - f2, oVar.y0[0].getActionBarColor(), oVar.y0[1].getActionBarColor());
            }
            if (cn.B(f) >= 0.721f) {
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
    public final defpackage.d61 j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sy.j():d61");
    }

    @Override
    public final boolean k(o01 o01Var) {
        this.e = o01Var;
        if (o01Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        ofFloat.addUpdateListener(new py(this, (byte) 0));
        return ofFloat;
    }

    @Override
    public final void m(Runnable runnable) {
        this.w = (tm8) runnable;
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
        ofFloat.addUpdateListener(new py(this, (byte) 2));
        this.I.addListener(new qy(this, z, b1Var, (byte) 0));
        this.I.setInterpolator(m93.h);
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
        ofFloat.addUpdateListener(new py(this, (byte) 1));
        this.H.addListener(new g0(this, (byte) 15));
        this.H.setInterpolator(m93.h);
        this.H.setDuration(320L);
        this.H.start();
    }

    @Override
    public final void p() {
        o oVar = this.O;
        if (oVar.s0) {
            cn.x1(this.c);
            return;
        }
        vv vvVar = oVar.l0;
        if (vvVar.a0) {
            vvVar.h(false);
        } else if (vvVar.d0) {
            vvVar.k(false);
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
        yx1 yx1Var;
        lu1 lu1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof yx1) && (lu1Var = (yx1Var = (yx1) eVar).e0) != null) {
            lu1Var.W();
            yx1Var.e0.R0(true, false, true);
        }
        o01 o01Var = this.e;
        if (o01Var != null) {
            if (!o01Var.e) {
                o01Var.e = true;
                try {
                    o01Var.show();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        } else {
            ry ryVar = this.c;
            cn.F2(ryVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(ryVar);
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
            ry ryVar = this.c;
            if (ryVar.getParent() instanceof View) {
                ((View) ryVar.getParent()).invalidate();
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
            iy iyVar = mVar.e;
            iyVar.setSwipeOffsetY((-iyVar.f) + iyVar.e);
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
        o01 o01Var = this.e;
        if (o01Var != null) {
            o01Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            cn.F2(this.c);
        }
        tm8 tm8Var = this.w;
        if (tm8Var != null) {
            tm8Var.run();
            this.w = null;
        }
        o.g1.remove(oVar);
    }

    @Override
    public final boolean s() {
        ry ryVar;
        if (!this.h && !this.r && this.x > 0.5f && (ryVar = this.c) != null && ryVar.isAttachedToWindow()) {
            if (cn.Y1(Utilities.l(ryVar.e0.c), ryVar.l0.y() - cn.M(20.0f), 0) < ryVar.getHeight() && this.M < 1.0f) {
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
        o01 o01Var = this.e;
        ry ryVar = this.c;
        if (o01Var != null) {
            view = o01Var.b;
        } else {
            view = ryVar;
        }
        cn.q3(view, f());
        o01 o01Var2 = this.e;
        boolean z = false;
        if (o01Var2 != null) {
            int e = o01Var2.a.e(l8c.v0(null, l8c.U6, false));
            o01Var2.d.setColor(e);
            o01Var2.c.invalidate();
            cn.s3(o01Var2, e, true, null);
            if (cn.B(e) >= 0.721f) {
                z = true;
            }
            cn.m3(o01Var2, z);
            LaunchActivity.O1.H(true, true, true);
            return;
        }
        LaunchActivity.O1.H(true, true, true);
        if (cn.B(e(l8c.v0(null, l8c.U6, false))) >= 0.721f) {
            z = true;
        }
        cn.n3(ryVar, z);
    }

    public final int v() {
        float translationX;
        if (!yxa.q0) {
            return l8c.v0(null, l8c.Bl, false);
        }
        o oVar = this.O;
        if (oVar.y0[0].getVisibility() != 0) {
            translationX = 0.0f;
        } else {
            translationX = 1.0f - (oVar.y0[0].getTranslationX() / oVar.y0[0].getWidth());
        }
        return or2.f(1.0f - translationX, oVar.y0[0].getBackgroundColor(), oVar.y0[1].getBackgroundColor());
    }

    public final int w() {
        int height;
        int M = cn.M(16.0f);
        View view = this.d;
        if (view == null) {
            height = cn.q.y;
        } else {
            height = view.getHeight();
        }
        return dg9.f(20.0f, y(), M + height);
    }

    @Override
    public final boolean x() {
        return this.c.isAttachedToWindow();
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
