package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class bs0 extends owc {
    public final byte W;
    public Object a0;
    public final FrameLayout b0;

    public bs0(FrameLayout frameLayout, Context context, k0c k0cVar, Object obj, byte b) {
        super(context, k0cVar);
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
                lra lraVar = (lra) frameLayout;
                String currentLang = lraVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    lraVar.I.Y0();
                    return;
                }
                return;
            case 1:
                ((mra) frameLayout).o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).V();
                    return;
                }
                return;
            default:
                ((pra) frameLayout).b.c0.get(i, -1);
                ((ora) this.a0).d.V0(1.0f);
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.W) {
            case 1:
                mra mraVar = (mra) this.b0;
                nwc nwcVar = mraVar.n;
                if (mraVar.b() && nwcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = mraVar.L;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(wi6.M0(2131750010, null)));
                        gp2 gp2Var = new gp2(2131232590, 0);
                        gp2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
                        mraVar.L = spannableStringBuilder;
                    }
                    nwcVar.a(-1, spannableStringBuilder);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean g(MotionEvent motionEvent) {
        boolean z;
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                z = ((lra) frameLayout).I.o1;
                break;
            case 1:
                z = ((mra) frameLayout).h();
                break;
            default:
                return super.g(motionEvent);
        }
        return !z;
    }

    @Override
    public final void w(boolean z) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                lra lraVar = (lra) frameLayout;
                String currentLang = lraVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    lraVar.I.Y0();
                    return;
                }
                return;
            case 1:
                mra mraVar = (mra) frameLayout;
                mraVar.o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).V();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                mraVar.s();
                return;
            default:
                ((ora) this.a0).d.V0(((pra) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void y(int i) {
        switch (this.W) {
            case 0:
                lra lraVar = (lra) this.b0;
                String currentLang = lraVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    lraVar.I.Y0();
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
                int i2 = ((pra) this.b0).b.c0.get(i, -1);
                kua kuaVar = ((ora) this.a0).d;
                if (i2 <= 0) {
                    kuaVar.d1(8, z);
                    return;
                } else {
                    kuaVar.d1(kuaVar.z1(i2).a, z);
                    return;
                }
            default:
                super.z(i, z);
                return;
        }
    }

    public bs0(lra lraVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = lraVar;
    }
}
