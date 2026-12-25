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
public final class mo5 extends yk1 {
    public rk1 D0;
    public float E0;
    public boolean F0;

    public mo5(long j) {
        super(j);
        this.d = true;
    }

    public static a u1(mo5 mo5Var) {
        return mo5Var.actionBar;
    }

    public static a v1(mo5 mo5Var) {
        return mo5Var.actionBar;
    }

    @Override
    public final void H0() {
        G0();
        un9 un9Var = this.Q;
        if (un9Var != null) {
            un9Var.setBackgroundColor(getThemedColor(d7c.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null && (frameLayout.getBackground() instanceof qr2)) {
            Drawable drawable = ((qr2) this.S.getBackground()).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(d7c.u0(d7c.X5, this.resourceProvider));
                this.S.invalidate();
            }
        }
    }

    @Override
    public final void J0() {
        ew ewVar = new ew(this, getParentActivity(), this.resourceProvider, (byte) 24);
        this.Q = ewVar;
        ewVar.setOnScrollListener(new zs2(this, (byte) 19));
        this.Q.setSections(true);
    }

    @Override
    public final int L0() {
        return getMessagesController().r4.n2.f();
    }

    @Override
    public final int M0() {
        return 2131749083;
    }

    @Override
    public final int N0() {
        return 2131749085;
    }

    @Override
    public final int Q0() {
        return 2131749081;
    }

    @Override
    public final int R0() {
        return getMessagesController().r4.r2.f();
    }

    @Override
    public final int S0() {
        return 2131749082;
    }

    @Override
    public final int T0() {
        return getMessagesController().r4.s2.f();
    }

    @Override
    public final int U0() {
        return 4;
    }

    @Override
    public final int V0() {
        return getMessagesController().r4.t2.f();
    }

    @Override
    public final int W0() {
        return 2131749046;
    }

    @Override
    public final int X0() {
        return 2131749040;
    }

    @Override
    public final int Y0() {
        return 2131749041;
    }

    @Override
    public final int Z0() {
        return 2131749026;
    }

    @Override
    public final int a1() {
        return getMessagesController().r4.q2.f();
    }

    @Override
    public final int b1() {
        return 2131749027;
    }

    @Override
    public final View createView(Context context) {
        View createView = super.createView(context);
        o1(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle("");
        ((ViewGroup) createView).addView(this.actionBar);
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new ko5(this, (FrameLayout) createView));
        return createView;
    }

    @Override
    public final boolean d1() {
        return fh2.c0(getMessagesController().O0(Long.valueOf(-this.a)));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == v28.V && ((TLRPC.ChatFull) objArr[0]).id == (-this.a)) {
            q1();
        }
    }

    @Override
    public final void i1(final int i) {
        if (this.c != null && !this.F0) {
            this.F0 = true;
            cq7.w1(this.currentAccount).I0().b(this.a, this.c, new cxc() {
                @Override
                public final void a(Object obj) {
                    mo5.this.w1(i, (yj1) obj);
                }
            });
        }
    }

    @Override
    public final void m1(boolean z) {
        int i;
        super.m1(z);
        rk1 rk1Var = this.D0;
        if (rk1Var != null) {
            TextView textView = rk1Var.d;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
            if (tL_premium_boostsStatus != null) {
                i = tL_premium_boostsStatus.boosts;
            } else {
                i = 0;
            }
            textView.setText(cn.W2(uo6.G(i, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override
    public final void o1(boolean z) {
        super.o1(z);
        this.actionBar.setBackgroundColor(0);
        qr2 qr2Var = new qr2(new ColorDrawable(d7c.u0(d7c.X5, this.resourceProvider)), d7c.Y0(getParentActivity(), 2131231239, d7c.V6), 0, 0);
        qr2Var.x = true;
        this.S.setBackground(qr2Var);
        this.Q.setBackgroundColor(getThemedColor(d7c.U6));
        rk1 rk1Var = this.D0;
        if (rk1Var != null && !z) {
            rk1Var.a.b(this.currentAccount, this.s, false);
            this.D0.b.b(this.s, false);
            this.D0.updateColors();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        rk1 rk1Var = this.D0;
        if (rk1Var != null) {
            rk1Var.a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, v28.V);
    }

    @Override
    public final void r1() {
        lk1 lk1Var;
        lk1 lk1Var2;
        this.d0 = 0;
        boolean z = true;
        this.e0 = true;
        this.f0 = 2;
        this.V = 4;
        this.g0 = 3;
        if (this.x == 0 && this.s < 0) {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (lk1Var2 = this.R) != null) {
                lk1Var2.s(i);
                this.R.g(this.g0);
            }
        } else {
            if (this.i0 < 0) {
                z = false;
            }
            this.V = 5;
            this.i0 = 4;
            if (!z && (lk1Var = this.R) != null) {
                lk1Var.i(4);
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
        TLRPC.ChatFull P0 = getMessagesController().P0(-this.a);
        if (P0 != null && P0.can_set_stickers) {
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

    public final void w1(int i, yj1 yj1Var) {
        if (yj1Var != null && getParentActivity() != null) {
            lo5 lo5Var = new lo5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
            lo5Var.n1(yj1Var);
            lo5Var.m1(this.c, true);
            lo5Var.o1(this.a);
            lo5Var.show();
            return;
        }
        this.F0 = false;
    }
}
