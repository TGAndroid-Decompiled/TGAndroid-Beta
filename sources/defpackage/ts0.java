package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ts0 extends p3d {
    public final byte c0;
    public Object d0;
    public final FrameLayout e0;

    public ts0(FrameLayout frameLayout, Context context, f6c f6cVar, Object obj, byte b) {
        super(context, f6cVar);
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
                lxa lxaVar = (lxa) frameLayout;
                String currentLang = lxaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    lxaVar.L.X0();
                    return;
                }
                return;
            case 1:
                ((mxa) frameLayout).o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).c0();
                    return;
                }
                return;
            default:
                ((pxa) frameLayout).b.f0.get(i, -1);
                ((oxa) this.d0).d.U0(1.0f);
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.c0) {
            case 1:
                mxa mxaVar = (mxa) this.e0;
                o3d o3dVar = mxaVar.n;
                if (mxaVar.b() && o3dVar != null) {
                    SpannableStringBuilder spannableStringBuilder = mxaVar.O;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(on6.M0(2131750023, null)));
                        mq2 mq2Var = new mq2(2131232590, 0);
                        mq2Var.K = 0.8f;
                        spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
                        mxaVar.O = spannableStringBuilder;
                    }
                    o3dVar.a(-1, spannableStringBuilder);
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
                z = ((lxa) frameLayout).L.p1;
                break;
            case 1:
                z = ((mxa) frameLayout).h();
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
                lxa lxaVar = (lxa) frameLayout;
                String currentLang = lxaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    lxaVar.L.X0();
                    return;
                }
                return;
            case 1:
                mxa mxaVar = (mxa) frameLayout;
                mxaVar.o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).c0();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                mxaVar.s();
                return;
            default:
                ((oxa) this.d0).d.U0(((pxa) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void y(int i) {
        switch (this.c0) {
            case 0:
                lxa lxaVar = (lxa) this.e0;
                String currentLang = lxaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    lxaVar.L.X0();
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
                int i2 = ((pxa) this.e0).b.f0.get(i, -1);
                m0b m0bVar = ((oxa) this.d0).d;
                if (i2 <= 0) {
                    m0bVar.c1(8, z);
                    return;
                } else {
                    m0bVar.c1(m0bVar.y1(i2).a, z);
                    return;
                }
            default:
                super.z(i, z);
                return;
        }
    }

    public ts0(lxa lxaVar, Context context) {
        super(context, null);
        this.c0 = (byte) 0;
        this.e0 = lxaVar;
    }
}
