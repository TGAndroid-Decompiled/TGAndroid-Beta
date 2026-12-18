package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class vu extends pid {
    public final o F0;

    public vu(o oVar, Activity activity) {
        super(activity);
        this.F0 = oVar;
    }

    @Override
    public final djd getInstantViewLoader() {
        m mVar = this.F0.y0[0];
        if (!mVar.e()) {
            djd djdVar = mVar.I;
            if (djdVar != null) {
                djdVar.a();
                djd djdVar2 = mVar.I;
                TLRPC.TL_webPage tL_webPage = djdVar2.j;
                if (tL_webPage != null) {
                    fjd.o(tL_webPage);
                    djdVar2.j = null;
                }
                mVar.I = null;
                return null;
            }
        } else {
            ix0 webView = mVar.getWebView();
            djd djdVar3 = mVar.I;
            if (webView == null) {
                if (djdVar3 != null) {
                    djdVar3.a();
                    djd djdVar4 = mVar.I;
                    TLRPC.TL_webPage tL_webPage2 = djdVar4.j;
                    if (tL_webPage2 != null) {
                        fjd.o(tL_webPage2);
                        djdVar4.j = null;
                    }
                    mVar.I = null;
                }
            } else if (djdVar3 != null && (djdVar3.f != mVar.getWebView().b || mVar.I.e != mVar.getWebView().getProgress())) {
                mVar.I.d(mVar.getWebView());
                return mVar.I;
            } else if (mVar.I != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.I.d)) {
                return mVar.I;
            } else {
                djd djdVar5 = mVar.I;
                if (djdVar5 != null) {
                    djdVar5.a();
                    djd djdVar6 = mVar.I;
                    TLRPC.TL_webPage tL_webPage3 = djdVar6.j;
                    if (tL_webPage3 != null) {
                        fjd.o(tL_webPage3);
                        djdVar6.j = null;
                    }
                    mVar.I = null;
                }
                djd djdVar7 = new djd(mVar.P.b0);
                mVar.I = djdVar7;
                ix0 webView2 = mVar.getWebView();
                if (!djdVar7.b) {
                    djdVar7.b = true;
                    djdVar7.d = webView2.getUrl();
                    djdVar7.e = webView2.getProgress();
                    djdVar7.f = webView2.b;
                    djdVar7.l = fjd.e(webView2, new bjd(djdVar7, (byte) 0));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = djdVar7.d;
                    tL_messages_getWebPage.hash = 0;
                    djdVar7.k = ConnectionsManager.getInstance(djdVar7.a).sendRequest(tL_messages_getWebPage, new cjd(djdVar7, (byte) 0));
                }
                return mVar.I;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = lq2.f(this.e0, this.x, this.H);
        af0 af0Var = this.Q;
        af0Var.a(f2);
        af0Var.b(lq2.f(this.e0, this.x, this.H));
        this.P.invalidate();
        o oVar = this.F0;
        ib ibVar = oVar.m0;
        if (ibVar != null) {
            ibVar.setOpenProgress(f);
        }
        rx rxVar = oVar.O;
        if (rxVar != null) {
            rxVar.u();
        }
    }

    public final void k(boolean z) {
        float f;
        long j;
        if (this.d0 != z) {
            ValueAnimator valueAnimator = this.A0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.d0 = z;
            uu0 uu0Var = this.f0;
            if (z) {
                int i = this.g0;
                int i2 = hwa.l0;
                if (i != i2) {
                    this.g0 = i2;
                    uu0Var.setHint(on6.a0(null, null, 2131754344, sca.a().a));
                }
            }
            uu0Var.setVisibility(0);
            float f2 = 0.0f;
            if (!this.y0 && !z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.Q.c(true, f);
            float f3 = this.e0;
            if (z) {
                f2 = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
            this.A0 = ofFloat;
            ofFloat.addUpdateListener(new oed(this, (byte) 5));
            this.A0.addListener(new tsa((byte) 16, this, z));
            this.A0.setInterpolator(i83.h);
            this.A0.setDuration(360L);
            this.A0.start();
            cm.r(new jid(this, (byte) 0));
            jid jidVar = new jid(this, (byte) 0);
            if (this.d0) {
                j = 100;
            } else {
                j = 0;
            }
            cm.g3(jidVar, j);
        }
        ib ibVar = this.F0.m0;
        if (ibVar != null) {
            ibVar.setOpened(z);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.F0.m0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
