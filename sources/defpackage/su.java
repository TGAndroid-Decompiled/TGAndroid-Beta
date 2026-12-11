package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class su extends a6d {
    public final o C0;

    public su(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override
    public final n6d getInstantViewLoader() {
        m mVar = this.C0.v0[0];
        if (!mVar.e()) {
            n6d n6dVar = mVar.F;
            if (n6dVar != null) {
                n6dVar.a();
                n6d n6dVar2 = mVar.F;
                TLRPC.TL_webPage tL_webPage = n6dVar2.j;
                if (tL_webPage != null) {
                    p6d.o(tL_webPage);
                    n6dVar2.j = null;
                }
                mVar.F = null;
                return null;
            }
        } else {
            uw0 webView = mVar.getWebView();
            n6d n6dVar3 = mVar.F;
            if (webView == null) {
                if (n6dVar3 != null) {
                    n6dVar3.a();
                    n6d n6dVar4 = mVar.F;
                    TLRPC.TL_webPage tL_webPage2 = n6dVar4.j;
                    if (tL_webPage2 != null) {
                        p6d.o(tL_webPage2);
                        n6dVar4.j = null;
                    }
                    mVar.F = null;
                }
            } else if (n6dVar3 != null && (n6dVar3.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                mVar.F.d(mVar.getWebView());
                return mVar.F;
            } else if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                return mVar.F;
            } else {
                n6d n6dVar5 = mVar.F;
                if (n6dVar5 != null) {
                    n6dVar5.a();
                    n6d n6dVar6 = mVar.F;
                    TLRPC.TL_webPage tL_webPage3 = n6dVar6.j;
                    if (tL_webPage3 != null) {
                        p6d.o(tL_webPage3);
                        n6dVar6.j = null;
                    }
                    mVar.F = null;
                }
                n6d n6dVar7 = new n6d(mVar.M.Y);
                mVar.F = n6dVar7;
                uw0 webView2 = mVar.getWebView();
                if (!n6dVar7.b) {
                    n6dVar7.b = true;
                    n6dVar7.d = webView2.getUrl();
                    n6dVar7.e = webView2.getProgress();
                    n6dVar7.f = webView2.b;
                    n6dVar7.l = p6d.e(webView2, new l6d(n6dVar7, (byte) 0));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = n6dVar7.d;
                    tL_messages_getWebPage.hash = 0;
                    n6dVar7.k = ConnectionsManager.getInstance(n6dVar7.a).sendRequest(tL_messages_getWebPage, new lu9(n6dVar7, (byte) 28));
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
        hb hbVar = oVar.j0;
        if (hbVar != null) {
            hbVar.setOpenProgress(f);
        }
        ox oxVar = oVar.L;
        if (oxVar != null) {
            oxVar.s();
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
                int i2 = uma.l0;
                if (i != i2) {
                    this.d0 = i2;
                    gu0Var.setHint(jh6.a0(null, null, 2131754344, q3a.a().a));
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
            ofFloat.addUpdateListener(new z2d(this, (byte) 2));
            this.x0.addListener(new z8a((byte) 17, this, z));
            this.x0.setInterpolator(r63.h);
            this.x0.setDuration(360L);
            this.x0.start();
            am.r(new u5d(this, (byte) 0));
            u5d u5dVar = new u5d(this, (byte) 0);
            if (this.a0) {
                j = 100;
            } else {
                j = 0;
            }
            am.g3(u5dVar, j);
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
