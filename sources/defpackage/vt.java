package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class vt extends u2d {
    public final o C0;

    public vt(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override
    public final h3d getInstantViewLoader() {
        m mVar = this.C0.v0[0];
        if (!mVar.e()) {
            h3d h3dVar = mVar.F;
            if (h3dVar != null) {
                h3dVar.a();
                h3d h3dVar2 = mVar.F;
                TLRPC.TL_webPage tL_webPage = h3dVar2.j;
                if (tL_webPage != null) {
                    j3d.o(tL_webPage);
                    h3dVar2.j = null;
                }
                mVar.F = null;
                return null;
            }
        } else {
            yv0 webView = mVar.getWebView();
            h3d h3dVar3 = mVar.F;
            if (webView == null) {
                if (h3dVar3 != null) {
                    h3dVar3.a();
                    h3d h3dVar4 = mVar.F;
                    TLRPC.TL_webPage tL_webPage2 = h3dVar4.j;
                    if (tL_webPage2 != null) {
                        j3d.o(tL_webPage2);
                        h3dVar4.j = null;
                    }
                    mVar.F = null;
                }
            } else if (h3dVar3 != null && (h3dVar3.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                mVar.F.d(mVar.getWebView());
                return mVar.F;
            } else if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                return mVar.F;
            } else {
                h3d h3dVar5 = mVar.F;
                if (h3dVar5 != null) {
                    h3dVar5.a();
                    h3d h3dVar6 = mVar.F;
                    TLRPC.TL_webPage tL_webPage3 = h3dVar6.j;
                    if (tL_webPage3 != null) {
                        j3d.o(tL_webPage3);
                        h3dVar6.j = null;
                    }
                    mVar.F = null;
                }
                h3d h3dVar7 = new h3d(mVar.M.Y);
                mVar.F = h3dVar7;
                yv0 webView2 = mVar.getWebView();
                if (!h3dVar7.b) {
                    h3dVar7.b = true;
                    h3dVar7.d = webView2.getUrl();
                    h3dVar7.e = webView2.getProgress();
                    h3dVar7.f = webView2.b;
                    h3dVar7.l = j3d.e(webView2, new g3d(h3dVar7, (byte) 0));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = h3dVar7.d;
                    tL_messages_getWebPage.hash = 0;
                    h3dVar7.k = ConnectionsManager.getInstance(h3dVar7.a).sendRequest(tL_messages_getWebPage, new ru9(h3dVar7, (byte) 27));
                }
                return mVar.F;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = yn2.f(this.b0, this.x, this.E);
        qd0 qd0Var = this.N;
        qd0Var.a(f2);
        qd0Var.b(yn2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        eb ebVar = oVar.j0;
        if (ebVar != null) {
            ebVar.setOpenProgress(f);
        }
        rw rwVar = oVar.L;
        if (rwVar != null) {
            rwVar.u();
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
            jt0 jt0Var = this.c0;
            if (z) {
                int i = this.d0;
                int i2 = vja.m0;
                if (i != i2) {
                    this.d0 = i2;
                    jt0Var.setHint(ve6.a0(null, null, 2131754344, u0a.a().a));
                }
            }
            jt0Var.setVisibility(0);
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
            ofFloat.addUpdateListener(new y1c(this, (byte) 25));
            this.x0.addListener(new c6a((byte) 18, this, z));
            this.x0.setInterpolator(q53.h);
            this.x0.setDuration(360L);
            this.x0.start();
            gl.r(new n2d(this, (byte) 0));
            n2d n2dVar = new n2d(this, (byte) 0);
            if (this.a0) {
                j = 100;
            } else {
                j = 0;
            }
            gl.e3(n2dVar, j);
        }
        eb ebVar = this.C0.j0;
        if (ebVar != null) {
            ebVar.setOpened(z);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}
