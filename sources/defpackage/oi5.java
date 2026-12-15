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
public final class oi5 extends ij1 {
    public bj1 A0;
    public float B0;
    public boolean C0;

    public oi5(long j) {
        super(j);
        this.d = true;
    }

    public static a n1(oi5 oi5Var) {
        return oi5Var.actionBar;
    }

    public static a o1(oi5 oi5Var) {
        return oi5Var.actionBar;
    }

    @Override
    public final void A0() {
        z0();
        eg9 eg9Var = this.N;
        if (eg9Var != null) {
            eg9Var.setBackgroundColor(getThemedColor(eyb.U6));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null && (frameLayout.getBackground() instanceof lp2)) {
            Drawable drawable = ((lp2) this.P.getBackground()).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(eyb.u0(eyb.X5, this.resourceProvider));
                this.P.invalidate();
            }
        }
    }

    @Override
    public final void C0() {
        cv cvVar = new cv(this, getParentActivity(), this.resourceProvider, (byte) 25);
        this.N = cvVar;
        cvVar.setOnScrollListener(new br2(this, (byte) 18));
        this.N.setSections(true);
    }

    @Override
    public final int E0() {
        return getMessagesController().n4.h2.f();
    }

    @Override
    public final int F0() {
        return 2131749162;
    }

    @Override
    public final int G0() {
        return 2131749164;
    }

    @Override
    public final int J0() {
        return 2131749160;
    }

    @Override
    public final int K0() {
        return getMessagesController().n4.l2.f();
    }

    @Override
    public final int L0() {
        return 2131749161;
    }

    @Override
    public final int M0() {
        return getMessagesController().n4.m2.f();
    }

    @Override
    public final int N0() {
        return 4;
    }

    @Override
    public final int O0() {
        return getMessagesController().n4.n2.f();
    }

    @Override
    public final int P0() {
        return 2131749125;
    }

    @Override
    public final int Q0() {
        return 2131749119;
    }

    @Override
    public final int R0() {
        return 2131749120;
    }

    @Override
    public final int S0() {
        return 2131749105;
    }

    @Override
    public final int T0() {
        return getMessagesController().n4.k2.f();
    }

    @Override
    public final int U0() {
        return 2131749106;
    }

    @Override
    public final boolean W0() {
        return bf2.c0(getMessagesController().M0(Long.valueOf(-this.a)));
    }

    @Override
    public final void b1(final int i) {
        if (this.c != null && !this.C0) {
            this.C0 = true;
            mj7.s1(this.currentAccount).G0().b(this.a, this.c, new zmc() {
                @Override
                public final void a(Object obj) {
                    oi5.this.p1(i, (ii1) obj);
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
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new mi5(this, (FrameLayout) createView));
        return createView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == sv7.V && ((TLRPC.ChatFull) objArr[0]).id == (-this.a)) {
            j1();
        }
    }

    @Override
    public final void f1(boolean z) {
        int i;
        super.f1(z);
        bj1 bj1Var = this.A0;
        if (bj1Var != null) {
            TextView textView = bj1Var.d;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
            if (tL_premium_boostsStatus != null) {
                i = tL_premium_boostsStatus.boosts;
            } else {
                i = 0;
            }
            textView.setText(bm.V2(ii6.G(i, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override
    public final void h1(boolean z) {
        super.h1(z);
        this.actionBar.setBackgroundColor(0);
        lp2 lp2Var = new lp2(new ColorDrawable(eyb.u0(eyb.X5, this.resourceProvider)), eyb.W0(getParentActivity(), 2131231236, eyb.V6), 0, 0);
        lp2Var.x = true;
        this.P.setBackground(lp2Var);
        this.N.setBackgroundColor(getThemedColor(eyb.U6));
        bj1 bj1Var = this.A0;
        if (bj1Var != null && !z) {
            bj1Var.a.b(this.currentAccount, this.s, false);
            this.A0.b.b(this.s, false);
            this.A0.updateColors();
        }
    }

    @Override
    public final void k1() {
        vi1 vi1Var;
        vi1 vi1Var2;
        this.a0 = 0;
        boolean z = true;
        this.b0 = true;
        this.c0 = 2;
        this.S = 4;
        this.d0 = 3;
        if (this.x == 0 && this.s < 0) {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (vi1Var2 = this.O) != null) {
                vi1Var2.s(i);
                this.O.g(this.d0);
            }
        } else {
            if (this.f0 < 0) {
                z = false;
            }
            this.S = 5;
            this.f0 = 4;
            if (!z && (vi1Var = this.O) != null) {
                vi1Var.i(4);
                this.O.g(this.d0);
                this.N.A0(0);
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
        bj1 bj1Var = this.A0;
        if (bj1Var != null) {
            bj1Var.a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        sv7.f(this.currentAccount).b(this, sv7.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        sv7.f(this.currentAccount).n(this, sv7.V);
    }

    public final void p1(int i, ii1 ii1Var) {
        if (ii1Var != null && getParentActivity() != null) {
            ni5 ni5Var = new ni5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
            ni5Var.m1(ii1Var);
            ni5Var.l1(this.c, true);
            ni5Var.n1(this.a);
            ni5Var.show();
            return;
        }
        this.C0 = false;
    }
}
