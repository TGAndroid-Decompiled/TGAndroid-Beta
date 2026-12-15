package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class tu extends u7d {
    public final o C0;

    public tu(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override
    public final j8d getInstantViewLoader() {
        m mVar = this.C0.v0[0];
        if (!mVar.e()) {
            j8d j8dVar = mVar.F;
            if (j8dVar != null) {
                j8dVar.a();
                j8d j8dVar2 = mVar.F;
                TLRPC.TL_webPage tL_webPage = j8dVar2.j;
                if (tL_webPage != null) {
                    l8d.o(tL_webPage);
                    j8dVar2.j = null;
                }
                mVar.F = null;
                return null;
            }
        } else {
            uw0 webView = mVar.getWebView();
            j8d j8dVar3 = mVar.F;
            if (webView == null) {
                if (j8dVar3 != null) {
                    j8dVar3.a();
                    j8d j8dVar4 = mVar.F;
                    TLRPC.TL_webPage tL_webPage2 = j8dVar4.j;
                    if (tL_webPage2 != null) {
                        l8d.o(tL_webPage2);
                        j8dVar4.j = null;
                    }
                    mVar.F = null;
                }
            } else if (j8dVar3 != null && (j8dVar3.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                mVar.F.d(mVar.getWebView());
                return mVar.F;
            } else if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                return mVar.F;
            } else {
                j8d j8dVar5 = mVar.F;
                if (j8dVar5 != null) {
                    j8dVar5.a();
                    j8d j8dVar6 = mVar.F;
                    TLRPC.TL_webPage tL_webPage3 = j8dVar6.j;
                    if (tL_webPage3 != null) {
                        l8d.o(tL_webPage3);
                        j8dVar6.j = null;
                    }
                    mVar.F = null;
                }
                j8d j8dVar7 = new j8d(mVar.M.Y);
                mVar.F = j8dVar7;
                uw0 webView2 = mVar.getWebView();
                if (!j8dVar7.b) {
                    j8dVar7.b = true;
                    j8dVar7.d = webView2.getUrl();
                    j8dVar7.e = webView2.getProgress();
                    j8dVar7.f = webView2.b;
                    j8dVar7.l = l8d.e(webView2, new h8d(j8dVar7, (byte) 0));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = j8dVar7.d;
                    tL_messages_getWebPage.hash = 0;
                    j8dVar7.k = ConnectionsManager.getInstance(j8dVar7.a).sendRequest(tL_messages_getWebPage, new rv9(j8dVar7, (byte) 28));
                }
                return mVar.F;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = hp2.f(this.b0, this.x, this.E);
        pe0 pe0Var = this.N;
        pe0Var.a(f2);
        pe0Var.b(hp2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        ib ibVar = oVar.j0;
        if (ibVar != null) {
            ibVar.setOpenProgress(f);
        }
        px pxVar = oVar.L;
        if (pxVar != null) {
            pxVar.u();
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
            gu0 gu0Var = this.c0;
            if (z) {
                int i = this.d0;
                int i2 = doa.l0;
                if (i != i2) {
                    this.d0 = i2;
                    gu0Var.setHint(fi6.a0(null, null, 2131754344, v4a.a().a));
                }
            }
            gu0Var.setVisibility(0);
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
            ofFloat.addUpdateListener(new v3d(this, (byte) 4));
            this.x0.addListener(new eaa((byte) 17, this, z));
            this.x0.setInterpolator(f73.h);
            this.x0.setDuration(360L);
            this.x0.start();
            bm.r(new o7d(this, (byte) 0));
            o7d o7dVar = new o7d(this, (byte) 0);
            if (this.a0) {
                j = 100;
            } else {
                j = 0;
            }
            bm.g3(o7dVar, j);
        }
        ib ibVar = this.C0.j0;
        if (ibVar != null) {
            ibVar.setOpened(z);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
