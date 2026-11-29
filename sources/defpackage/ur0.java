package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ur0 extends xlc {
    public final byte W;
    public Object a0;
    public final FrameLayout b0;

    public ur0(FrameLayout frameLayout, Context context, Object obj, byte b) {
        super(context, null);
        this.W = b;
        this.b0 = frameLayout;
        this.a0 = obj;
    }

    @Override
    public final void A(int i, boolean z) {
        switch (this.W) {
            case 2:
                int i2 = ((aja) this.b0).b.c0.get(i, -1);
                zla zlaVar = ((zia) this.a0).d;
                if (i2 <= 0) {
                    zlaVar.X0(8, z);
                    return;
                } else {
                    zlaVar.X0(zlaVar.t1(i2).a, z);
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
                wia wiaVar = (wia) frameLayout;
                String currentLang = wiaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    wiaVar.H.S0();
                    return;
                }
                return;
            case 1:
                ((xia) frameLayout).l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).V();
                    return;
                }
                return;
            default:
                ((aja) frameLayout).b.c0.get(i, -1);
                ((zia) this.a0).d.P0(1.0f);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.W) {
            case 1:
                xia xiaVar = (xia) this.b0;
                wlc wlcVar = xiaVar.n;
                if (xiaVar.b() && wlcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = xiaVar.K;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(nd6.M0(2131750025, null)));
                        do2 do2Var = new do2(2131232577, 0);
                        do2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
                        xiaVar.K = spannableStringBuilder;
                    }
                    wlcVar.a(-1, spannableStringBuilder);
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
                z = ((wia) frameLayout).H.F1;
                break;
            case 1:
                z = ((xia) frameLayout).g();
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
                wia wiaVar = (wia) frameLayout;
                String currentLang = wiaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    wiaVar.H.S0();
                    return;
                }
                return;
            case 1:
                xia xiaVar = (xia) frameLayout;
                xiaVar.l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).V();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                xiaVar.p();
                return;
            default:
                ((zia) this.a0).d.P0(((aja) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void z(int i) {
        switch (this.W) {
            case 0:
                wia wiaVar = (wia) this.b0;
                String currentLang = wiaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    wiaVar.H.S0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    public ur0(wia wiaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = wiaVar;
    }
}
