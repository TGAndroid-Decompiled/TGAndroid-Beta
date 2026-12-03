package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class sr0 extends woc {
    public final byte W;
    public Object a0;
    public final FrameLayout b0;

    public sr0(FrameLayout frameLayout, Context context, Object obj, byte b) {
        super(context, null);
        this.W = b;
        this.b0 = frameLayout;
        this.a0 = obj;
    }

    @Override
    public final void b() {
        switch (this.W) {
            case 1:
                sla slaVar = (sla) this.b0;
                voc vocVar = slaVar.n;
                if (slaVar.b() && vocVar != null) {
                    SpannableStringBuilder spannableStringBuilder = slaVar.K;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(qf6.M0(2131750049, null)));
                        no2 no2Var = new no2(2131232580, 0);
                        no2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
                        slaVar.K = spannableStringBuilder;
                    }
                    vocVar.a(-1, spannableStringBuilder);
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
                z = ((rla) frameLayout).H.F1;
                break;
            case 1:
                z = ((sla) frameLayout).h();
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
                rla rlaVar = (rla) frameLayout;
                String currentLang = rlaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    rlaVar.H.W0();
                    return;
                }
                return;
            case 1:
                sla slaVar = (sla) frameLayout;
                slaVar.n();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                slaVar.r();
                return;
            default:
                ((ula) this.a0).d.T0(((vla) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void x(int i) {
        switch (this.W) {
            case 0:
                rla rlaVar = (rla) this.b0;
                String currentLang = rlaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    rlaVar.H.W0();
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
                int i2 = ((vla) this.b0).b.c0.get(i, -1);
                uoa uoaVar = ((ula) this.a0).d;
                if (i2 <= 0) {
                    uoaVar.b1(8, z);
                    return;
                } else {
                    uoaVar.b1(uoaVar.y1(i2).a, z);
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
                rla rlaVar = (rla) frameLayout;
                String currentLang = rlaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    rlaVar.H.W0();
                    return;
                }
                return;
            case 1:
                ((sla) frameLayout).n();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    return;
                }
                return;
            default:
                ((vla) frameLayout).b.c0.get(i, -1);
                ((ula) this.a0).d.T0(1.0f);
                return;
        }
    }

    public sr0(rla rlaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = rlaVar;
    }
}
