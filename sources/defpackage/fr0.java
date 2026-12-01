package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class fr0 extends boc {
    public final byte W;
    public Object a0;
    public final FrameLayout b0;

    public fr0(FrameLayout frameLayout, Context context, Object obj, byte b) {
        super(context, null);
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
                bla blaVar = (bla) frameLayout;
                String currentLang = blaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    blaVar.H.S0();
                    return;
                }
                return;
            case 1:
                ((cla) frameLayout).l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    return;
                }
                return;
            default:
                ((fla) frameLayout).b.c0.get(i, -1);
                ((ela) this.a0).d.P0(1.0f);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.W) {
            case 1:
                cla claVar = (cla) this.b0;
                aoc aocVar = claVar.n;
                if (claVar.b() && aocVar != null) {
                    SpannableStringBuilder spannableStringBuilder = claVar.K;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(ue6.M0(2131750049, null)));
                        zn2 zn2Var = new zn2(2131232580, 0);
                        zn2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
                        claVar.K = spannableStringBuilder;
                    }
                    aocVar.a(-1, spannableStringBuilder);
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
                z = ((bla) frameLayout).H.F1;
                break;
            case 1:
                z = ((cla) frameLayout).g();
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
                bla blaVar = (bla) frameLayout;
                String currentLang = blaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    blaVar.H.S0();
                    return;
                }
                return;
            case 1:
                cla claVar = (cla) frameLayout;
                claVar.l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                claVar.p();
                return;
            default:
                ((ela) this.a0).d.P0(((fla) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void y(int i) {
        switch (this.W) {
            case 0:
                bla blaVar = (bla) this.b0;
                String currentLang = blaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    blaVar.H.S0();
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
                int i2 = ((fla) this.b0).b.c0.get(i, -1);
                foa foaVar = ((ela) this.a0).d;
                if (i2 <= 0) {
                    foaVar.X0(8, z);
                    return;
                } else {
                    foaVar.X0(foaVar.t1(i2).a, z);
                    return;
                }
            default:
                super.z(i, z);
                return;
        }
    }

    public fr0(bla blaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = blaVar;
    }
}
