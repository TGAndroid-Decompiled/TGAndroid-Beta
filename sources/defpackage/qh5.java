package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
public final class qh5 extends hj1 {
    public aj1 A0;
    public float B0;
    public boolean C0;

    public qh5(long j) {
        super(j);
        this.d = true;
    }

    public static a m1(qh5 qh5Var) {
        return qh5Var.actionBar;
    }

    public static a n1(qh5 qh5Var) {
        return qh5Var.actionBar;
    }

    @Override
    public final void B0() {
        cv cvVar = new cv(this, getParentActivity(), this.resourceProvider, (byte) 24);
        this.N = cvVar;
        cvVar.setOnScrollListener(new qq2(this, (byte) 18));
        this.N.setSections(true);
    }

    @Override
    public final int D0() {
        return getMessagesController().n4.j2.f();
    }

    @Override
    public final int E0() {
        return 2131749179;
    }

    @Override
    public final int F0() {
        return 2131749181;
    }

    @Override
    public final int I0() {
        return 2131749177;
    }

    @Override
    public final int J0() {
        return getMessagesController().n4.n2.f();
    }

    @Override
    public final int K0() {
        return 2131749178;
    }

    @Override
    public final int L0() {
        return getMessagesController().n4.o2.f();
    }

    @Override
    public final int M0() {
        return 4;
    }

    @Override
    public final int N0() {
        return getMessagesController().n4.p2.f();
    }

    @Override
    public final int O0() {
        return 2131749142;
    }

    @Override
    public final int P0() {
        return 2131749136;
    }

    @Override
    public final int Q0() {
        return 2131749137;
    }

    @Override
    public final int R0() {
        return 2131749122;
    }

    @Override
    public final int S0() {
        return getMessagesController().n4.m2.f();
    }

    @Override
    public final int T0() {
        return 2131749123;
    }

    @Override
    public final boolean V0() {
        return we2.c0(getMessagesController().M0(Long.valueOf(-this.a)));
    }

    @Override
    public final void a1(final int i) {
        if (this.c != null && !this.C0) {
            this.C0 = true;
            xi7.s1(this.currentAccount).G0().b(this.a, this.c, new glc() {
                @Override
                public final void a(Object obj) {
                    qh5.this.o1(i, (hi1) obj);
                }
            });
        }
    }

    @Override
    public final View createView(Context context) {
        View createView = super.createView(context);
        g1(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle("");
        ((ViewGroup) createView).addView(this.actionBar);
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new oh5(this, (FrameLayout) createView));
        return createView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == dv7.V && ((TLRPC.ChatFull) objArr[0]).id == (-this.a)) {
            i1();
        }
    }

    @Override
    public final void e1(boolean z) {
        int i;
        super.e1(z);
        aj1 aj1Var = this.A0;
        if (aj1Var != null) {
            TextView textView = aj1Var.d;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
            if (tL_premium_boostsStatus != null) {
                i = tL_premium_boostsStatus.boosts;
            } else {
                i = 0;
            }
            textView.setText(bm.V2(kh6.G(i, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override
    public final void g1(boolean z) {
        super.g1(z);
        this.actionBar.setBackgroundColor(0);
        zo2 zo2Var = new zo2(new ColorDrawable(nwb.w0(nwb.d6, this.resourceProvider)), nwb.X0(getParentActivity(), 2131231236, nwb.b7), 0, 0);
        zo2Var.x = true;
        this.P.setBackground(zo2Var);
        this.N.setBackgroundColor(getThemedColor(nwb.a7));
        aj1 aj1Var = this.A0;
        if (aj1Var != null && !z) {
            aj1Var.a.b(this.currentAccount, this.s, false);
            this.A0.b.b(this.s, false);
            this.A0.updateColors();
        }
    }

    @Override
    public final void j1() {
        ui1 ui1Var;
        ui1 ui1Var2;
        this.a0 = 0;
        boolean z = true;
        this.b0 = true;
        this.c0 = 2;
        this.S = 4;
        this.d0 = 3;
        if (this.x == 0 && this.s < 0) {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (ui1Var2 = this.O) != null) {
                ui1Var2.s(i);
                this.O.g(this.d0);
            }
        } else {
            if (this.f0 < 0) {
                z = false;
            }
            this.S = 5;
            this.f0 = 4;
            if (!z && (ui1Var = this.O) != null) {
                ui1Var.i(4);
                this.O.g(this.d0);
                this.N.z0(0);
            }
        }
        int i2 = this.S;
        this.e0 = i2;
        this.i0 = i2 + 1;
        this.j0 = i2 + 2;
        this.g0 = i2 + 3;
        this.S = i2 + 5;
        this.h0 = i2 + 4;
        TLRPC.ChatFull N0 = getMessagesController().N0(-this.a);
        if (N0 != null && N0.can_set_stickers) {
            int i3 = this.S;
            this.k0 = i3;
            this.S = i3 + 2;
            this.l0 = i3 + 1;
        } else {
            this.k0 = -1;
            this.l0 = -1;
        }
        int i4 = this.S;
        this.T = i4;
        this.X = i4 + 1;
        this.Y = i4 + 2;
        this.S = i4 + 4;
        this.Z = i4 + 3;
    }

    public final void o1(int i, hi1 hi1Var) {
        if (hi1Var != null && getParentActivity() != null) {
            ph5 ph5Var = new ph5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
            ph5Var.m1(hi1Var);
            ph5Var.l1(this.c, true);
            ph5Var.n1(this.a);
            ph5Var.show();
            return;
        }
        this.C0 = false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        aj1 aj1Var = this.A0;
        if (aj1Var != null) {
            aj1Var.a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.f(this.currentAccount).n(this, dv7.V);
    }

    @Override
    public final void z0() {
        y0();
        hf9 hf9Var = this.N;
        if (hf9Var != null) {
            hf9Var.setBackgroundColor(getThemedColor(nwb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null && (frameLayout.getBackground() instanceof zo2)) {
            Drawable drawable = ((zo2) this.P.getBackground()).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(nwb.w0(nwb.d6, this.resourceProvider));
                this.P.invalidate();
            }
        }
    }
}
