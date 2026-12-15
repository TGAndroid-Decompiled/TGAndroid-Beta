package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ds0 extends vsc {
    public final byte W;
    public Object a0;
    public final FrameLayout b0;

    public ds0(FrameLayout frameLayout, Context context, rxb rxbVar, Object obj, byte b) {
        super(context, rxbVar);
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
                hpa hpaVar = (hpa) frameLayout;
                String currentLang = hpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    hpaVar.H.W0();
                    return;
                }
                return;
            case 1:
                ((ipa) frameLayout).o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    return;
                }
                return;
            default:
                ((mpa) frameLayout).b.c0.get(i, -1);
                ((lpa) this.a0).d.T0(1.0f);
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.W) {
            case 1:
                ipa ipaVar = (ipa) this.b0;
                usc uscVar = ipaVar.n;
                if (ipaVar.b() && uscVar != null) {
                    SpannableStringBuilder spannableStringBuilder = ipaVar.L;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(fi6.M0(2131750047, null)));
                        ip2 ip2Var = new ip2(2131232586, 0);
                        ip2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
                        ipaVar.L = spannableStringBuilder;
                    }
                    uscVar.a(-1, spannableStringBuilder);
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
                z = ((hpa) frameLayout).H.F1;
                break;
            case 1:
                z = ((ipa) frameLayout).h();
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
                hpa hpaVar = (hpa) frameLayout;
                String currentLang = hpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    hpaVar.H.W0();
                    return;
                }
                return;
            case 1:
                ipa ipaVar = (ipa) frameLayout;
                ipaVar.o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                ipaVar.s();
                return;
            default:
                ((lpa) this.a0).d.T0(((mpa) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void y(int i) {
        switch (this.W) {
            case 0:
                hpa hpaVar = (hpa) this.b0;
                String currentLang = hpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    hpaVar.H.W0();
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
                int i2 = ((mpa) this.b0).b.c0.get(i, -1);
                nsa nsaVar = ((lpa) this.a0).d;
                if (i2 <= 0) {
                    nsaVar.b1(8, z);
                    return;
                } else {
                    nsaVar.b1(nsaVar.y1(i2).a, z);
                    return;
                }
            default:
                super.z(i, z);
                return;
        }
    }

    public ds0(hpa hpaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = hpaVar;
    }
}
