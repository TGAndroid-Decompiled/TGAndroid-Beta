package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ds0 extends ftc {
    public final byte W;
    public Object a0;
    public final FrameLayout b0;

    public ds0(FrameLayout frameLayout, Context context, ayb aybVar, Object obj, byte b) {
        super(context, aybVar);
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
                lpa lpaVar = (lpa) frameLayout;
                String currentLang = lpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    lpaVar.H.W0();
                    return;
                }
                return;
            case 1:
                ((mpa) frameLayout).o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    return;
                }
                return;
            default:
                ((qpa) frameLayout).b.c0.get(i, -1);
                ((ppa) this.a0).d.T0(1.0f);
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.W) {
            case 1:
                mpa mpaVar = (mpa) this.b0;
                etc etcVar = mpaVar.n;
                if (mpaVar.b() && etcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = mpaVar.L;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(ii6.M0(2131750047, null)));
                        ip2 ip2Var = new ip2(2131232586, 0);
                        ip2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
                        mpaVar.L = spannableStringBuilder;
                    }
                    etcVar.a(-1, spannableStringBuilder);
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
                z = ((lpa) frameLayout).H.F1;
                break;
            case 1:
                z = ((mpa) frameLayout).h();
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
                lpa lpaVar = (lpa) frameLayout;
                String currentLang = lpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    lpaVar.H.W0();
                    return;
                }
                return;
            case 1:
                mpa mpaVar = (mpa) frameLayout;
                mpaVar.o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                mpaVar.s();
                return;
            default:
                ((ppa) this.a0).d.T0(((qpa) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void y(int i) {
        switch (this.W) {
            case 0:
                lpa lpaVar = (lpa) this.b0;
                String currentLang = lpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    lpaVar.H.W0();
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
                int i2 = ((qpa) this.b0).b.c0.get(i, -1);
                rsa rsaVar = ((ppa) this.a0).d;
                if (i2 <= 0) {
                    rsaVar.b1(8, z);
                    return;
                } else {
                    rsaVar.b1(rsaVar.y1(i2).a, z);
                    return;
                }
            default:
                super.z(i, z);
                return;
        }
    }

    public ds0(lpa lpaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = lpaVar;
    }
}
