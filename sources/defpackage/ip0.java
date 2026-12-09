package defpackage;

import android.graphics.Canvas;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class ip0 extends wz0 implements zu7 {
    public final ArrayList O1;
    public final List P1;
    public final List Q1;
    public final List R1;
    public final TLRPC.Chat S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public sn0 X1;
    public int Y1;
    public int Z1;
    public int a2;
    public boolean b2;
    public int c2;
    public long d2;
    public int e2;
    public int f2;
    public long g2;
    public final p8 h2;
    public i37 i2;
    public int j2;
    public ho0 k2;
    public final TL_stories.PrepaidGiveaway l2;
    public String m2;
    public boolean n2;
    public boolean o2;
    public final zo0 p2;

    public ip0(e eVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        super(eVar, false);
        List asList;
        List asList2;
        this.O1 = new ArrayList();
        if (wo0.j()) {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50);
        } else {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        }
        this.P1 = asList;
        if (wo0.j()) {
            asList2 = Arrays.asList(1, 3, 5, 7, 10, 25, 50);
        } else {
            asList2 = Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        }
        this.Q1 = asList2;
        this.R1 = Arrays.asList(750, 10000, 50000);
        this.T1 = new ArrayList();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        int i = xo0.w;
        this.Y1 = 2;
        this.Z1 = 0;
        int i2 = f68.w;
        this.a2 = 0;
        this.c2 = 12;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(new Date().getTime() + 259200000);
        calendar.set(14, 0);
        calendar.set(13, 0);
        int i3 = calendar.get(12);
        while (i3 % 5 != 0) {
            i3++;
        }
        calendar.set(12, i3);
        this.d2 = calendar.getTimeInMillis();
        this.e2 = 2;
        this.f2 = 2;
        this.m2 = "";
        this.o2 = true;
        this.p2 = new zo0(this, (byte) 0);
        this.l2 = prepaidGiveaway;
        this.q1 = 0.15f;
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        this.s0 = 0;
        R0();
        ((ViewGroup.MarginLayoutParams) this.k1.getLayoutParams()).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) this.k1.getLayoutParams()).rightMargin = 0;
        if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
            int i4 = xo0.w;
            this.Y1 = 3;
        }
        je3 je3Var = new je3();
        je3Var.n(350L);
        je3Var.o(t63.h);
        je3Var.C = false;
        je3Var.m = false;
        this.j1.setItemAnimator(je3Var);
        hf9 hf9Var = this.j1;
        int i5 = this.s0;
        hf9Var.setPadding(i5, 0, i5, bm.M(68.0f));
        this.j1.setOnScrollListener(new Object());
        this.j1.setOnItemClickListener(new l0(this, eVar, (byte) 1));
        TLRPC.Chat M0 = xi7.s1(this.a).M0(Long.valueOf(-j));
        this.S1 = M0;
        sn0 sn0Var = this.X1;
        ArrayList arrayList = this.O1;
        hf9 hf9Var2 = this.j1;
        ap0 ap0Var = new ap0(this);
        ap0 ap0Var2 = new ap0(this);
        ap0 ap0Var3 = new ap0(this);
        sn0Var.e = arrayList;
        sn0Var.w = M0;
        sn0Var.f = hf9Var2;
        sn0Var.h = ap0Var;
        sn0Var.n = ap0Var2;
        sn0Var.s = ap0Var3;
        a1(false, false);
        p8 p8Var = new p8(getContext(), this.H0);
        this.h2 = p8Var;
        p8Var.setOnClickListener(new gp0(this, prepaidGiveaway, j, eVar));
        Z0(false);
        this.b.addView(p8Var, k1f.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        wo0.l(this.a, M0, new bp0(this, (byte) 5));
        dv7.f(this.a).b(this, dv7.A3);
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        sn0 sn0Var = new sn0(this.H0);
        this.X1 = sn0Var;
        return sn0Var;
    }

    @Override
    public final CharSequence E0() {
        int i = this.Z1;
        int i2 = xo0.w;
        if (i == 1) {
            return kh6.M0(2131749453, null);
        }
        return kh6.a0("BoostingStartGiveaway", null, 2131753179, new Object[0]);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        this.j2 = i;
    }

    public final ArrayList T0(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TL_stars.TL_starsGiveawayOption W0 = W0(j);
        if (W0 != null) {
            for (int i = 0; i < W0.winners.size(); i++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = W0.winners.get(i);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                    arrayList2.add(Long.valueOf(tL_starsGiveawayWinnersOption.per_user_stars));
                }
            }
        }
        return arrayList2;
    }

    public final int U0() {
        int i = this.Y1;
        int i2 = xo0.w;
        if (i == 2) {
            return ((Integer) this.P1.get(this.e2)).intValue();
        }
        List X0 = X0();
        int i3 = this.f2;
        if (i3 < 0 || i3 >= X0.size()) {
            this.f2 = 0;
        }
        if (this.f2 >= X0.size()) {
            return 0;
        }
        return ((Integer) X0.get(this.f2)).intValue();
    }

    public final int V0() {
        int U0;
        int h;
        int i = this.Y1;
        int i2 = xo0.w;
        if (i == 2) {
            U0 = ((Integer) this.P1.get(this.e2)).intValue();
            h = wo0.h();
        } else {
            TL_stars.TL_starsGiveawayOption W0 = W0(this.g2);
            if (W0 != null) {
                return W0.yearly_boosts;
            }
            U0 = U0();
            h = wo0.h();
        }
        return h * U0;
    }

    public final TL_stars.TL_starsGiveawayOption W0(long j) {
        ArrayList s = s5b.v(this.a, false).s();
        if (s != null) {
            for (int i = 0; i < s.size(); i++) {
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) s.get(i);
                if (tL_starsGiveawayOption != null && tL_starsGiveawayOption.stars == j) {
                    return tL_starsGiveawayOption;
                }
            }
            return null;
        }
        return null;
    }

    public final List X0() {
        int i = this.Y1;
        int i2 = xo0.w;
        if (i == 2) {
            return this.P1;
        }
        ArrayList arrayList = new ArrayList();
        TL_stars.TL_starsGiveawayOption W0 = W0(this.g2);
        if (W0 != null) {
            for (int i3 = 0; i3 < W0.winners.size(); i3++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = W0.winners.get(i3);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                }
            }
        }
        return arrayList;
    }

    public final boolean Y0() {
        if (this.l2 != null) {
            return true;
        }
        return false;
    }

    public final void Z0(boolean z) {
        boolean z2;
        boolean Y0 = Y0();
        p8 p8Var = this.h2;
        if (Y0) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = this.l2;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                p8Var.a(prepaidGiveaway.quantity, z);
                return;
            }
            p8Var.a(wo0.h() * prepaidGiveaway.quantity, z);
            return;
        }
        int i = this.Z1;
        int i2 = xo0.w;
        if (i == 0) {
            p8Var.a(V0(), z);
            return;
        }
        ArrayList arrayList = this.U1;
        int h = wo0.h() * arrayList.size();
        if (arrayList.size() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        p8Var.e = true;
        l61 l61Var = p8Var.a;
        l61Var.k();
        l61Var.setShowZero(true);
        l61Var.setEnabled(z2);
        l61Var.c(h, z);
        l61Var.i(kh6.M0(2131749453, null), z, true);
        lxb.h(nwb.h5, p8Var.c, p8Var.b);
    }

    public final void a1(boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ip0.a1(boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hf9 hf9Var;
        if (i == dv7.A3 && (hf9Var = this.j1) != null && hf9Var.H) {
            a1(true, true);
        }
    }

    @Override
    public final void dismiss() {
        ho0 ho0Var = this.k2;
        if (ho0Var != null) {
            ho0Var.run();
        }
        dv7.f(this.a).n(this, dv7.A3);
    }
}
