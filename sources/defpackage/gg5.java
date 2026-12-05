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
public final class gg5 extends xi1 {
    public qi1 A0;
    public float B0;
    public boolean C0;

    public gg5(long j) {
        super(j);
        this.d = true;
    }

    public static a m1(gg5 gg5Var) {
        return gg5Var.actionBar;
    }

    public static a n1(gg5 gg5Var) {
        return gg5Var.actionBar;
    }

    @Override
    public final void B0() {
        su suVar = new su(this, getParentActivity(), this.resourceProvider, (byte) 23);
        this.N = suVar;
        suVar.setOnScrollListener(new hq2(this, (byte) 17));
        this.N.setSections(true);
    }

    @Override
    public final int D0() {
        return getMessagesController().n4.j2.f();
    }

    @Override
    public final int E0() {
        return 2131749187;
    }

    @Override
    public final int F0() {
        return 2131749189;
    }

    @Override
    public final int I0() {
        return 2131749185;
    }

    @Override
    public final int J0() {
        return getMessagesController().n4.n2.f();
    }

    @Override
    public final int K0() {
        return 2131749186;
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
        return 2131749150;
    }

    @Override
    public final int P0() {
        return 2131749144;
    }

    @Override
    public final int Q0() {
        return 2131749145;
    }

    @Override
    public final int R0() {
        return 2131749130;
    }

    @Override
    public final int S0() {
        return getMessagesController().n4.m2.f();
    }

    @Override
    public final int T0() {
        return 2131749131;
    }

    @Override
    public final boolean V0() {
        return ne2.c0(getMessagesController().M0(Long.valueOf(-this.a)));
    }

    @Override
    public final void a1(final int i) {
        if (this.c != null && !this.C0) {
            this.C0 = true;
            kh7.s1(this.currentAccount).G0().b(this.a, this.c, new fkc() {
                @Override
                public final void a(Object obj) {
                    gg5.this.o1(i, (xh1) obj);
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
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new eg5(this, (FrameLayout) createView));
        return createView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == rt7.V && ((TLRPC.ChatFull) objArr[0]).id == (-this.a)) {
            i1();
        }
    }

    @Override
    public final void e1(boolean z) {
        int i;
        super.e1(z);
        qi1 qi1Var = this.A0;
        if (qi1Var != null) {
            TextView textView = qi1Var.d;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
            if (tL_premium_boostsStatus != null) {
                i = tL_premium_boostsStatus.boosts;
            } else {
                i = 0;
            }
            textView.setText(pl.U2(ag6.G(i, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override
    public final void g1(boolean z) {
        super.g1(z);
        this.actionBar.setBackgroundColor(0);
        qo2 qo2Var = new qo2(new ColorDrawable(lvb.v0(lvb.d6, this.resourceProvider)), lvb.W0(getParentActivity(), 2131231236, lvb.b7), 0, 0);
        qo2Var.x = true;
        this.P.setBackground(qo2Var);
        this.N.setBackgroundColor(getThemedColor(lvb.a7));
        qi1 qi1Var = this.A0;
        if (qi1Var != null && !z) {
            qi1Var.a.b(this.currentAccount, this.s, false);
            this.A0.b.b(this.s, false);
            this.A0.updateColors();
        }
    }

    @Override
    public final void j1() {
        ki1 ki1Var;
        ki1 ki1Var2;
        this.a0 = 0;
        boolean z = true;
        this.b0 = true;
        this.c0 = 2;
        this.S = 4;
        this.d0 = 3;
        if (this.x == 0 && this.s < 0) {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (ki1Var2 = this.O) != null) {
                ki1Var2.s(i);
                this.O.g(this.d0);
            }
        } else {
            if (this.f0 < 0) {
                z = false;
            }
            this.S = 5;
            this.f0 = 4;
            if (!z && (ki1Var = this.O) != null) {
                ki1Var.i(4);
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

    public final void o1(int i, xh1 xh1Var) {
        if (xh1Var != null && getParentActivity() != null) {
            fg5 fg5Var = new fg5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
            fg5Var.m1(xh1Var);
            fg5Var.l1(this.c, true);
            fg5Var.n1(this.a);
            fg5Var.show();
            return;
        }
        this.C0 = false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        qi1 qi1Var = this.A0;
        if (qi1Var != null) {
            qi1Var.a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        rt7.f(this.currentAccount).b(this, rt7.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.f(this.currentAccount).n(this, rt7.V);
    }

    @Override
    public final void z0() {
        y0();
        td9 td9Var = this.N;
        if (td9Var != null) {
            td9Var.setBackgroundColor(getThemedColor(lvb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null && (frameLayout.getBackground() instanceof qo2)) {
            Drawable drawable = ((qo2) this.P.getBackground()).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(lvb.v0(lvb.d6, this.resourceProvider));
                this.P.invalidate();
            }
        }
    }
}
