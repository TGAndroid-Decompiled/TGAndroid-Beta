package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class qs0 extends tff {
    public final byte c0;
    public Object d0;
    public final FrameLayout e0;

    public qs0(FrameLayout frameLayout, Context context, wie wieVar, Object obj, byte b) {
        super(context, wieVar);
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
                koa koaVar = (koa) frameLayout;
                String currentLang = koaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    koaVar.L.Z0();
                    return;
                }
                return;
            case 1:
                ((loa) frameLayout).o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).d0();
                    return;
                }
                return;
            default:
                ((noa) frameLayout).b.f0.get(i, -1);
                ((uqa) ((ewf) this.d0).e).W0(1.0f);
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.c0) {
            case 1:
                loa loaVar = (loa) this.e0;
                sff sffVar = loaVar.n;
                if (loaVar.b() && sffVar != null) {
                    SpannableStringBuilder spannableStringBuilder = loaVar.O;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(ki6.M0(2131749976, null)));
                        so2 so2Var = new so2(2131232591, 0);
                        so2Var.K = 0.8f;
                        spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
                        loaVar.O = spannableStringBuilder;
                    }
                    sffVar.a(-1, spannableStringBuilder);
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
                z = ((koa) frameLayout).L.r1;
                break;
            case 1:
                z = ((loa) frameLayout).h();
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
                koa koaVar = (koa) frameLayout;
                String currentLang = koaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    koaVar.L.Z0();
                    return;
                }
                return;
            case 1:
                loa loaVar = (loa) frameLayout;
                loaVar.o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).d0();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                loaVar.s();
                return;
            default:
                ((uqa) ((ewf) this.d0).e).W0(((noa) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void y(int i) {
        switch (this.c0) {
            case 0:
                koa koaVar = (koa) this.e0;
                String currentLang = koaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    koaVar.L.Z0();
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
                int i2 = ((noa) this.e0).b.f0.get(i, -1);
                uqa uqaVar = (uqa) ((ewf) this.d0).e;
                if (i2 <= 0) {
                    uqaVar.e1(8, z);
                    return;
                } else {
                    uqaVar.e1(uqaVar.A1(i2).a, z);
                    return;
                }
            default:
                super.z(i, z);
                return;
        }
    }

    public qs0(koa koaVar, Context context) {
        super(context, null);
        this.c0 = (byte) 0;
        this.e0 = koaVar;
    }
}
