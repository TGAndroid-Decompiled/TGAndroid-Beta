package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class iu extends t3d {
    public final o C0;

    public iu(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override
    public final g4d getInstantViewLoader() {
        m mVar = this.C0.v0[0];
        if (!mVar.e()) {
            g4d g4dVar = mVar.F;
            if (g4dVar != null) {
                g4dVar.a();
                g4d g4dVar2 = mVar.F;
                TLRPC.TL_webPage tL_webPage = g4dVar2.j;
                if (tL_webPage != null) {
                    i4d.o(tL_webPage);
                    g4dVar2.j = null;
                }
                mVar.F = null;
                return null;
            }
        } else {
            kw0 webView = mVar.getWebView();
            g4d g4dVar3 = mVar.F;
            if (webView == null) {
                if (g4dVar3 != null) {
                    g4dVar3.a();
                    g4d g4dVar4 = mVar.F;
                    TLRPC.TL_webPage tL_webPage2 = g4dVar4.j;
                    if (tL_webPage2 != null) {
                        i4d.o(tL_webPage2);
                        g4dVar4.j = null;
                    }
                    mVar.F = null;
                }
            } else if (g4dVar3 != null && (g4dVar3.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                mVar.F.d(mVar.getWebView());
                return mVar.F;
            } else if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                return mVar.F;
            } else {
                g4d g4dVar5 = mVar.F;
                if (g4dVar5 != null) {
                    g4dVar5.a();
                    g4d g4dVar6 = mVar.F;
                    TLRPC.TL_webPage tL_webPage3 = g4dVar6.j;
                    if (tL_webPage3 != null) {
                        i4d.o(tL_webPage3);
                        g4dVar6.j = null;
                    }
                    mVar.F = null;
                }
                g4d g4dVar7 = new g4d(mVar.M.Y);
                mVar.F = g4dVar7;
                kw0 webView2 = mVar.getWebView();
                if (!g4dVar7.b) {
                    g4dVar7.b = true;
                    g4dVar7.d = webView2.getUrl();
                    g4dVar7.e = webView2.getProgress();
                    g4dVar7.f = webView2.b;
                    g4dVar7.l = i4d.e(webView2, new f4d(g4dVar7, (byte) 0));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = g4dVar7.d;
                    tL_messages_getWebPage.hash = 0;
                    g4dVar7.k = ConnectionsManager.getInstance(g4dVar7.a).sendRequest(tL_messages_getWebPage, new hv9(g4dVar7, (byte) 27));
                }
                return mVar.F;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = lo2.f(this.b0, this.x, this.E);
        de0 de0Var = this.N;
        de0Var.a(f2);
        de0Var.b(lo2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        fb fbVar = oVar.j0;
        if (fbVar != null) {
            fbVar.setOpenProgress(f);
        }
        ex exVar = oVar.L;
        if (exVar != null) {
            exVar.u();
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
            vt0 vt0Var = this.c0;
            if (z) {
                int i = this.d0;
                int i2 = lka.l0;
                if (i != i2) {
                    this.d0 = i2;
                    vt0Var.setHint(of6.a0(null, null, 2131754344, l1a.a().a));
                }
            }
            vt0Var.setVisibility(0);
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
            ofFloat.addUpdateListener(new s2c(this, (byte) 25));
            this.x0.addListener(new s6a((byte) 18, this, z));
            this.x0.setInterpolator(j63.h);
            this.x0.setDuration(360L);
            this.x0.start();
            ol.r(new m3d(this, (byte) 0));
            m3d m3dVar = new m3d(this, (byte) 0);
            if (this.a0) {
                j = 100;
            } else {
                j = 0;
            }
            ol.e3(m3dVar, j);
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
