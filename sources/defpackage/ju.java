package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class ju extends k5d {
    public final o C0;

    public ju(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override
    public final w5d getInstantViewLoader() {
        m mVar = this.C0.v0[0];
        if (!mVar.e()) {
            w5d w5dVar = mVar.F;
            if (w5dVar != null) {
                w5dVar.a();
                w5d w5dVar2 = mVar.F;
                TLRPC.TL_webPage tL_webPage = w5dVar2.j;
                if (tL_webPage != null) {
                    y5d.o(tL_webPage);
                    w5dVar2.j = null;
                }
                mVar.F = null;
                return null;
            }
        } else {
            lw0 webView = mVar.getWebView();
            w5d w5dVar3 = mVar.F;
            if (webView == null) {
                if (w5dVar3 != null) {
                    w5dVar3.a();
                    w5d w5dVar4 = mVar.F;
                    TLRPC.TL_webPage tL_webPage2 = w5dVar4.j;
                    if (tL_webPage2 != null) {
                        y5d.o(tL_webPage2);
                        w5dVar4.j = null;
                    }
                    mVar.F = null;
                }
            } else if (w5dVar3 != null && (w5dVar3.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                mVar.F.d(mVar.getWebView());
                return mVar.F;
            } else if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                return mVar.F;
            } else {
                w5d w5dVar5 = mVar.F;
                if (w5dVar5 != null) {
                    w5dVar5.a();
                    w5d w5dVar6 = mVar.F;
                    TLRPC.TL_webPage tL_webPage3 = w5dVar6.j;
                    if (tL_webPage3 != null) {
                        y5d.o(tL_webPage3);
                        w5dVar6.j = null;
                    }
                    mVar.F = null;
                }
                w5d w5dVar7 = new w5d(mVar.M.Y);
                mVar.F = w5dVar7;
                lw0 webView2 = mVar.getWebView();
                if (!w5dVar7.b) {
                    w5dVar7.b = true;
                    w5dVar7.d = webView2.getUrl();
                    w5dVar7.e = webView2.getProgress();
                    w5dVar7.f = webView2.b;
                    w5dVar7.l = y5d.e(webView2, new v5d(w5dVar7, (byte) 0));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = w5dVar7.d;
                    tL_messages_getWebPage.hash = 0;
                    w5dVar7.k = ConnectionsManager.getInstance(w5dVar7.a).sendRequest(tL_messages_getWebPage, new lt9(w5dVar7, (byte) 29));
                }
                return mVar.F;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = mo2.f(this.b0, this.x, this.E);
        ee0 ee0Var = this.N;
        ee0Var.a(f2);
        ee0Var.b(mo2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        fb fbVar = oVar.j0;
        if (fbVar != null) {
            fbVar.setOpenProgress(f);
        }
        fx fxVar = oVar.L;
        if (fxVar != null) {
            fxVar.u();
        }
    }

    public final void k(boolean z) {
        float f;
        long j;
        if (this.a0 != z) {
            ValueAnimator valueAnimator = this.x0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a0 = z;
            wt0 wt0Var = this.c0;
            if (z) {
                int i = this.d0;
                int i2 = tla.l0;
                if (i != i2) {
                    this.d0 = i2;
                    wt0Var.setHint(ag6.a0(null, null, 2131754344, s2a.a().a));
                }
            }
            wt0Var.setVisibility(0);
            float f2 = 0.0f;
            if (!this.v0 && !z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.N.c(true, f);
            float f3 = this.b0;
            if (z) {
                f2 = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
            this.x0 = ofFloat;
            ofFloat.addUpdateListener(new wwb(this, (byte) 29));
            this.x0.addListener(new b8a((byte) 18, this, z));
            this.x0.setInterpolator(j63.h);
            this.x0.setDuration(360L);
            this.x0.start();
            pl.r(new c5d(this, (byte) 0));
            c5d c5dVar = new c5d(this, (byte) 0);
            if (this.a0) {
                j = 100;
            } else {
                j = 0;
            }
            pl.f3(c5dVar, j);
        }
        fb fbVar = this.C0.j0;
        if (fbVar != null) {
            fbVar.setOpened(z);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
