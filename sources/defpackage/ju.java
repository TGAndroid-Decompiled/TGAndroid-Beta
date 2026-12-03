package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class ju extends u3d {
    public final o C0;

    public ju(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override
    public final h4d getInstantViewLoader() {
        m mVar = this.C0.v0[0];
        if (!mVar.e()) {
            h4d h4dVar = mVar.F;
            if (h4dVar != null) {
                h4dVar.a();
                h4d h4dVar2 = mVar.F;
                TLRPC.TL_webPage tL_webPage = h4dVar2.j;
                if (tL_webPage != null) {
                    j4d.o(tL_webPage);
                    h4dVar2.j = null;
                }
                mVar.F = null;
                return null;
            }
        } else {
            lw0 webView = mVar.getWebView();
            h4d h4dVar3 = mVar.F;
            if (webView == null) {
                if (h4dVar3 != null) {
                    h4dVar3.a();
                    h4d h4dVar4 = mVar.F;
                    TLRPC.TL_webPage tL_webPage2 = h4dVar4.j;
                    if (tL_webPage2 != null) {
                        j4d.o(tL_webPage2);
                        h4dVar4.j = null;
                    }
                    mVar.F = null;
                }
            } else if (h4dVar3 != null && (h4dVar3.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                mVar.F.d(mVar.getWebView());
                return mVar.F;
            } else if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                return mVar.F;
            } else {
                h4d h4dVar5 = mVar.F;
                if (h4dVar5 != null) {
                    h4dVar5.a();
                    h4d h4dVar6 = mVar.F;
                    TLRPC.TL_webPage tL_webPage3 = h4dVar6.j;
                    if (tL_webPage3 != null) {
                        j4d.o(tL_webPage3);
                        h4dVar6.j = null;
                    }
                    mVar.F = null;
                }
                h4d h4dVar7 = new h4d(mVar.M.Y);
                mVar.F = h4dVar7;
                lw0 webView2 = mVar.getWebView();
                if (!h4dVar7.b) {
                    h4dVar7.b = true;
                    h4dVar7.d = webView2.getUrl();
                    h4dVar7.e = webView2.getProgress();
                    h4dVar7.f = webView2.b;
                    h4dVar7.l = j4d.e(webView2, new g4d(h4dVar7, (byte) 0));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = h4dVar7.d;
                    tL_messages_getWebPage.hash = 0;
                    h4dVar7.k = ConnectionsManager.getInstance(h4dVar7.a).sendRequest(tL_messages_getWebPage, new iv9(h4dVar7, (byte) 27));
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
                int i2 = mka.l0;
                if (i != i2) {
                    this.d0 = i2;
                    wt0Var.setHint(qf6.a0(null, null, 2131754344, m1a.a().a));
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
            ofFloat.addUpdateListener(new t2c(this, (byte) 25));
            this.x0.addListener(new t6a((byte) 18, this, z));
            this.x0.setInterpolator(k63.h);
            this.x0.setDuration(360L);
            this.x0.start();
            pl.r(new n3d(this, (byte) 0));
            n3d n3dVar = new n3d(this, (byte) 0);
            if (this.a0) {
                j = 100;
            } else {
                j = 0;
            }
            pl.f3(n3dVar, j);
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
