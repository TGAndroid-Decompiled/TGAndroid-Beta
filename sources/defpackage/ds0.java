package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ds0 extends dtc {
    public final byte W;
    public Object a0;
    public final FrameLayout b0;

    public ds0(FrameLayout frameLayout, Context context, yxb yxbVar, Object obj, byte b) {
        super(context, yxbVar);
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
                kpa kpaVar = (kpa) frameLayout;
                String currentLang = kpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    kpaVar.H.W0();
                    return;
                }
                return;
            case 1:
                ((lpa) frameLayout).o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    return;
                }
                return;
            default:
                ((ppa) frameLayout).b.c0.get(i, -1);
                ((opa) this.a0).d.T0(1.0f);
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.W) {
            case 1:
                lpa lpaVar = (lpa) this.b0;
                ctc ctcVar = lpaVar.n;
                if (lpaVar.b() && ctcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = lpaVar.L;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(hi6.M0(2131750047, null)));
                        ip2 ip2Var = new ip2(2131232586, 0);
                        ip2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
                        lpaVar.L = spannableStringBuilder;
                    }
                    ctcVar.a(-1, spannableStringBuilder);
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
                z = ((kpa) frameLayout).H.F1;
                break;
            case 1:
                z = ((lpa) frameLayout).h();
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
                kpa kpaVar = (kpa) frameLayout;
                String currentLang = kpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    kpaVar.H.W0();
                    return;
                }
                return;
            case 1:
                lpa lpaVar = (lpa) frameLayout;
                lpaVar.o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                lpaVar.s();
                return;
            default:
                ((opa) this.a0).d.T0(((ppa) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void y(int i) {
        switch (this.W) {
            case 0:
                kpa kpaVar = (kpa) this.b0;
                String currentLang = kpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    kpaVar.H.W0();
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
                int i2 = ((ppa) this.b0).b.c0.get(i, -1);
                qsa qsaVar = ((opa) this.a0).d;
                if (i2 <= 0) {
                    qsaVar.b1(8, z);
                    return;
                } else {
                    qsaVar.b1(qsaVar.y1(i2).a, z);
                    return;
                }
            default:
                super.z(i, z);
                return;
        }
    }

    public ds0(kpa kpaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = kpaVar;
    }
}
