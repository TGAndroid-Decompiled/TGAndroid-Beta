package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ot0 extends fpe {
    public final byte c0;
    public Object d0;
    public final FrameLayout e0;

    public ot0(FrameLayout frameLayout, Context context, krd krdVar, Object obj, byte b) {
        super(context, krdVar);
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
                tya tyaVar = (tya) frameLayout;
                String currentLang = tyaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    tyaVar.L.Y0();
                    return;
                }
                return;
            case 1:
                ((uya) frameLayout).o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).c0();
                    return;
                }
                return;
            default:
                ((xya) frameLayout).b.f0.get(i, -1);
                ((wya) this.d0).d.V0(1.0f);
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.c0) {
            case 1:
                uya uyaVar = (uya) this.e0;
                epe epeVar = uyaVar.n;
                if (uyaVar.b() && epeVar != null) {
                    SpannableStringBuilder spannableStringBuilder = uyaVar.O;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(qo6.M0(2131749976, null)));
                        hr2 hr2Var = new hr2(2131232591, 0);
                        hr2Var.K = 0.8f;
                        spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
                        uyaVar.O = spannableStringBuilder;
                    }
                    epeVar.a(-1, spannableStringBuilder);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean f(MotionEvent motionEvent) {
        boolean z;
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                z = ((tya) frameLayout).L.r1;
                break;
            case 1:
                z = ((uya) frameLayout).h();
                break;
            default:
                return super.f(motionEvent);
        }
        return !z;
    }

    @Override
    public final void v(boolean z) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                tya tyaVar = (tya) frameLayout;
                String currentLang = tyaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    tyaVar.L.Y0();
                    return;
                }
                return;
            case 1:
                uya uyaVar = (uya) frameLayout;
                uyaVar.o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).c0();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                uyaVar.s();
                return;
            default:
                ((wya) this.d0).d.V0(((xya) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void x(int i) {
        switch (this.c0) {
            case 0:
                tya tyaVar = (tya) this.e0;
                String currentLang = tyaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    tyaVar.L.Y0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void y(int i, boolean z) {
        switch (this.c0) {
            case 2:
                int i2 = ((xya) this.e0).b.f0.get(i, -1);
                s1b s1bVar = ((wya) this.d0).d;
                if (i2 <= 0) {
                    s1bVar.d1(8, z);
                    return;
                } else {
                    s1bVar.d1(s1bVar.z1(i2).a, z);
                    return;
                }
            default:
                super.y(i, z);
                return;
        }
    }

    public ot0(tya tyaVar, Context context) {
        super(context, null);
        this.c0 = (byte) 0;
        this.e0 = tyaVar;
    }
}
