package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class fv extends ryf {
    public final l F0;

    public fv(l lVar, Activity activity) {
        super(activity);
        this.F0 = lVar;
    }

    @Override
    public final dzf getInstantViewLoader() {
        k kVar = this.F0.y0[0];
        if (!kVar.e()) {
            dzf dzfVar = kVar.I;
            if (dzfVar != null) {
                dzfVar.a();
                dzf dzfVar2 = kVar.I;
                e5d e5dVar = dzfVar2.j;
                if (e5dVar != null) {
                    fzf.o(e5dVar);
                    dzfVar2.j = null;
                }
                kVar.I = null;
                return null;
            }
        } else {
            dx0 webView = kVar.getWebView();
            dzf dzfVar3 = kVar.I;
            if (webView == null) {
                if (dzfVar3 != null) {
                    dzfVar3.a();
                    dzf dzfVar4 = kVar.I;
                    e5d e5dVar2 = dzfVar4.j;
                    if (e5dVar2 != null) {
                        fzf.o(e5dVar2);
                        dzfVar4.j = null;
                    }
                    kVar.I = null;
                }
            } else if (dzfVar3 != null && (dzfVar3.f != kVar.getWebView().b || kVar.I.e != kVar.getWebView().getProgress())) {
                kVar.I.d(kVar.getWebView());
                return kVar.I;
            } else if (kVar.I != null && TextUtils.equals(kVar.getWebView().getUrl(), kVar.I.d)) {
                return kVar.I;
            } else {
                dzf dzfVar5 = kVar.I;
                if (dzfVar5 != null) {
                    dzfVar5.a();
                    dzf dzfVar6 = kVar.I;
                    e5d e5dVar3 = dzfVar6.j;
                    if (e5dVar3 != null) {
                        fzf.o(e5dVar3);
                        dzfVar6.j = null;
                    }
                    kVar.I = null;
                }
                dzf dzfVar7 = new dzf(kVar.P.b0);
                kVar.I = dzfVar7;
                dx0 webView2 = kVar.getWebView();
                if (!dzfVar7.b) {
                    dzfVar7.b = true;
                    dzfVar7.d = webView2.getUrl();
                    dzfVar7.e = webView2.getProgress();
                    dzfVar7.f = webView2.b;
                    dzfVar7.l = fzf.e(webView2, new czf(dzfVar7, (byte) 0));
                    ?? tLMethod = new TLMethod();
                    tLMethod.url = dzfVar7.d;
                    tLMethod.hash = 0;
                    dzfVar7.k = ConnectionsManager.getInstance(dzfVar7.a).sendRequest(tLMethod, new dra(dzfVar7, (byte) 26));
                }
                return kVar.I;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = so2.f(this.e0, this.x, this.H);
        ff0 ff0Var = this.Q;
        ff0Var.a(f2);
        ff0Var.b(so2.f(this.e0, this.x, this.H));
        this.P.invalidate();
        l lVar = this.F0;
        gb gbVar = lVar.m0;
        if (gbVar != null) {
            gbVar.setOpenProgress(f);
        }
        ay ayVar = lVar.O;
        if (ayVar != null) {
            ayVar.u();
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
            wc wcVar = this.f0;
            if (z) {
                int i = this.g0;
                int i2 = apa.k0;
                if (i != i2) {
                    this.g0 = i2;
                    wcVar.setHint(fj6.a0(null, null, 2131754344, a6a.a().a));
                }
            }
            wcVar.setVisibility(0);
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
            ofFloat.addUpdateListener(new mtf(this, (byte) 7));
            this.A0.addListener(new uqa(this, z, (byte) 15));
            this.A0.setInterpolator(i63.h);
            this.A0.setDuration(360L);
            this.A0.start();
            nm.r(new lyf(this, (byte) 0));
            lyf lyfVar = new lyf(this, (byte) 0);
            if (this.d0) {
                j = 100;
            } else {
                j = 0;
            }
            nm.i3(lyfVar, j);
        }
        gb gbVar = this.F0.m0;
        if (gbVar != null) {
            gbVar.setOpened(z);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.F0.m0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
