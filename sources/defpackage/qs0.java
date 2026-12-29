package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class qs0 extends qjf {
    public final byte c0;
    public Object d0;
    public final FrameLayout e0;

    public qs0(FrameLayout frameLayout, Context context, ule uleVar, Object obj, byte b) {
        super(context, uleVar);
        this.c0 = b;
        this.e0 = frameLayout;
        this.d0 = obj;
    }

    @Override
    public final void A(int i) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                dqa dqaVar = (dqa) frameLayout;
                String currentLang = dqaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    dqaVar.L.Z0();
                    return;
                }
                return;
            case 1:
                ((eqa) frameLayout).o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).d0();
                    return;
                }
                return;
            default:
                ((gqa) frameLayout).b.f0.get(i, -1);
                ((nsa) ((zzf) this.d0).e).W0(1.0f);
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.c0) {
            case 1:
                eqa eqaVar = (eqa) this.e0;
                pjf pjfVar = eqaVar.n;
                if (eqaVar.b() && pjfVar != null) {
                    SpannableStringBuilder spannableStringBuilder = eqaVar.O;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(fj6.M0(2131749976, null)));
                        to2 to2Var = new to2(2131232591, 0);
                        to2Var.K = 0.8f;
                        spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
                        eqaVar.O = spannableStringBuilder;
                    }
                    pjfVar.a(-1, spannableStringBuilder);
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
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                z = ((dqa) frameLayout).L.r1;
                break;
            case 1:
                z = ((eqa) frameLayout).h();
                break;
            default:
                return super.d(motionEvent);
        }
        return !z;
    }

    @Override
    public final void w(boolean z) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                dqa dqaVar = (dqa) frameLayout;
                String currentLang = dqaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    dqaVar.L.Z0();
                    return;
                }
                return;
            case 1:
                eqa eqaVar = (eqa) frameLayout;
                eqaVar.o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).d0();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                eqaVar.s();
                return;
            default:
                ((nsa) ((zzf) this.d0).e).W0(((gqa) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void y(int i) {
        switch (this.c0) {
            case 0:
                dqa dqaVar = (dqa) this.e0;
                String currentLang = dqaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    dqaVar.L.Z0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(int i, boolean z) {
        switch (this.c0) {
            case 2:
                int i2 = ((gqa) this.e0).b.f0.get(i, -1);
                nsa nsaVar = (nsa) ((zzf) this.d0).e;
                if (i2 <= 0) {
                    nsaVar.e1(8, z);
                    return;
                } else {
                    nsaVar.e1(nsaVar.A1(i2).a, z);
                    return;
                }
            default:
                super.z(i, z);
                return;
        }
    }

    public qs0(dqa dqaVar, Context context) {
        super(context, null);
        this.c0 = (byte) 0;
        this.e0 = dqaVar;
    }
}
