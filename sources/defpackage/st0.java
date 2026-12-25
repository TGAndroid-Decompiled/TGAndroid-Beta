package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class st0 extends o4d {
    public final byte c0;
    public Object d0;
    public final FrameLayout e0;

    public st0(FrameLayout frameLayout, Context context, z6c z6cVar, Object obj, byte b) {
        super(context, z6cVar);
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
                cya cyaVar = (cya) frameLayout;
                String currentLang = cyaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    cyaVar.L.Y0();
                    return;
                }
                return;
            case 1:
                ((dya) frameLayout).o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).c0();
                    return;
                }
                return;
            default:
                ((gya) frameLayout).b.f0.get(i, -1);
                ((fya) this.d0).d.V0(1.0f);
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.c0) {
            case 1:
                dya dyaVar = (dya) this.e0;
                n4d n4dVar = dyaVar.n;
                if (dyaVar.b() && n4dVar != null) {
                    SpannableStringBuilder spannableStringBuilder = dyaVar.O;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(uo6.M0(2131749976, null)));
                        nr2 nr2Var = new nr2(2131232591, 0);
                        nr2Var.K = 0.8f;
                        spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
                        dyaVar.O = spannableStringBuilder;
                    }
                    n4dVar.a(-1, spannableStringBuilder);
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
                z = ((cya) frameLayout).L.r1;
                break;
            case 1:
                z = ((dya) frameLayout).h();
                break;
            default:
                return super.f(motionEvent);
        }
        return !z;
    }

    @Override
    public final void w(boolean z) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                cya cyaVar = (cya) frameLayout;
                String currentLang = cyaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    cyaVar.L.Y0();
                    return;
                }
                return;
            case 1:
                dya dyaVar = (dya) frameLayout;
                dyaVar.o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).c0();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                dyaVar.s();
                return;
            default:
                ((fya) this.d0).d.V0(((gya) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void y(int i) {
        switch (this.c0) {
            case 0:
                cya cyaVar = (cya) this.e0;
                String currentLang = cyaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    cyaVar.L.Y0();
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
                int i2 = ((gya) this.e0).b.f0.get(i, -1);
                a1b a1bVar = ((fya) this.d0).d;
                if (i2 <= 0) {
                    a1bVar.d1(8, z);
                    return;
                } else {
                    a1bVar.d1(a1bVar.z1(i2).a, z);
                    return;
                }
            default:
                super.z(i, z);
                return;
        }
    }

    public st0(cya cyaVar, Context context) {
        super(context, null);
        this.c0 = (byte) 0;
        this.e0 = cyaVar;
    }
}
