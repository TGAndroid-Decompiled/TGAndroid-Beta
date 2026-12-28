package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class fv extends uuf {
    public final l F0;

    public fv(l lVar, Activity activity) {
        super(activity);
        this.F0 = lVar;
    }

    @Override
    public final hvf getInstantViewLoader() {
        k kVar = this.F0.y0[0];
        if (!kVar.e()) {
            hvf hvfVar = kVar.I;
            if (hvfVar != null) {
                hvfVar.a();
                hvf hvfVar2 = kVar.I;
                k2d k2dVar = hvfVar2.j;
                if (k2dVar != null) {
                    jvf.o(k2dVar);
                    hvfVar2.j = null;
                }
                kVar.I = null;
                return null;
            }
        } else {
            cx0 webView = kVar.getWebView();
            hvf hvfVar3 = kVar.I;
            if (webView == null) {
                if (hvfVar3 != null) {
                    hvfVar3.a();
                    hvf hvfVar4 = kVar.I;
                    k2d k2dVar2 = hvfVar4.j;
                    if (k2dVar2 != null) {
                        jvf.o(k2dVar2);
                        hvfVar4.j = null;
                    }
                    kVar.I = null;
                }
            } else if (hvfVar3 != null && (hvfVar3.f != kVar.getWebView().b || kVar.I.e != kVar.getWebView().getProgress())) {
                kVar.I.d(kVar.getWebView());
                return kVar.I;
            } else if (kVar.I != null && TextUtils.equals(kVar.getWebView().getUrl(), kVar.I.d)) {
                return kVar.I;
            } else {
                hvf hvfVar5 = kVar.I;
                if (hvfVar5 != null) {
                    hvfVar5.a();
                    hvf hvfVar6 = kVar.I;
                    k2d k2dVar3 = hvfVar6.j;
                    if (k2dVar3 != null) {
                        jvf.o(k2dVar3);
                        hvfVar6.j = null;
                    }
                    kVar.I = null;
                }
                hvf hvfVar7 = new hvf(kVar.P.b0);
                kVar.I = hvfVar7;
                cx0 webView2 = kVar.getWebView();
                if (!hvfVar7.b) {
                    hvfVar7.b = true;
                    hvfVar7.d = webView2.getUrl();
                    hvfVar7.e = webView2.getProgress();
                    hvfVar7.f = webView2.b;
                    hvfVar7.l = jvf.e(webView2, new fvf(hvfVar7, (byte) 0));
                    ?? tLMethod = new TLMethod();
                    tLMethod.url = hvfVar7.d;
                    tLMethod.hash = 0;
                    hvfVar7.k = ConnectionsManager.getInstance(hvfVar7.a).sendRequest(tLMethod, new kpa(hvfVar7, (byte) 26));
                }
                return kVar.I;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = ro2.f(this.e0, this.x, this.H);
        ff0 ff0Var = this.Q;
        ff0Var.a(f2);
        ff0Var.b(ro2.f(this.e0, this.x, this.H));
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
                int i2 = fna.k0;
                if (i != i2) {
                    this.g0 = i2;
                    wcVar.setHint(ki6.a0(null, null, 2131754344, f4a.a().a));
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
            ofFloat.addUpdateListener(new spf(this, (byte) 7));
            this.A0.addListener(new bpa(this, z, (byte) 15));
            this.A0.setInterpolator(h63.h);
            this.A0.setDuration(360L);
            this.A0.start();
            nm.r(new ouf(this, (byte) 0));
            ouf oufVar = new ouf(this, (byte) 0);
            if (this.d0) {
                j = 100;
            } else {
                j = 0;
            }
            nm.i3(oufVar, j);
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
