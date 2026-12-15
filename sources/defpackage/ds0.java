package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ds0 extends htc {
    public final byte W;
    public Object a0;
    public final FrameLayout b0;

    public ds0(FrameLayout frameLayout, Context context, cyb cybVar, Object obj, byte b) {
        super(context, cybVar);
        this.W = b;
        this.b0 = frameLayout;
        this.a0 = obj;
    }

    @Override
    public final void A(int i) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                npa npaVar = (npa) frameLayout;
                String currentLang = npaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    npaVar.H.W0();
                    return;
                }
                return;
            case 1:
                ((opa) frameLayout).o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    return;
                }
                return;
            default:
                ((spa) frameLayout).b.c0.get(i, -1);
                ((rpa) this.a0).d.T0(1.0f);
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.W) {
            case 1:
                opa opaVar = (opa) this.b0;
                gtc gtcVar = opaVar.n;
                if (opaVar.b() && gtcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = opaVar.L;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(ki6.M0(2131750047, null)));
                        ip2 ip2Var = new ip2(2131232586, 0);
                        ip2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
                        opaVar.L = spannableStringBuilder;
                    }
                    gtcVar.a(-1, spannableStringBuilder);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        boolean z;
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                z = ((npa) frameLayout).H.F1;
                break;
            case 1:
                z = ((opa) frameLayout).h();
                break;
            default:
                return super.d(motionEvent);
        }
        return !z;
    }

    @Override
    public final void w(boolean z) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                npa npaVar = (npa) frameLayout;
                String currentLang = npaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    npaVar.H.W0();
                    return;
                }
                return;
            case 1:
                opa opaVar = (opa) frameLayout;
                opaVar.o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                opaVar.s();
                return;
            default:
                ((rpa) this.a0).d.T0(((spa) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void y(int i) {
        switch (this.W) {
            case 0:
                npa npaVar = (npa) this.b0;
                String currentLang = npaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    npaVar.H.W0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(int i, boolean z) {
        switch (this.W) {
            case 2:
                int i2 = ((spa) this.b0).b.c0.get(i, -1);
                tsa tsaVar = ((rpa) this.a0).d;
                if (i2 <= 0) {
                    tsaVar.b1(8, z);
                    return;
                } else {
                    tsaVar.b1(tsaVar.y1(i2).a, z);
                    return;
                }
            default:
                super.z(i, z);
                return;
        }
    }

    public ds0(npa npaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = npaVar;
    }
}
