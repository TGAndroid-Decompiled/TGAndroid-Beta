package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class sr0 extends mqc {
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
                ana anaVar = (ana) this.b0;
                lqc lqcVar = anaVar.n;
                if (anaVar.b() && lqcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = anaVar.K;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(ag6.M0(2131750049, null)));
                        no2 no2Var = new no2(2131232584, 0);
                        no2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
                        anaVar.K = spannableStringBuilder;
                    }
                    lqcVar.a(-1, spannableStringBuilder);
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
                z = ((zma) frameLayout).H.F1;
                break;
            case 1:
                z = ((ana) frameLayout).h();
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
                zma zmaVar = (zma) frameLayout;
                String currentLang = zmaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    zmaVar.H.W0();
                    return;
                }
                return;
            case 1:
                ana anaVar = (ana) frameLayout;
                anaVar.n();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                anaVar.r();
                return;
            default:
                ((cna) this.a0).d.T0(((dna) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void x(int i) {
        switch (this.W) {
            case 0:
                zma zmaVar = (zma) this.b0;
                String currentLang = zmaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    zmaVar.H.W0();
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
                int i2 = ((dna) this.b0).b.c0.get(i, -1);
                bqa bqaVar = ((cna) this.a0).d;
                if (i2 <= 0) {
                    bqaVar.b1(8, z);
                    return;
                } else {
                    bqaVar.b1(bqaVar.y1(i2).a, z);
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
                zma zmaVar = (zma) frameLayout;
                String currentLang = zmaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    zmaVar.H.W0();
                    return;
                }
                return;
            case 1:
                ((ana) frameLayout).n();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    return;
                }
                return;
            default:
                ((dna) frameLayout).b.c0.get(i, -1);
                ((cna) this.a0).d.T0(1.0f);
                return;
        }
    }

    public sr0(zma zmaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = zmaVar;
    }
}
