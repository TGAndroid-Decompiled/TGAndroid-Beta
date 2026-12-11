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
public final class qh5 extends fj1 {
    public yi1 A0;
    public float B0;
    public boolean C0;

    public qh5(long j) {
        super(j);
        this.d = true;
    }

    public static a n1(qh5 qh5Var) {
        return qh5Var.actionBar;
    }

    public static a o1(qh5 qh5Var) {
        return qh5Var.actionBar;
    }

    @Override
    public final void A0() {
        z0();
        ye9 ye9Var = this.N;
        if (ye9Var != null) {
            ye9Var.setBackgroundColor(getThemedColor(jwb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null && (frameLayout.getBackground() instanceof zo2)) {
            Drawable drawable = ((zo2) this.P.getBackground()).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(jwb.w0(jwb.d6, this.resourceProvider));
                this.P.invalidate();
            }
        }
    }

    @Override
    public final void C0() {
        bv bvVar = new bv(this, getParentActivity(), this.resourceProvider, (byte) 24);
        this.N = bvVar;
        bvVar.setOnScrollListener(new pq2(this, (byte) 18));
        this.N.setSections(true);
    }

    @Override
    public final int E0() {
        return getMessagesController().n4.i2.f();
    }

    @Override
    public final int F0() {
        return 2131749171;
    }

    @Override
    public final int G0() {
        return 2131749173;
    }

    @Override
    public final int J0() {
        return 2131749169;
    }

    @Override
    public final int K0() {
        return getMessagesController().n4.m2.f();
    }

    @Override
    public final int L0() {
        return 2131749170;
    }

    @Override
    public final int M0() {
        return getMessagesController().n4.n2.f();
    }

    @Override
    public final int N0() {
        return 4;
    }

    @Override
    public final int O0() {
        return getMessagesController().n4.o2.f();
    }

    @Override
    public final int P0() {
        return 2131749134;
    }

    @Override
    public final int Q0() {
        return 2131749128;
    }

    @Override
    public final int R0() {
        return 2131749129;
    }

    @Override
    public final int S0() {
        return 2131749114;
    }

    @Override
    public final int T0() {
        return getMessagesController().n4.l2.f();
    }

    @Override
    public final int U0() {
        return 2131749115;
    }

    @Override
    public final boolean W0() {
        return ve2.c0(getMessagesController().M0(Long.valueOf(-this.a)));
    }

    @Override
    public final void b1(final int i) {
        if (this.c != null && !this.C0) {
            this.C0 = true;
            li7.s1(this.currentAccount).G0().b(this.a, this.c, new xkc() {
                @Override
                public final void a(Object obj) {
                    qh5.this.p1(i, (fi1) obj);
                }
            });
        }
    }

    @Override
    public final View createView(Context context) {
        View createView = super.createView(context);
        h1(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle("");
        ((ViewGroup) createView).addView(this.actionBar);
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new oh5(this, (FrameLayout) createView));
        return createView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == ru7.V && ((TLRPC.ChatFull) objArr[0]).id == (-this.a)) {
            j1();
        }
    }

    @Override
    public final void f1(boolean z) {
        int i;
        super.f1(z);
        yi1 yi1Var = this.A0;
        if (yi1Var != null) {
            TextView textView = yi1Var.d;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
            if (tL_premium_boostsStatus != null) {
                i = tL_premium_boostsStatus.boosts;
            } else {
                i = 0;
            }
            textView.setText(am.V2(jh6.G(i, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override
    public final void h1(boolean z) {
        super.h1(z);
        this.actionBar.setBackgroundColor(0);
        zo2 zo2Var = new zo2(new ColorDrawable(jwb.w0(jwb.d6, this.resourceProvider)), jwb.X0(getParentActivity(), 2131231236, jwb.b7), 0, 0);
        zo2Var.x = true;
        this.P.setBackground(zo2Var);
        this.N.setBackgroundColor(getThemedColor(jwb.a7));
        yi1 yi1Var = this.A0;
        if (yi1Var != null && !z) {
            yi1Var.a.b(this.currentAccount, this.s, false);
            this.A0.b.b(this.s, false);
            this.A0.updateColors();
        }
    }

    @Override
    public final void k1() {
        si1 si1Var;
        si1 si1Var2;
        this.a0 = 0;
        boolean z = true;
        this.b0 = true;
        this.c0 = 2;
        this.S = 4;
        this.d0 = 3;
        if (this.x == 0 && this.s < 0) {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (si1Var2 = this.O) != null) {
                si1Var2.r(i);
                this.O.g(this.d0);
            }
        } else {
            if (this.f0 < 0) {
                z = false;
            }
            this.S = 5;
            this.f0 = 4;
            if (!z && (si1Var = this.O) != null) {
                si1Var.i(4);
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

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        yi1 yi1Var = this.A0;
        if (yi1Var != null) {
            yi1Var.a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ru7.f(this.currentAccount).b(this, ru7.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.f(this.currentAccount).n(this, ru7.V);
    }

    public final void p1(int i, fi1 fi1Var) {
        if (fi1Var != null && getParentActivity() != null) {
            ph5 ph5Var = new ph5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
            ph5Var.m1(fi1Var);
            ph5Var.l1(this.c, true);
            ph5Var.n1(this.a);
            ph5Var.show();
            return;
        }
        this.C0 = false;
    }
}
