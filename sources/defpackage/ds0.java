package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ds0 extends crc {
    public final byte W;
    public Object a0;
    public final FrameLayout b0;

    public ds0(FrameLayout frameLayout, Context context, ewb ewbVar, Object obj, byte b) {
        super(context, ewbVar);
        this.W = b;
        this.b0 = frameLayout;
        this.a0 = obj;
    }

    @Override
    public final void b() {
        switch (this.W) {
            case 1:
                aoa aoaVar = (aoa) this.b0;
                brc brcVar = aoaVar.n;
                if (aoaVar.b() && brcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = aoaVar.L;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(jh6.M0(2131750051, null)));
                        wo2 wo2Var = new wo2(2131232586, 0);
                        wo2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
                        aoaVar.L = spannableStringBuilder;
                    }
                    brcVar.a(-1, spannableStringBuilder);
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
                z = ((zna) frameLayout).H.F1;
                break;
            case 1:
                z = ((aoa) frameLayout).h();
                break;
            default:
                return super.c(motionEvent);
        }
        return !z;
    }

    @Override
    public final void u(boolean z) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                zna znaVar = (zna) frameLayout;
                String currentLang = znaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    znaVar.H.W0();
                    return;
                }
                return;
            case 1:
                aoa aoaVar = (aoa) frameLayout;
                aoaVar.o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                aoaVar.s();
                return;
            default:
                ((coa) this.a0).d.T0(((doa) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void w(int i) {
        switch (this.W) {
            case 0:
                zna znaVar = (zna) this.b0;
                String currentLang = znaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    znaVar.H.W0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void x(int i, boolean z) {
        switch (this.W) {
            case 2:
                int i2 = ((doa) this.b0).b.c0.get(i, -1);
                era eraVar = ((coa) this.a0).d;
                if (i2 <= 0) {
                    eraVar.b1(8, z);
                    return;
                } else {
                    eraVar.b1(eraVar.y1(i2).a, z);
                    return;
                }
            default:
                super.x(i, z);
                return;
        }
    }

    @Override
    public final void y(int i) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                zna znaVar = (zna) frameLayout;
                String currentLang = znaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    znaVar.H.W0();
                    return;
                }
                return;
            case 1:
                ((aoa) frameLayout).o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    return;
                }
                return;
            default:
                ((doa) frameLayout).b.c0.get(i, -1);
                ((coa) this.a0).d.T0(1.0f);
                return;
        }
    }

    public ds0(zna znaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = znaVar;
    }
}
