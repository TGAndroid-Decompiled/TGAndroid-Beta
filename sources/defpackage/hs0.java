package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class hs0 extends urf {
    public final byte c0;
    public Object d0;
    public final FrameLayout e0;

    public hs0(FrameLayout frameLayout, Context context, wue wueVar, Object obj, byte b) {
        super(context, wueVar);
        this.c0 = b;
        this.e0 = frameLayout;
        this.d0 = obj;
    }

    @Override
    public final void b() {
        switch (this.c0) {
            case 1:
                sja sjaVar = (sja) this.e0;
                trf trfVar = sjaVar.n;
                if (sjaVar.b() && trfVar != null) {
                    SpannableStringBuilder spannableStringBuilder = sjaVar.O;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(rf6.M0(2131749976, null)));
                        fn2 fn2Var = new fn2(2131232591, 0);
                        fn2Var.K = 0.8f;
                        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
                        sjaVar.O = spannableStringBuilder;
                    }
                    trfVar.a(-1, spannableStringBuilder);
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
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                z = ((rja) frameLayout).L.r1;
                break;
            case 1:
                z = ((sja) frameLayout).h();
                break;
            default:
                return super.c(motionEvent);
        }
        return !z;
    }

    @Override
    public final void u(boolean z) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                rja rjaVar = (rja) frameLayout;
                String currentLang = rjaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    rjaVar.L.Z0();
                    return;
                }
                return;
            case 1:
                sja sjaVar = (sja) frameLayout;
                sjaVar.o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).g0();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                sjaVar.s();
                return;
            default:
                ((tla) ((sca) this.d0).e).W0(((uja) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void w(int i) {
        switch (this.c0) {
            case 0:
                rja rjaVar = (rja) this.e0;
                String currentLang = rjaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    rjaVar.L.Z0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void x(int i, boolean z) {
        switch (this.c0) {
            case 2:
                int i2 = ((uja) this.e0).b.f0.get(i, -1);
                tla tlaVar = (tla) ((sca) this.d0).e;
                if (i2 <= 0) {
                    tlaVar.e1(8, z);
                    return;
                } else {
                    tlaVar.e1(tlaVar.A1(i2).a, z);
                    return;
                }
            default:
                super.x(i, z);
                return;
        }
    }

    @Override
    public final void y(int i) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                rja rjaVar = (rja) frameLayout;
                String currentLang = rjaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    rjaVar.L.Z0();
                    return;
                }
                return;
            case 1:
                ((sja) frameLayout).o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).g0();
                    return;
                }
                return;
            default:
                ((uja) frameLayout).b.f0.get(i, -1);
                ((tla) ((sca) this.d0).e).W0(1.0f);
                return;
        }
    }

    public hs0(rja rjaVar, Context context) {
        super(context, null);
        this.c0 = (byte) 0;
        this.e0 = rjaVar;
    }
}
