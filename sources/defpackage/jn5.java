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
public final class jn5 extends ck1 {
    public vj1 D0;
    public float E0;
    public boolean F0;

    public jn5(long j) {
        super(j);
        this.d = true;
    }

    public static a u1(jn5 jn5Var) {
        return jn5Var.actionBar;
    }

    public static a v1(jn5 jn5Var) {
        return jn5Var.actionBar;
    }

    @Override
    public final void H0() {
        G0();
        bn9 bn9Var = this.Q;
        if (bn9Var != null) {
            bn9Var.setBackgroundColor(getThemedColor(j6c.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null && (frameLayout.getBackground() instanceof pq2)) {
            Drawable drawable = ((pq2) this.S.getBackground()).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(j6c.u0(j6c.X5, this.resourceProvider));
                this.S.invalidate();
            }
        }
    }

    @Override
    public final void J0() {
        ev evVar = new ev(this, getParentActivity(), this.resourceProvider, (byte) 24);
        this.Q = evVar;
        evVar.setOnScrollListener(new gs2(this, (byte) 18));
        this.Q.setSections(true);
    }

    @Override
    public final int L0() {
        return getMessagesController().q4.i2.f();
    }

    @Override
    public final int M0() {
        return 2131749126;
    }

    @Override
    public final int N0() {
        return 2131749128;
    }

    @Override
    public final int Q0() {
        return 2131749124;
    }

    @Override
    public final int R0() {
        return getMessagesController().q4.m2.f();
    }

    @Override
    public final int S0() {
        return 2131749125;
    }

    @Override
    public final int T0() {
        return getMessagesController().q4.n2.f();
    }

    @Override
    public final int U0() {
        return 4;
    }

    @Override
    public final int V0() {
        return getMessagesController().q4.o2.f();
    }

    @Override
    public final int W0() {
        return 2131749089;
    }

    @Override
    public final int X0() {
        return 2131749083;
    }

    @Override
    public final int Y0() {
        return 2131749084;
    }

    @Override
    public final int Z0() {
        return 2131749069;
    }

    @Override
    public final int a1() {
        return getMessagesController().q4.l2.f();
    }

    @Override
    public final int b1() {
        return 2131749070;
    }

    @Override
    public final View createView(Context context) {
        View createView = super.createView(context);
        o1(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle("");
        ((ViewGroup) createView).addView(this.actionBar);
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new hn5(this, (FrameLayout) createView));
        return createView;
    }

    @Override
    public final boolean d1() {
        return dg2.c0(getMessagesController().M0(Long.valueOf(-this.a)));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == v18.V && ((TLRPC.ChatFull) objArr[0]).id == (-this.a)) {
            q1();
        }
    }

    @Override
    public final void i1(final int i) {
        if (this.c != null && !this.F0) {
            this.F0 = true;
            ep7.s1(this.currentAccount).G0().b(this.a, this.c, new yvc() {
                @Override
                public final void a(Object obj) {
                    jn5.this.w1(i, (cj1) obj);
                }
            });
        }
    }

    @Override
    public final void m1(boolean z) {
        int i;
        super.m1(z);
        vj1 vj1Var = this.D0;
        if (vj1Var != null) {
            TextView textView = vj1Var.d;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
            if (tL_premium_boostsStatus != null) {
                i = tL_premium_boostsStatus.boosts;
            } else {
                i = 0;
            }
            textView.setText(cm.V2(on6.G(i, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override
    public final void o1(boolean z) {
        super.o1(z);
        this.actionBar.setBackgroundColor(0);
        pq2 pq2Var = new pq2(new ColorDrawable(j6c.u0(j6c.X5, this.resourceProvider)), j6c.W0(getParentActivity(), 2131231238, j6c.V6), 0, 0);
        pq2Var.x = true;
        this.S.setBackground(pq2Var);
        this.Q.setBackgroundColor(getThemedColor(j6c.U6));
        vj1 vj1Var = this.D0;
        if (vj1Var != null && !z) {
            vj1Var.a.b(this.currentAccount, this.s, false);
            this.D0.b.b(this.s, false);
            this.D0.updateColors();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        vj1 vj1Var = this.D0;
        if (vj1Var != null) {
            vj1Var.a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, v18.V);
    }

    @Override
    public final void r1() {
        pj1 pj1Var;
        pj1 pj1Var2;
        this.d0 = 0;
        boolean z = true;
        this.e0 = true;
        this.f0 = 2;
        this.V = 4;
        this.g0 = 3;
        if (this.x == 0 && this.s < 0) {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (pj1Var2 = this.R) != null) {
                pj1Var2.s(i);
                this.R.g(this.g0);
            }
        } else {
            if (this.i0 < 0) {
                z = false;
            }
            this.V = 5;
            this.i0 = 4;
            if (!z && (pj1Var = this.R) != null) {
                pj1Var.i(4);
                this.R.g(this.g0);
                this.Q.B0(0);
            }
        }
        int i2 = this.V;
        this.h0 = i2;
        this.l0 = i2 + 1;
        this.m0 = i2 + 2;
        this.j0 = i2 + 3;
        this.V = i2 + 5;
        this.k0 = i2 + 4;
        TLRPC.ChatFull N0 = getMessagesController().N0(-this.a);
        if (N0 != null && N0.can_set_stickers) {
            int i3 = this.V;
            this.n0 = i3;
            this.V = i3 + 2;
            this.o0 = i3 + 1;
        } else {
            this.n0 = -1;
            this.o0 = -1;
        }
        int i4 = this.V;
        this.W = i4;
        this.a0 = i4 + 1;
        this.b0 = i4 + 2;
        this.V = i4 + 4;
        this.c0 = i4 + 3;
    }

    public final void w1(int i, cj1 cj1Var) {
        if (cj1Var != null && getParentActivity() != null) {
            in5 in5Var = new in5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
            in5Var.m1(cj1Var);
            in5Var.l1(this.c, true);
            in5Var.n1(this.a);
            in5Var.show();
            return;
        }
        this.F0 = false;
    }
}
