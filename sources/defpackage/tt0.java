package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class tt0 extends z5d {
    public final byte c0;
    public Object d0;
    public final FrameLayout e0;

    public tt0(FrameLayout frameLayout, Context context, h8c h8cVar, Object obj, byte b) {
        super(context, h8cVar);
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
                cza czaVar = (cza) frameLayout;
                String currentLang = czaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    czaVar.L.Y0();
                    return;
                }
                return;
            case 1:
                ((dza) frameLayout).o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).c0();
                    return;
                }
                return;
            default:
                ((gza) frameLayout).b.f0.get(i, -1);
                ((fza) this.d0).d.V0(1.0f);
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.c0) {
            case 1:
                dza dzaVar = (dza) this.e0;
                y5d y5dVar = dzaVar.n;
                if (dzaVar.b() && y5dVar != null) {
                    SpannableStringBuilder spannableStringBuilder = dzaVar.O;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(xo6.M0(2131749977, null)));
                        pr2 pr2Var = new pr2(2131232591, 0);
                        pr2Var.K = 0.8f;
                        spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
                        dzaVar.O = spannableStringBuilder;
                    }
                    y5dVar.a(-1, spannableStringBuilder);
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
                z = ((cza) frameLayout).L.r1;
                break;
            case 1:
                z = ((dza) frameLayout).h();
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
                cza czaVar = (cza) frameLayout;
                String currentLang = czaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    czaVar.L.Y0();
                    return;
                }
                return;
            case 1:
                dza dzaVar = (dza) frameLayout;
                dzaVar.o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).c0();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                dzaVar.s();
                return;
            default:
                ((fza) this.d0).d.V0(((gza) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void y(int i) {
        switch (this.c0) {
            case 0:
                cza czaVar = (cza) this.e0;
                String currentLang = czaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    czaVar.L.Y0();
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
                int i2 = ((gza) this.e0).b.f0.get(i, -1);
                a2b a2bVar = ((fza) this.d0).d;
                if (i2 <= 0) {
                    a2bVar.d1(8, z);
                    return;
                } else {
                    a2bVar.d1(a2bVar.z1(i2).a, z);
                    return;
                }
            default:
                super.z(i, z);
                return;
        }
    }

    public tt0(cza czaVar, Context context) {
        super(context, null);
        this.c0 = (byte) 0;
        this.e0 = czaVar;
    }
}
