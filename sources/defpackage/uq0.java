package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class uq0 extends mlc {
    public final byte W;
    public Object a0;
    public final FrameLayout b0;

    public uq0(FrameLayout frameLayout, Context context, Object obj, byte b) {
        super(context, null);
        this.W = b;
        this.b0 = frameLayout;
        this.a0 = obj;
    }

    @Override
    public final void A(int i, boolean z) {
        switch (this.W) {
            case 2:
                int i2 = ((tia) this.b0).b.c0.get(i, -1);
                sla slaVar = ((sia) this.a0).d;
                if (i2 <= 0) {
                    slaVar.X0(8, z);
                    return;
                } else {
                    slaVar.X0(slaVar.t1(i2).a, z);
                    return;
                }
            default:
                super.A(i, z);
                return;
        }
    }

    @Override
    public final void B(int i) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                oia oiaVar = (oia) frameLayout;
                String currentLang = oiaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    oiaVar.H.S0();
                    return;
                }
                return;
            case 1:
                ((pia) frameLayout).l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).U();
                    return;
                }
                return;
            default:
                ((tia) frameLayout).b.c0.get(i, -1);
                ((sia) this.a0).d.P0(1.0f);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.W) {
            case 1:
                pia piaVar = (pia) this.b0;
                llc llcVar = piaVar.n;
                if (piaVar.b() && llcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = piaVar.K;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(sc6.M0(2131750049, null)));
                        fn2 fn2Var = new fn2(2131232579, 0);
                        fn2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
                        piaVar.K = spannableStringBuilder;
                    }
                    llcVar.a(-1, spannableStringBuilder);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        boolean z;
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                z = ((oia) frameLayout).H.F1;
                break;
            case 1:
                z = ((pia) frameLayout).g();
                break;
            default:
                return super.c(motionEvent);
        }
        return !z;
    }

    @Override
    public final void x(boolean z) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                oia oiaVar = (oia) frameLayout;
                String currentLang = oiaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    oiaVar.H.S0();
                    return;
                }
                return;
            case 1:
                pia piaVar = (pia) frameLayout;
                piaVar.l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).U();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                piaVar.p();
                return;
            default:
                ((sia) this.a0).d.P0(((tia) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void z(int i) {
        switch (this.W) {
            case 0:
                oia oiaVar = (oia) this.b0;
                String currentLang = oiaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    oiaVar.H.S0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    public uq0(oia oiaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = oiaVar;
    }
}
