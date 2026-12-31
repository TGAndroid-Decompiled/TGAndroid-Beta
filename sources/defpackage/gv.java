package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class gv extends j6g {
    public final l F0;

    public gv(l lVar, Activity activity) {
        super(activity);
        this.F0 = lVar;
    }

    @Override
    public final v6g getInstantViewLoader() {
        k kVar = this.F0.y0[0];
        if (!kVar.e()) {
            v6g v6gVar = kVar.I;
            if (v6gVar != null) {
                v6gVar.a();
                v6g v6gVar2 = kVar.I;
                edd eddVar = v6gVar2.j;
                if (eddVar != null) {
                    x6g.o(eddVar);
                    v6gVar2.j = null;
                }
                kVar.I = null;
                return null;
            }
        } else {
            sw0 webView = kVar.getWebView();
            v6g v6gVar3 = kVar.I;
            if (webView == null) {
                if (v6gVar3 != null) {
                    v6gVar3.a();
                    v6g v6gVar4 = kVar.I;
                    edd eddVar2 = v6gVar4.j;
                    if (eddVar2 != null) {
                        x6g.o(eddVar2);
                        v6gVar4.j = null;
                    }
                    kVar.I = null;
                }
            } else if (v6gVar3 != null && (v6gVar3.f != kVar.getWebView().b || kVar.I.e != kVar.getWebView().getProgress())) {
                kVar.I.d(kVar.getWebView());
                return kVar.I;
            } else if (kVar.I != null && TextUtils.equals(kVar.getWebView().getUrl(), kVar.I.d)) {
                return kVar.I;
            } else {
                v6g v6gVar5 = kVar.I;
                if (v6gVar5 != null) {
                    v6gVar5.a();
                    v6g v6gVar6 = kVar.I;
                    edd eddVar3 = v6gVar6.j;
                    if (eddVar3 != null) {
                        x6g.o(eddVar3);
                        v6gVar6.j = null;
                    }
                    kVar.I = null;
                }
                v6g v6gVar7 = new v6g(kVar.P.b0);
                kVar.I = v6gVar7;
                sw0 webView2 = kVar.getWebView();
                if (!v6gVar7.b) {
                    v6gVar7.b = true;
                    v6gVar7.d = webView2.getUrl();
                    v6gVar7.e = webView2.getProgress();
                    v6gVar7.f = webView2.b;
                    v6gVar7.l = x6g.e(webView2, new u6g(v6gVar7, (byte) 0));
                    ?? tLMethod = new TLMethod();
                    tLMethod.url = v6gVar7.d;
                    tLMethod.hash = 0;
                    v6gVar7.k = ConnectionsManager.getInstance(v6gVar7.a).sendRequest(tLMethod, new oka(v6gVar7, (byte) 26));
                }
                return kVar.I;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = en2.f(this.e0, this.x, this.H);
        ze0 ze0Var = this.Q;
        ze0Var.a(f2);
        ze0Var.b(en2.f(this.e0, this.x, this.H));
        this.P.invalidate();
        l lVar = this.F0;
        ib ibVar = lVar.m0;
        if (ibVar != null) {
            ibVar.setOpenProgress(f);
        }
        wx wxVar = lVar.O;
        if (wxVar != null) {
            wxVar.u();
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
            yc ycVar = this.f0;
            if (z) {
                int i = this.g0;
                int i2 = oia.k0;
                if (i != i2) {
                    this.g0 = i2;
                    ycVar.setHint(rf6.a0(null, null, 2131754344, c0a.a().a));
                }
            }
            ycVar.setVisibility(0);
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
            ofFloat.addUpdateListener(new m1g(this, (byte) 7));
            this.A0.addListener(new gka(this, z, (byte) 15));
            this.A0.setInterpolator(t43.h);
            this.A0.setDuration(360L);
            this.A0.start();
            pm.r(new d6g(this, (byte) 0));
            d6g d6gVar = new d6g(this, (byte) 0);
            if (this.d0) {
                j = 100;
            } else {
                j = 0;
            }
            pm.i3(d6gVar, j);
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
