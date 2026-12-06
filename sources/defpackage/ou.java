package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class ou extends r5d {
    public final o C0;

    public ou(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override
    public final d6d getInstantViewLoader() {
        m mVar = this.C0.v0[0];
        if (!mVar.e()) {
            d6d d6dVar = mVar.F;
            if (d6dVar != null) {
                d6dVar.a();
                d6d d6dVar2 = mVar.F;
                TLRPC.TL_webPage tL_webPage = d6dVar2.j;
                if (tL_webPage != null) {
                    f6d.o(tL_webPage);
                    d6dVar2.j = null;
                }
                mVar.F = null;
                return null;
            }
        } else {
            qw0 webView = mVar.getWebView();
            d6d d6dVar3 = mVar.F;
            if (webView == null) {
                if (d6dVar3 != null) {
                    d6dVar3.a();
                    d6d d6dVar4 = mVar.F;
                    TLRPC.TL_webPage tL_webPage2 = d6dVar4.j;
                    if (tL_webPage2 != null) {
                        f6d.o(tL_webPage2);
                        d6dVar4.j = null;
                    }
                    mVar.F = null;
                }
            } else if (d6dVar3 != null && (d6dVar3.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                mVar.F.d(mVar.getWebView());
                return mVar.F;
            } else if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                return mVar.F;
            } else {
                d6d d6dVar5 = mVar.F;
                if (d6dVar5 != null) {
                    d6dVar5.a();
                    d6d d6dVar6 = mVar.F;
                    TLRPC.TL_webPage tL_webPage3 = d6dVar6.j;
                    if (tL_webPage3 != null) {
                        f6d.o(tL_webPage3);
                        d6dVar6.j = null;
                    }
                    mVar.F = null;
                }
                d6d d6dVar7 = new d6d(mVar.M.Y);
                mVar.F = d6dVar7;
                qw0 webView2 = mVar.getWebView();
                if (!d6dVar7.b) {
                    d6dVar7.b = true;
                    d6dVar7.d = webView2.getUrl();
                    d6dVar7.e = webView2.getProgress();
                    d6dVar7.f = webView2.b;
                    d6dVar7.l = f6d.e(webView2, new c6d(d6dVar7, (byte) 0));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = d6dVar7.d;
                    tL_messages_getWebPage.hash = 0;
                    d6dVar7.k = ConnectionsManager.getInstance(d6dVar7.a).sendRequest(tL_messages_getWebPage, new yt9(d6dVar7, (byte) 28));
                }
                return mVar.F;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = qo2.f(this.b0, this.x, this.E);
        je0 je0Var = this.N;
        je0Var.a(f2);
        je0Var.b(qo2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        hb hbVar = oVar.j0;
        if (hbVar != null) {
            hbVar.setOpenProgress(f);
        }
        kx kxVar = oVar.L;
        if (kxVar != null) {
            kxVar.s();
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
            bu0 bu0Var = this.c0;
            if (z) {
                int i = this.d0;
                int i2 = fma.l0;
                if (i != i2) {
                    this.d0 = i2;
                    bu0Var.setHint(fg6.a0(null, null, 2131754344, d3a.a().a));
                }
            }
            bu0Var.setVisibility(0);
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
            ofFloat.addUpdateListener(new dxb(this, (byte) 29));
            this.x0.addListener(new m8a((byte) 18, this, z));
            this.x0.setInterpolator(n63.h);
            this.x0.setDuration(360L);
            this.x0.start();
            ul.r(new j5d(this, (byte) 0));
            j5d j5dVar = new j5d(this, (byte) 0);
            if (this.a0) {
                j = 100;
            } else {
                j = 0;
            }
            ul.f3(j5dVar, j);
        }
        hb hbVar = this.C0.j0;
        if (hbVar != null) {
            hbVar.setOpened(z);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
