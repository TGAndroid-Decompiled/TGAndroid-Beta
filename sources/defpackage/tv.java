package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class tv extends l4f {
    public final o F0;

    public tv(o oVar, Activity activity) {
        super(activity);
        this.F0 = oVar;
    }

    @Override
    public final x4f getInstantViewLoader() {
        m mVar = this.F0.y0[0];
        if (!mVar.e()) {
            x4f x4fVar = mVar.I;
            if (x4fVar != null) {
                x4fVar.a();
                x4f x4fVar2 = mVar.I;
                TLRPC.TL_webPage tL_webPage = x4fVar2.j;
                if (tL_webPage != null) {
                    z4f.o(tL_webPage);
                    x4fVar2.j = null;
                }
                mVar.I = null;
                return null;
            }
        } else {
            cy0 webView = mVar.getWebView();
            x4f x4fVar3 = mVar.I;
            if (webView == null) {
                if (x4fVar3 != null) {
                    x4fVar3.a();
                    x4f x4fVar4 = mVar.I;
                    TLRPC.TL_webPage tL_webPage2 = x4fVar4.j;
                    if (tL_webPage2 != null) {
                        z4f.o(tL_webPage2);
                        x4fVar4.j = null;
                    }
                    mVar.I = null;
                }
            } else if (x4fVar3 != null && (x4fVar3.f != mVar.getWebView().b || mVar.I.e != mVar.getWebView().getProgress())) {
                mVar.I.d(mVar.getWebView());
                return mVar.I;
            } else if (mVar.I != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.I.d)) {
                return mVar.I;
            } else {
                x4f x4fVar5 = mVar.I;
                if (x4fVar5 != null) {
                    x4fVar5.a();
                    x4f x4fVar6 = mVar.I;
                    TLRPC.TL_webPage tL_webPage3 = x4fVar6.j;
                    if (tL_webPage3 != null) {
                        z4f.o(tL_webPage3);
                        x4fVar6.j = null;
                    }
                    mVar.I = null;
                }
                x4f x4fVar7 = new x4f(mVar.P.b0);
                mVar.I = x4fVar7;
                cy0 webView2 = mVar.getWebView();
                if (!x4fVar7.b) {
                    x4fVar7.b = true;
                    x4fVar7.d = webView2.getUrl();
                    x4fVar7.e = webView2.getProgress();
                    x4fVar7.f = webView2.b;
                    x4fVar7.l = z4f.e(webView2, new w4f(x4fVar7, (byte) 0));
                    ?? tLMethod = new TLMethod();
                    tLMethod.url = x4fVar7.d;
                    tLMethod.hash = 0;
                    x4fVar7.k = ConnectionsManager.getInstance(x4fVar7.a).sendRequest(tLMethod, new sja(x4fVar7, (byte) 27));
                }
                return mVar.I;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = gr2.f(this.e0, this.x, this.H);
        yf0 yf0Var = this.Q;
        yf0Var.a(f2);
        yf0Var.b(gr2.f(this.e0, this.x, this.H));
        this.P.invalidate();
        o oVar = this.F0;
        ib ibVar = oVar.m0;
        if (ibVar != null) {
            ibVar.setOpenProgress(f);
        }
        qy qyVar = oVar.O;
        if (qyVar != null) {
            qyVar.u();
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
            ad adVar = this.f0;
            if (z) {
                int i = this.g0;
                int i2 = pxa.k0;
                if (i != i2) {
                    this.g0 = i2;
                    adVar.setHint(qo6.a0(null, null, 2131754344, zda.a().a));
                }
            }
            adVar.setVisibility(0);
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
            ofFloat.addUpdateListener(new gze(this, (byte) 7));
            this.A0.addListener(new sza((byte) 15, this, z));
            this.A0.setInterpolator(d93.h);
            this.A0.setDuration(360L);
            this.A0.start();
            an.r(new e4f(this, (byte) 0));
            e4f e4fVar = new e4f(this, (byte) 0);
            if (this.d0) {
                j = 100;
            } else {
                j = 0;
            }
            an.i3(e4fVar, j);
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
