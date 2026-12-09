package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class cs0 extends mrc {
    public final byte W;
    public Object a0;
    public final FrameLayout b0;

    public cs0(FrameLayout frameLayout, Context context, iwb iwbVar, Object obj, byte b) {
        super(context, iwbVar);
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
                foa foaVar = (foa) frameLayout;
                String currentLang = foaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    foaVar.H.W0();
                    return;
                }
                return;
            case 1:
                ((goa) frameLayout).o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    return;
                }
                return;
            default:
                ((koa) frameLayout).b.c0.get(i, -1);
                ((joa) this.a0).d.T0(1.0f);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.W) {
            case 1:
                goa goaVar = (goa) this.b0;
                lrc lrcVar = goaVar.n;
                if (goaVar.b() && lrcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = goaVar.L;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(kh6.M0(2131750050, null)));
                        wo2 wo2Var = new wo2(2131232586, 0);
                        wo2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
                        goaVar.L = spannableStringBuilder;
                    }
                    lrcVar.a(-1, spannableStringBuilder);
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
                z = ((foa) frameLayout).H.F1;
                break;
            case 1:
                z = ((goa) frameLayout).h();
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
                foa foaVar = (foa) frameLayout;
                String currentLang = foaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    foaVar.H.W0();
                    return;
                }
                return;
            case 1:
                goa goaVar = (goa) frameLayout;
                goaVar.o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                goaVar.s();
                return;
            default:
                ((joa) this.a0).d.T0(((koa) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void y(int i) {
        switch (this.W) {
            case 0:
                foa foaVar = (foa) this.b0;
                String currentLang = foaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    foaVar.H.W0();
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
                int i2 = ((koa) this.b0).b.c0.get(i, -1);
                kra kraVar = ((joa) this.a0).d;
                if (i2 <= 0) {
                    kraVar.b1(8, z);
                    return;
                } else {
                    kraVar.b1(kraVar.y1(i2).a, z);
                    return;
                }
            default:
                super.z(i, z);
                return;
        }
    }

    public cs0(foa foaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = foaVar;
    }
}
