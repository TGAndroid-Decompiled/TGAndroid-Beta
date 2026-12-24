package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getWebPage;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class tu extends pbd {
    public final o C0;

    public tu(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override
    public final bcd getInstantViewLoader() {
        m mVar = this.C0.v0[0];
        if (!mVar.e()) {
            bcd bcdVar = mVar.F;
            if (bcdVar != null) {
                bcdVar.a();
                bcd bcdVar2 = mVar.F;
                TLRPC.TL_webPage tL_webPage = bcdVar2.j;
                if (tL_webPage != null) {
                    dcd.o(tL_webPage);
                    bcdVar2.j = null;
                }
                mVar.F = null;
                return null;
            }
        } else {
            qw0 webView = mVar.getWebView();
            bcd bcdVar3 = mVar.F;
            if (webView == null) {
                if (bcdVar3 != null) {
                    bcdVar3.a();
                    bcd bcdVar4 = mVar.F;
                    TLRPC.TL_webPage tL_webPage2 = bcdVar4.j;
                    if (tL_webPage2 != null) {
                        dcd.o(tL_webPage2);
                        bcdVar4.j = null;
                    }
                    mVar.F = null;
                }
            } else if (bcdVar3 != null && (bcdVar3.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                mVar.F.d(mVar.getWebView());
                return mVar.F;
            } else if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                return mVar.F;
            } else {
                bcd bcdVar5 = mVar.F;
                if (bcdVar5 != null) {
                    bcdVar5.a();
                    bcd bcdVar6 = mVar.F;
                    TLRPC.TL_webPage tL_webPage3 = bcdVar6.j;
                    if (tL_webPage3 != null) {
                        dcd.o(tL_webPage3);
                        bcdVar6.j = null;
                    }
                    mVar.F = null;
                }
                bcd bcdVar7 = new bcd(mVar.M.Y);
                mVar.F = bcdVar7;
                qw0 webView2 = mVar.getWebView();
                if (!bcdVar7.b) {
                    bcdVar7.b = true;
                    bcdVar7.d = webView2.getUrl();
                    bcdVar7.e = webView2.getProgress();
                    bcdVar7.f = webView2.b;
                    bcdVar7.l = dcd.e(webView2, new acd(bcdVar7, (byte) 0));
                    TLMethod_messages_getWebPage tLMethod_messages_getWebPage = new TLMethod_messages_getWebPage();
                    tLMethod_messages_getWebPage.url = bcdVar7.d;
                    tLMethod_messages_getWebPage.hash = 0;
                    bcdVar7.k = ConnectionsManager.getInstance(bcdVar7.a).sendRequest(tLMethod_messages_getWebPage, new mca(bcdVar7, (byte) 28));
                }
                return mVar.F;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = fp2.f(this.b0, this.x, this.E);
        pe0 pe0Var = this.N;
        pe0Var.a(f2);
        pe0Var.b(fp2.f(this.b0, this.x, this.E));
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
            cu0 cu0Var = this.c0;
            if (z) {
                int i = this.d0;
                int i2 = hqa.k0;
                if (i != i2) {
                    this.d0 = i2;
                    cu0Var.setHint(wi6.a0(null, null, 2131754344, x6a.a().a));
                }
            }
            cu0Var.setVisibility(0);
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
            ofFloat.addUpdateListener(new p7d(this, (byte) 4));
            this.x0.addListener(new uma((byte) 16, this, z));
            this.x0.setInterpolator(a73.h);
            this.x0.setDuration(360L);
            this.x0.start();
            bm.r(new jbd(this, (byte) 0));
            jbd jbdVar = new jbd(this, (byte) 0);
            if (this.a0) {
                j = 100;
            } else {
                j = 0;
            }
            bm.h3(jbdVar, j);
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
