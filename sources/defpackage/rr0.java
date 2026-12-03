package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class rr0 extends voc {
    public final byte W;
    public Object a0;
    public final FrameLayout b0;

    public rr0(FrameLayout frameLayout, Context context, Object obj, byte b) {
        super(context, null);
        this.W = b;
        this.b0 = frameLayout;
        this.a0 = obj;
    }

    @Override
    public final void b() {
        switch (this.W) {
            case 1:
                qla qlaVar = (qla) this.b0;
                uoc uocVar = qlaVar.n;
                if (qlaVar.b() && uocVar != null) {
                    SpannableStringBuilder spannableStringBuilder = qlaVar.K;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(of6.M0(2131750049, null)));
                        mo2 mo2Var = new mo2(2131232580, 0);
                        mo2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
                        qlaVar.K = spannableStringBuilder;
                    }
                    uocVar.a(-1, spannableStringBuilder);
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
                z = ((pla) frameLayout).H.F1;
                break;
            case 1:
                z = ((qla) frameLayout).g();
                break;
            default:
                return super.c(motionEvent);
        }
        return !z;
    }

    @Override
    public final void v(boolean z) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                pla plaVar = (pla) frameLayout;
                String currentLang = plaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    plaVar.H.S0();
                    return;
                }
                return;
            case 1:
                qla qlaVar = (qla) frameLayout;
                qlaVar.l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                qlaVar.p();
                return;
            default:
                ((sla) this.a0).d.P0(((tla) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void x(int i) {
        switch (this.W) {
            case 0:
                pla plaVar = (pla) this.b0;
                String currentLang = plaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    plaVar.H.S0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void y(int i, boolean z) {
        switch (this.W) {
            case 2:
                int i2 = ((tla) this.b0).b.c0.get(i, -1);
                toa toaVar = ((sla) this.a0).d;
                if (i2 <= 0) {
                    toaVar.X0(8, z);
                    return;
                } else {
                    toaVar.X0(toaVar.t1(i2).a, z);
                    return;
                }
            default:
                super.y(i, z);
                return;
        }
    }

    @Override
    public final void z(int i) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                pla plaVar = (pla) frameLayout;
                String currentLang = plaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    plaVar.H.S0();
                    return;
                }
                return;
            case 1:
                ((qla) frameLayout).l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    return;
                }
                return;
            default:
                ((tla) frameLayout).b.c0.get(i, -1);
                ((sla) this.a0).d.P0(1.0f);
                return;
        }
    }

    public rr0(pla plaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = plaVar;
    }
}
