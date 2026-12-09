package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class tu extends k6d {
    public final o C0;

    public tu(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override
    public final x6d getInstantViewLoader() {
        m mVar = this.C0.v0[0];
        if (!mVar.e()) {
            x6d x6dVar = mVar.F;
            if (x6dVar != null) {
                x6dVar.a();
                x6d x6dVar2 = mVar.F;
                TLRPC.TL_webPage tL_webPage = x6dVar2.j;
                if (tL_webPage != null) {
                    z6d.o(tL_webPage);
                    x6dVar2.j = null;
                }
                mVar.F = null;
                return null;
            }
        } else {
            vw0 webView = mVar.getWebView();
            x6d x6dVar3 = mVar.F;
            if (webView == null) {
                if (x6dVar3 != null) {
                    x6dVar3.a();
                    x6d x6dVar4 = mVar.F;
                    TLRPC.TL_webPage tL_webPage2 = x6dVar4.j;
                    if (tL_webPage2 != null) {
                        z6d.o(tL_webPage2);
                        x6dVar4.j = null;
                    }
                    mVar.F = null;
                }
            } else if (x6dVar3 != null && (x6dVar3.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                mVar.F.d(mVar.getWebView());
                return mVar.F;
            } else if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                return mVar.F;
            } else {
                x6d x6dVar5 = mVar.F;
                if (x6dVar5 != null) {
                    x6dVar5.a();
                    x6d x6dVar6 = mVar.F;
                    TLRPC.TL_webPage tL_webPage3 = x6dVar6.j;
                    if (tL_webPage3 != null) {
                        z6d.o(tL_webPage3);
                        x6dVar6.j = null;
                    }
                    mVar.F = null;
                }
                x6d x6dVar7 = new x6d(mVar.M.Y);
                mVar.F = x6dVar7;
                vw0 webView2 = mVar.getWebView();
                if (!x6dVar7.b) {
                    x6dVar7.b = true;
                    x6dVar7.d = webView2.getUrl();
                    x6dVar7.e = webView2.getProgress();
                    x6dVar7.f = webView2.b;
                    x6dVar7.l = z6d.e(webView2, new v6d(x6dVar7, (byte) 0));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = x6dVar7.d;
                    tL_messages_getWebPage.hash = 0;
                    x6dVar7.k = ConnectionsManager.getInstance(x6dVar7.a).sendRequest(tL_messages_getWebPage, new uu9(x6dVar7, (byte) 28));
                }
                return mVar.F;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = vo2.f(this.b0, this.x, this.E);
        oe0 oe0Var = this.N;
        oe0Var.a(f2);
        oe0Var.b(vo2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        ib ibVar = oVar.j0;
        if (ibVar != null) {
            ibVar.setOpenProgress(f);
        }
        px pxVar = oVar.L;
        if (pxVar != null) {
            pxVar.t();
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
                int i2 = bna.l0;
                if (i != i2) {
                    this.d0 = i2;
                    gu0Var.setHint(kh6.a0(null, null, 2131754344, z3a.a().a));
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
            ofFloat.addUpdateListener(new u2d(this, (byte) 3));
            this.x0.addListener(new h9a((byte) 18, this, z));
            this.x0.setInterpolator(t63.h);
            this.x0.setDuration(360L);
            this.x0.start();
            bm.r(new e6d(this, (byte) 0));
            e6d e6dVar = new e6d(this, (byte) 0);
            if (this.a0) {
                j = 100;
            } else {
                j = 0;
            }
            bm.g3(e6dVar, j);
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
